package com.mojang.minecraft.level;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Random;

import com.mojang.minecraft.Entity;
import com.mojang.minecraft.level.liquid.Liquid;
import com.mojang.minecraft.level.tile.Tile;
import com.mojang.minecraft.phys.AABB;
import com.mojang.minecraft.server.MinecraftServer;

public class LevelServer implements Serializable {
	public static final long serialVersionUID = 0L;
	private transient ArrayList f47a = new ArrayList();
	private transient int[] f48b;
	public byte[] blocks;
	private transient Random f49c = new Random();
	public long createTime;
	public String creator;
	private transient int f50d = this.f49c.nextInt();
	public int f51depth;
	private transient ArrayList f52e = new ArrayList();
	public ArrayList entities = new ArrayList();
	public int height;
	public String f53name;
	public float rotSpawn;
	private int tickCount = 0;
	int unprocessed = 0;
	public int f54width;
	public int xSpawn;
	public int ySpawn;
	public int zSpawn;

	public LevelServer() {
		this.entities = new ArrayList();
		this.unprocessed = 0;
		this.tickCount = 0;
	}

	private void m7a(int i, int i2, int i3, int i4) {
		this.m10b(i - 1, i2, i3, i4);
		this.m10b(i + 1, i2, i3, i4);
		this.m10b(i, i2 - 1, i3, i4);
		this.m10b(i, i2 + 1, i3, i4);
		this.m10b(i, i2, i3 - 1, i4);
		this.m10b(i, i2, i3 + 1, i4);
	}

	private boolean m8a(float f, float f2, float f3) {
		int tile = this.getTile((int)f, (int)f2, (int)f3);
		return tile > 0 && Tile.f56a[tile].mo58b();
	}

	private boolean m9a(int i, int i2, int i3) {
		return i >= 0 && i2 >= 0 && i3 >= 0 && i < this.f54width && i2 < this.f51depth && i3 < this.height;
	}

	private void m10b(int i, int i2, int i3, int i4) {
		if(i >= 0 && i2 >= 0 && i3 >= 0 && i < this.f54width && i2 < this.f51depth && i3 < this.height) {
			Tile bVar = Tile.f56a[this.blocks[(this.height * i2 + i3) * this.f54width + i]];
			if(bVar != null) {
				bVar.mo61a(this, i, i2, i3, i4);
			}
		}

	}

	public void addListener$74652038(MinecraftServer minecraftServer) {
		this.f47a.add(minecraftServer);
	}

	public void addToTickNextTick(int i, int i2, int i3, int i4) {
		Coord bVar = new Coord(i, i2, i3, i4);
		if(i4 > 0) {
			bVar.f82e = Tile.f56a[i4].mo64d();
		}

		this.f52e.add(bVar);
	}

	public void calcLightDepths(int i, int i2, int i3, int i4) {
		for(int i5 = i; i5 < i + i3; ++i5) {
			for(int i6 = i2; i6 < i2 + i4; ++i6) {
				int i7 = this.f48b[this.f54width * i6 + i5];

				int i8;
				for(i8 = this.f51depth - 1; i8 > 0 && !this.isLightBlocker(i5, i8, i6); --i8) {
				}

				this.f48b[this.f54width * i6 + i5] = i8 + 1;
				if(i7 != i8) {
					for(int i9 = 0; i9 < this.f47a.size(); ++i9) {
						this.f47a.get(i9);
					}
				}
			}
		}

	}

	public boolean containsAnyLiquid(AABB aabb) {
		int i = (int)aabb.f99x0;
		int i2 = (int)aabb.f100x1 + 1;
		int i3 = (int)aabb.f101y0;
		int i4 = (int)aabb.f102y1 + 1;
		int i5 = (int)aabb.f103z0;
		int i6 = (int)aabb.f104z1 + 1;
		if(aabb.f99x0 < 0.0F) {
			--i;
		}

		if(aabb.f101y0 < 0.0F) {
			--i3;
		}

		if(aabb.f103z0 < 0.0F) {
			--i5;
		}

		int i7 = i3 < 0 ? 0 : i3;
		int i8 = i5 < 0 ? 0 : i5;
		int i9 = i2 > this.f54width ? this.f54width : i2;
		int i10 = i4 > this.f51depth ? this.f51depth : i4;
		int i11 = i6 > this.height ? this.height : i6;

		for(int i12 = i < 0 ? 0 : i; i12 < i9; ++i12) {
			for(int i13 = i7; i13 < i10; ++i13) {
				for(int i14 = i8; i14 < i11; ++i14) {
					Tile bVar = Tile.f56a[this.getTile(i12, i13, i14)];
					if(bVar != null && bVar.mo63c() != Liquid.f95a) {
						return true;
					}
				}
			}
		}

		return false;
	}

	public boolean containsLiquid(AABB aabb, Liquid aVar) {
		int i = (int)aabb.f99x0;
		int i2 = (int)aabb.f100x1 + 1;
		int i3 = (int)aabb.f101y0;
		int i4 = (int)aabb.f102y1 + 1;
		int i5 = (int)aabb.f103z0;
		int i6 = (int)aabb.f104z1 + 1;
		if(aabb.f99x0 < 0.0F) {
			--i;
		}

		if(aabb.f101y0 < 0.0F) {
			--i3;
		}

		if(aabb.f103z0 < 0.0F) {
			--i5;
		}

		int i7 = i3 < 0 ? 0 : i3;
		int i8 = i5 < 0 ? 0 : i5;
		int i9 = i2 > this.f54width ? this.f54width : i2;
		int i10 = i4 > this.f51depth ? this.f51depth : i4;
		int i11 = i6 > this.height ? this.height : i6;

		for(int i12 = i < 0 ? 0 : i; i12 < i9; ++i12) {
			for(int i13 = i7; i13 < i10; ++i13) {
				for(int i14 = i8; i14 < i11; ++i14) {
					Tile bVar = Tile.f56a[this.getTile(i12, i13, i14)];
					if(bVar != null && bVar.mo63c() == aVar) {
						return true;
					}
				}
			}
		}

		return false;
	}

	public byte[] copyBlocks() {
		return Arrays.copyOf(this.blocks, this.blocks.length);
	}

	public void finalize() {
	}

	public void findSpawn() {
		Random random = new Random();
		int i = 0;

		int nextInt;
		int nextInt2;
		int highestTile;
		do {
			++i;
			nextInt = random.nextInt(this.f54width / 2) + this.f54width / 4;
			nextInt2 = random.nextInt(this.height / 2) + this.height / 4;
			highestTile = this.getHighestTile(nextInt, nextInt2) + 1;
			if(i == 10000) {
				this.xSpawn = nextInt;
				this.ySpawn = -100;
				this.zSpawn = nextInt2;
				return;
			}
		} while((float)highestTile <= this.getWaterLevel());

		this.xSpawn = nextInt;
		this.ySpawn = highestTile;
		this.zSpawn = nextInt2;
	}

	public float getBrightness(int i, int i2, int i3) {
		return this.mo42isLit(i, i2, i3) ? 1.0F : 0.6F;
	}

	public float getCaveness(float f, float f2, float f3, float f4) {
		int i = (int)f;
		int i2 = (int)f2;
		int i3 = (int)f3;
		float f6 = 0.0F;
		float f7 = 0.0F;
		int i4 = i - 6;

		while(true) {
			int i5 = i4;
			if(i4 > i + 6) {
				if(f7 == 0.0F) {
					return 0.0F;
				}

				return f6 / f7;
			}

			for(int i6 = i3 - 6; i6 <= i3 + 6; f7 = f7) {
				if(this.m9a(i5, i2, i6) && !this.isSolidTile(i5, i2, i6)) {
					float f8 = (float)i5 + 0.5F - f;
					float f9 = (float)i6 + 0.5F - f3;
					double atan2 = Math.atan2((double)f9, (double)f8) - (double)f4 * Math.PI / 180.0D;
					double d = Math.PI * 0.5D;

					while(true) {
						float f5 = (float)(atan2 + d);
						if((double)f5 >= -Math.PI) {
							while((double)f5 >= Math.PI) {
								f5 = (float)((double)f5 - Math.PI * 2.0D);
							}

							if(f5 < 0.0F) {
								f5 = -f5;
							}

							float f10 = f5 > 1.0F ? 0.0F : 1.0F / (float)Math.sqrt((double)(f8 * f8 + 4.0F + f9 * f9));
							if(f10 < 0.0F) {
								f10 = 0.0F;
							}

							f7 += f10;
							if(this.mo42isLit(i5, i2, i6)) {
								f6 += f10;
							}
							break;
						}

						atan2 = (double)f5;
						d = Math.PI * 2.0D;
					}
				}

				++i6;
			}

			i4 = i5 + 1;
		}
	}

	public float getCaveness(Entity entity) {
		float cos = (float)Math.cos((double)(-entity.f20yRot) * Math.PI / 180.0D + Math.PI);
		float sin = (float)Math.sin((double)(-entity.f20yRot) * Math.PI / 180.0D + Math.PI);
		float cos2 = (float)Math.cos((double)(-entity.f15xRot) * Math.PI / 180.0D);
		float sin2 = (float)Math.sin((double)(-entity.f15xRot) * Math.PI / 180.0D);
		float f = entity.f14x;
		float f2 = entity.f19y;
		float f3 = entity.f24z;
		float f4 = 0.0F;
		float f5 = 0.0F;

		float f16;
		for(int i = 0; i <= 200; ++i) {
			f16 = ((float)i / 200.0F - 0.5F) * 2.0F;

			for(int i3 = 0; i3 <= 200; ++i3) {
				float f7 = ((float)i3 / 200.0F - 0.5F) * 1.6F;
				float f8 = cos2 * f7 + sin2;
				float f9 = cos2 - f7 * sin2;
				float f10 = cos * f16 + sin * f9;
				float f11 = f9 * cos - sin * f16;

				for(int i5 = 0; i5 < 10; ++i5) {
					float f12 = (float)i5 * f10 * 0.8F + f;
					float f13 = (float)i5 * f8 * 0.8F + f2;
					float f14 = (float)i5 * f11 * 0.8F + f3;
					if(this.m8a(f12, f13, f14)) {
						break;
					}

					++f4;
					if(this.mo42isLit((int)f12, (int)f13, (int)f14)) {
						++f5;
					}
				}
			}
		}

		if(f4 == 0.0F) {
			return 0.0F;
		} else {
			float f15 = f5 / f4 / 0.1F;
			if(f15 > 1.0F) {
				f15 = 1.0F;
			}

			f16 = 1.0F - f15;
			return 1.0F - f16 * f16 * f16;
		}
	}

	public ArrayList getCubes(AABB aabb) {
		ArrayList arrayList = new ArrayList();
		int i = (int)aabb.f99x0;
		int i2 = (int)aabb.f100x1 + 1;
		int i3 = (int)aabb.f101y0;
		int i4 = (int)aabb.f102y1 + 1;
		int i5 = (int)aabb.f103z0;
		int i6 = (int)aabb.f104z1 + 1;
		if(aabb.f99x0 < 0.0F) {
			--i;
		}

		if(aabb.f101y0 < 0.0F) {
			--i3;
		}

		if(aabb.f103z0 < 0.0F) {
			--i5;
		}

		for(int i7 = i; i7 < i2; ++i7) {
			for(int i8 = i3; i8 < i4; ++i8) {
				for(int i9 = i5; i9 < i6; ++i9) {
					if(i7 >= 0 && i8 >= 0 && i9 >= 0 && i7 < this.f54width && i8 < this.f51depth && i9 < this.height) {
						Tile var14 = Tile.f56a[this.getTile(i7, i8, i9)];
						if(var14 != null) {
							AABB a = var14.mo55a(i7, i8, i9);
							if(a != null) {
								arrayList.add(a);
							}
						}
					} else if(i7 < 0 || i8 < 0 || i9 < 0 || i7 >= this.f54width || i9 >= this.height) {
						AABB a2 = Tile.f61f.mo55a(i7, i8, i9);
						if(a2 != null) {
							arrayList.add(a2);
						}
					}
				}
			}
		}

		return arrayList;
	}

	public float getGroundLevel() {
		return (float)(this.f51depth / 2 - 2);
	}

	public int getHighestTile(int i, int i2) {
		int i3 = this.f51depth;
		if((this.getTile(i, i3 - 1, i2) == 0 || Tile.f56a[this.getTile(i, i3 - 1, i2)].mo63c() != Liquid.f95a) && i3 > 0) {
			--i3;
		}

		return i3;
	}

	public int getTile(int i, int i2, int i3) {
		return i >= 0 && i2 >= 0 && i3 >= 0 && i < this.f54width && i2 < this.f51depth && i3 < this.height ? this.blocks[(this.height * i2 + i3) * this.f54width + i] : 0;
	}

	public float getWaterLevel() {
		return (float)(this.f51depth / 2);
	}

	public void initTransient() {
		if(this.blocks == null) {
			throw new RuntimeException("The level is corrupt!");
		} else {
			this.f47a = new ArrayList();
			this.f48b = new int[this.f54width * this.height];
			Arrays.fill(this.f48b, this.f51depth);
			this.calcLightDepths(0, 0, this.f54width, this.height);
			this.f49c = new Random();
			this.f50d = this.f49c.nextInt();
			this.f52e = new ArrayList();
			if(this.entities == null) {
				this.entities = new ArrayList();
			}

			if(this.xSpawn == 0 && this.ySpawn == 0 && this.zSpawn == 0) {
				this.findSpawn();
			}

		}
	}

	public boolean isFree(AABB aabb) {
		for(int i = 0; i < this.entities.size(); ++i) {
			if(((Entity)this.entities.get(i)).f12bb.intersects(aabb)) {
				return false;
			}
		}

		return true;
	}

	public boolean isLightBlocker(int i, int i2, int i3) {
		Tile bVar = Tile.f56a[this.getTile(i, i2, i3)];
		return bVar == null ? false : bVar.mo57a();
	}

	public boolean mo42isLit(int i, int i2, int i3) {
		return i < 0 || i2 < 0 || i3 < 0 || i >= this.f54width || i2 >= this.f51depth || i3 >= this.height || i2 >= this.f48b[this.f54width * i3 + i];
	}

	public boolean isSolid(float f, float f2, float f3, float f4) {
		return this.m8a(f - f4, f2 - f4, f3 - f4) || this.m8a(f - f4, f2 - f4, f3 + f4) || this.m8a(f - f4, f2 + f4, f3 - f4) || this.m8a(f - f4, f2 + f4, f3 + f4) || this.m8a(f + f4, f2 - f4, f3 - f4) || this.m8a(f + f4, f2 - f4, f3 + f4) || this.m8a(f + f4, f2 + f4, f3 - f4) || this.m8a(f + f4, f2 + f4, f3 + f4);
	}

	public boolean isSolidTile(int i, int i2, int i3) {
		Tile bVar = Tile.f56a[this.getTile(i, i2, i3)];
		return bVar == null ? false : bVar.mo58b();
	}

	public void removeListener$74652038(MinecraftServer minecraftServer) {
		this.f47a.remove(minecraftServer);
	}

	public void setData(int i, int i2, int i3, byte[] bArr) {
		this.f54width = i;
		this.height = i3;
		this.f51depth = i2;
		this.blocks = bArr;
		this.f48b = new int[i * i3];
		Arrays.fill(this.f48b, this.f51depth);
		this.calcLightDepths(0, 0, i, i3);

		for(int i4 = 0; i4 < this.f47a.size(); ++i4) {
			this.f47a.get(i4);
		}

		this.f52e.clear();
		this.findSpawn();
		System.gc();
	}

	public void setSpawnPos(int i, int i2, int i3, float f) {
		this.xSpawn = i;
		this.ySpawn = i2;
		this.zSpawn = i3;
		this.rotSpawn = f;
	}

	public boolean setTile(int i, int i2, int i3, int i4) {
		if(!this.setTileNoNeighborChange(i, i2, i3, i4)) {
			return false;
		} else {
			this.m7a(i, i2, i3, i4);
			return true;
		}
	}

	public boolean setTileNoNeighborChange(int i, int i2, int i3, int i4) {
		int i5 = 0;
		if(i >= 0 && i2 >= 0 && i3 >= 0 && i < this.f54width && i2 < this.f51depth && i3 < this.height && i4 != this.blocks[(this.height * i2 + i3) * this.f54width + i]) {
			if(i4 == 0 && (i == 0 || i3 == 0 || i == this.f54width - 1 || i3 == this.height - 1) && (float)i2 >= this.getGroundLevel() && (float)i2 < this.getWaterLevel()) {
				i4 = Tile.f62g.blockID;
			}

			this.blocks[(this.height * i2 + i3) * this.f54width + i] = (byte)i4;
			this.calcLightDepths(i, i3, 1, 1);

			while(i5 < this.f47a.size()) {
				((MinecraftServer)this.f47a.get(i5)).mo76a(i, i2, i3);
				++i5;
			}

			return true;
		} else {
			return false;
		}
	}

	public boolean setTileNoUpdate(int i, int i2, int i3, int i4) {
		if(i >= 0 && i2 >= 0 && i3 >= 0 && i < this.f54width && i2 < this.f51depth && i3 < this.height && i4 != this.blocks[(this.height * i2 + i3) * this.f54width + i]) {
			this.blocks[(this.height * i2 + i3) * this.f54width + i] = (byte)i4;
			return true;
		} else {
			return false;
		}
	}

	public void mo51swap(int i, int i2, int i3, int i4, int i5, int i6) {
		int tile = this.getTile(i, i2, i3);
		int tile2 = this.getTile(i4, i5, i6);
		this.setTileNoNeighborChange(i, i2, i3, tile2);
		this.setTileNoNeighborChange(i4, i5, i6, tile);
		this.m7a(i, i2, i3, tile2);
		this.m7a(i4, i5, i6, tile);
	}

	public void tick() {
		++this.tickCount;

		int i;
		for(i = 1; 1 << i < this.f54width; ++i) {
		}

		int i2;
		for(i2 = 1; 1 << i2 < this.height; ++i2) {
		}

		int i3 = this.height - 1;
		int i4 = this.f54width - 1;
		int i5 = this.f51depth - 1;
		int i7;
		int i8;
		if(this.tickCount % 5 == 0) {
			i7 = this.f52e.size();

			for(i8 = 0; i8 < i7; ++i8) {
				Coord i9 = (Coord)this.f52e.remove(0);
				if(i9.f82e > 0) {
					--i9.f82e;
					this.f52e.add(i9);
				} else if(this.m9a(i9.f78a, i9.f79b, i9.f80c)) {
					byte i10 = this.blocks[(i9.f79b * this.height + i9.f80c) * this.f54width + i9.f78a];
					if(i10 == i9.f81d && i10 > 0) {
						Tile.f56a[i10].mo56a(this, i9.f78a, i9.f79b, i9.f80c, this.f49c);
					}
				}
			}
		}

		this.unprocessed += this.f54width * this.height * this.f51depth;
		i7 = this.unprocessed / 200;
		this.unprocessed -= i7 * 200;

		for(i8 = 0; i8 < i7; ++i8) {
			this.f50d = this.f50d * 3 + 1013904223;
			int var13 = this.f50d >> 2;
			int var14 = var13 & i4;
			int i11 = var13 >> i & i3;
			int i12 = var13 >> i + i2 & i5;
			byte b2 = this.blocks[(this.height * i12 + i11) * this.f54width + var14];
			if(Tile.f57b[b2]) {
				Tile.f56a[b2].mo56a(this, var14, i12, i11, this.f49c);
			}
		}

	}

	public void tickEntities() {
		int i = 0;

		while(true) {
			int i2 = i;
			if(i >= this.entities.size()) {
				return;
			}

			((Entity)this.entities.get(i)).mo21tick();
			if(((Entity)this.entities.get(i)).removed) {
				int i3 = i - 1;
				this.entities.remove(i);
				i2 = i3;
			}

			i = i2 + 1;
		}
	}
}
