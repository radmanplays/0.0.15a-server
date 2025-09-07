package com.mojang.minecraft.level.levelgen;

import java.util.ArrayList;
import java.util.Random;

import com.mojang.minecraft.level.LevelServer;
import com.mojang.minecraft.level.levelgen.noise.NoiseGen2;
import com.mojang.minecraft.level.levelgen.noise.NoiseOctaves;
import com.mojang.minecraft.level.tile.Tile;
import com.mojang.minecraft.server.MinecraftServer;

public final class LevelGen {
	private MinecraftServer mcserver;
	private int width;
	private int height;
	private int depth;
	private Random rand = new Random();
	private byte[] blocks;
	private int[] coords = new int[1048576];

	public LevelGen(MinecraftServer minecraftServer) {
		this.mcserver = minecraftServer;
	}

	private long a(int i, int i2, int i3, int i4, int i5) {
		byte b = (byte)i5;
		ArrayList arrayList = new ArrayList();
		int i7 = 1;
		int i8 = 1;

		while(true) {
			int i6 = i7;
			if(1 << i7 >= this.width) {
				while(1 << i8 < this.height) {
					++i8;
				}

				int i9 = this.height - 1;
				int i10 = this.width - 1;
				int i11 = 1;
				this.coords[0] = ((i2 << i8) + i3 << i7) + i;
				int i12 = this.width * this.height;

				long j;
				long j2;
				for(j = 0L; i11 > 0; j = j2) {
					--i11;
					int i13 = this.coords[i11];
					if(i11 == 0 && arrayList.size() > 0) {
						System.out.println("IT HAPPENED!");
						this.coords = (int[])arrayList.remove(arrayList.size() - 1);
						i11 = this.coords.length;
					}

					int i14 = i13 >> i6 & i9;
					int i15 = i13 >> i6 + i8;
					int i16 = i13 & i10;

					int i17;
					for(i17 = i16; i17 > 0 && this.blocks[i13 - 1] == 0; --i13) {
						--i17;
					}

					while(i16 < this.width && this.blocks[i13 + i16 - i17] == 0) {
						++i16;
					}

					int i18 = i13 >> i6 + i8;
					if((i13 >> i6 & i9) != i14 || i18 != i15) {
						System.out.println("hoooly fuck");
					}

					boolean z2 = false;
					boolean z3 = false;
					boolean z4 = false;
					j2 = (long)(i16 - i17) + j;
					int i19 = i13;

					for(int i20 = i17; i20 < i16; ++i20) {
						this.blocks[i19] = b;
						boolean b2;
						int z7;
						if(i14 > 0) {
							b2 = this.blocks[i19 - this.width] == 0;
							if(b2 && !z2) {
								if(i11 == this.coords.length) {
									arrayList.add(this.coords);
									this.coords = new int[1048576];
									i11 = 0;
								}

								z7 = i11 + 1;
								this.coords[i11] = i19 - this.width;
								i11 = z7;
							}

							z2 = b2;
						}

						if(i14 < this.height - 1) {
							b2 = this.blocks[this.width + i19] == 0;
							if(b2 && !z3) {
								if(i11 == this.coords.length) {
									arrayList.add(this.coords);
									this.coords = new int[1048576];
									i11 = 0;
								}

								z7 = i11 + 1;
								this.coords[i11] = this.width + i19;
								i11 = z7;
							}

							z3 = b2;
						}

						boolean z;
						if(i15 <= 0) {
							z = z4;
						} else {
							byte var34 = this.blocks[i19 - i12];
							if((b == Tile.f64i.blockID || b == Tile.f65j.blockID) && (var34 == Tile.f62g.blockID || var34 == Tile.water.blockID)) {
								this.blocks[i19 - i12] = (byte)Tile.stone.blockID;
							}

							boolean var35 = var34 == 0;
							if(var35 && !z4) {
								if(i11 == this.coords.length) {
									arrayList.add(this.coords);
									this.coords = new int[1048576];
									i11 = 0;
								}

								int i23 = i11 + 1;
								this.coords[i11] = i19 - i12;
								i11 = i23;
							}

							z = var35;
						}

						++i19;
						z4 = z;
					}
				}

				return j;
			}

			++i7;
		}
	}

	private void m48a() {
		int i = this.width * this.height * this.depth / 10000;
		int i2 = 0;

		for(int i3 = 0; i3 < i; ++i3) {
			int nextInt = this.rand.nextInt(this.width);
			int nextInt2 = this.rand.nextInt(this.depth / 2 - 4);
			int nextInt3 = this.rand.nextInt(this.height);
			if(this.blocks[(this.height * nextInt2 + nextInt3) * this.width + nextInt] == 0) {
				int i4 = i2 + 1;
				this.a(nextInt, nextInt2, nextInt3, 0, Tile.f65j.blockID);
				i2 = i4;
			}
		}

		System.out.println("LavaCount: " + i2);
	}

	private void generateOres(int i, int i2, int i3, int i4) {
		byte b = (byte)i;
		int i5 = this.width;
		int i6 = this.height;
		int i7 = this.depth;
		int i8 = i5 * i6 * i7 / 256 / 64 * i2 / 100;

		for(int i9 = 0; i9 < i8; ++i9) {
			float nextFloat = this.rand.nextFloat() * (float)i5;
			float nextFloat2 = this.rand.nextFloat() * (float)i7;
			float nextFloat3 = this.rand.nextFloat() * (float)i6;
			int nextFloat4 = (int)((this.rand.nextFloat() + this.rand.nextFloat()) * 75.0F * (float)i2 / 100.0F);
			float nextFloat5 = (float)((double)this.rand.nextFloat() * Math.PI * 2.0D);
			float f = 0.0F;
			int i11 = 0;
			float f2 = 0.0F;

			float f3;
			for(float nextFloat6 = (float)((double)this.rand.nextFloat() * Math.PI * 2.0D); i11 < nextFloat4; nextFloat5 = f3) {
				nextFloat = (float)((double)nextFloat + Math.sin((double)nextFloat6) * Math.cos((double)nextFloat5));
				nextFloat3 = (float)((double)nextFloat3 + Math.cos((double)nextFloat6) * Math.cos((double)nextFloat5));
				nextFloat2 = (float)((double)nextFloat2 + Math.sin((double)nextFloat5));
				nextFloat6 += 0.2F * f2;
				f2 = 0.9F * f2 + (this.rand.nextFloat() - this.rand.nextFloat());
				f3 = (0.5F * f + nextFloat5) * 0.5F;
				float nextFloat7 = 0.9F * f + (this.rand.nextFloat() - this.rand.nextFloat());
				float sin = (float)(Math.sin((double)i11 * Math.PI / (double)nextFloat4) * (double)i2 / 100.0D + 1.0D);
				int i12 = (int)(nextFloat - sin);

				while(true) {
					int i13 = i12;
					if(i12 > (int)(nextFloat + sin)) {
						++i11;
						f = nextFloat7;
						break;
					}

					int i14 = (int)(nextFloat2 - sin);

					while(true) {
						int i15 = i14;
						if(i14 > (int)(nextFloat2 + sin)) {
							i12 = i13 + 1;
							break;
						}

						for(int i16 = (int)(nextFloat3 - sin); i16 <= (int)(nextFloat3 + sin); ++i16) {
							float f4 = (float)i13 - nextFloat;
							float f5 = (float)i15 - nextFloat2;
							float f6 = (float)i16 - nextFloat3;
							if(f4 * f4 + f5 * f5 * 2.0F + f6 * f6 < sin * sin && i13 >= 1 && i15 >= 1 && i16 >= 1 && i13 < this.width - 1 && i15 < this.depth - 1 && i16 < this.height - 1) {
								int i17 = (this.height * i15 + i16) * this.width + i13;
								if(this.blocks[i17] == Tile.stone.blockID) {
									this.blocks[i17] = b;
								}
							}
						}

						i14 = i15 + 1;
					}
				}
			}
		}

	}

	private void m50a(int[] iArr) {
		int i = this.width;
		int i2 = this.height;
		int i3 = this.depth;
		NoiseOctaves bVar = new NoiseOctaves(this.rand, 8);
		NoiseOctaves bVar2 = new NoiseOctaves(this.rand, 8);

		for(int i4 = 0; i4 < i; ++i4) {
			for(int i5 = 0; i5 < i2; ++i5) {
				boolean z = bVar.generatenoise((double)i4, (double)i5) > 8.0D;
				boolean z2 = bVar2.generatenoise((double)i4, (double)i5) > 12.0D;
				int i6 = iArr[i5 * i + i4];
				int i7 = (this.height * i6 + i5) * this.width + i4;
				byte b = (byte)(this.blocks[((i6 + 1) * this.height + i5) * this.width + i4] & 255);
				if((b == Tile.f62g.blockID || b == Tile.water.blockID) && i6 <= i3 / 2 - 1 && z2) {
					this.blocks[i7] = (byte)Tile.f67l.blockID;
				}

				if(b == 0) {
					this.blocks[i7] = (byte)(i6 <= i3 / 2 + -1 && z ? Tile.f66k.blockID : Tile.f59d.blockID);
				}
			}
		}

	}

	private void m51b(int[] array) {
		int width = this.width;
		int n = this.width * this.height / 4000;

		for(int i = 0; i < n; ++i) {
			int nextInt = this.rand.nextInt(this.width);
			int nextInt2 = this.rand.nextInt(this.height);

			for(int j = 0; j < 20; ++j) {
				int n2 = nextInt;
				int n3 = nextInt2;

				for(int k = 0; k < 20; ++k) {
					n2 += this.rand.nextInt(6) - this.rand.nextInt(6);
					n3 += this.rand.nextInt(6) - this.rand.nextInt(6);
					if(n2 >= 0 && n3 >= 0 && n2 < this.width && n3 < this.height) {
						int n4 = array[n2 + n3 * width] + 1;
						int n5 = this.rand.nextInt(3) + 4;
						boolean n6 = true;

						int l;
						int n8;
						int n9;
						int n10;
						for(l = n4; l <= n4 + 1 + n5; ++l) {
							byte n7 = 1;
							if(l >= n4 + 1 + n5 - 2) {
								n7 = 2;
							}

							for(n8 = n2 - n7; n8 <= n2 + n7 && n6; ++n8) {
								for(n9 = n3 - n7; n9 <= n3 + n7 && n6; ++n9) {
									if(n8 >= 0 && l >= 0 && n9 >= 0 && n8 < this.width && l < this.depth && n9 < this.height) {
										n10 = this.blocks[(l * this.height + n9) * this.width + n8] & 255;
										if(n10 != 0) {
											n6 = false;
										}
									} else {
										n6 = false;
									}
								}
							}
						}

						if(n6) {
							l = (n4 * this.height + n3) * this.width + n2;
							int var22 = this.blocks[((n4 - 1) * this.height + n3) * this.width + n2] & 255;
							if(var22 == Tile.f59d.blockID && n4 < this.depth - n5 - 1) {
								this.blocks[l - 1 * this.width * this.height] = (byte)Tile.dirt.blockID;

								for(n8 = n4 - 3 + n5; n8 <= n4 + n5; ++n8) {
									n9 = n8 - (n4 + n5);
									n10 = 1 - n9 / 2;

									for(int n11 = n2 - n10; n11 <= n2 + n10; ++n11) {
										var22 = n11 - n2;

										for(int n12 = n3 - n10; n12 <= n3 + n10; ++n12) {
											int n13 = n12 - n3;
											if(Math.abs(var22) != n10 || Math.abs(n13) != n10 || this.rand.nextInt(2) != 0 && n9 != 0) {
												this.blocks[(n8 * this.height + n12) * this.width + n11] = (byte)Tile.f72q.blockID;
											}
										}
									}
								}

								for(n8 = 0; n8 < n5; ++n8) {
									this.blocks[l + n8 * this.width * this.height] = (byte)Tile.f71p.blockID;
								}
							}
						}
					}
				}
			}
		}

	}

	public final LevelServer generateLevel(String str, int i, int i2, int i3) {
		this.mcserver.setMainText("Generating level");
		this.width = 256;
		this.height = 256;
		this.depth = 64;
		this.blocks = new byte[4194304];
		this.mcserver.setProgressText("Raising..");
		NoiseGen2 noiseGen2 = new NoiseGen2(new NoiseOctaves(this.rand, 8), new NoiseOctaves(this.rand, 8));
		NoiseOctaves noiseOctaves = new NoiseOctaves(this.rand, 8);
		int[] iArr = new int[this.width * this.height];
		float n3 = 1.3F;

		for(int array2 = 0; array2 < this.width; ++array2) {
			for(int array3 = 0; array3 < this.height; ++array3) {
				double noiseGen3 = noiseGen2.generatenoise((double)((float)array2 * 1.3F), (double)((float)array3 * 1.3F)) / 8.0D - 8.0D;
				double array4 = noiseGen2.generatenoise((double)((float)array2 * 1.3F), (double)((float)array3 * 1.3F)) / 6.0D + 6.0D;
				if(noiseOctaves.generatenoise((double)array2, (double)array3) / 8.0D > 0.0D) {
					array4 = noiseGen3;
				}

				double n9 = Math.max(noiseGen3, array4) / 2.0D;
				if(n9 < 0.0D) {
					n9 /= 2.0D;
				}

				iArr[array2 + array3 * this.width] = (int)n9;
			}
		}

		this.mcserver.setProgressText("Eroding..");
		int[] var36 = iArr;
		NoiseGen2 var37 = new NoiseGen2(new NoiseOctaves(this.rand, 8), new NoiseOctaves(this.rand, 8));
		NoiseGen2 noiseGen4 = new NoiseGen2(new NoiseOctaves(this.rand, 8), new NoiseOctaves(this.rand, 8));

		int l;
		for(int var38 = 0; var38 < this.width; ++var38) {
			for(i = 0; i < this.height; ++i) {
				double width = var37.generatenoise((double)(var38 << 1), (double)(i << 1)) / 8.0D;
				l = noiseGen4.generatenoise((double)(var38 << 1), (double)(i << 1)) > 0.0D ? 1 : 0;
				if(width > 2.0D) {
					int noiseOctaves2 = var36[var38 + i * this.width];
					noiseOctaves2 = ((noiseOctaves2 - l) / 2 << 1) + l;
					var36[var38 + i * this.width] = noiseOctaves2;
				}
			}
		}

		this.mcserver.setProgressText("Soiling..");
		int[] var40 = iArr;
		int var39 = this.width;
		int var42 = this.height;
		l = this.depth;
		NoiseOctaves var43 = new NoiseOctaves(this.rand, 8);

		int nanoTime;
		int k;
		int j5;
		int k1;
		int n10;
		int level;
		for(nanoTime = 0; nanoTime < var39; ++nanoTime) {
			for(k = 0; k < var42; ++k) {
				int n29 = (int)(var43.generatenoise((double)nanoTime, (double)k) / 24.0D) - 4;
				int n15 = var40[nanoTime + k * var39] + l / 2;
				j5 = n15 + n29;
				var40[nanoTime + k * var39] = Math.max(n15, j5);

				for(k1 = 0; k1 < l; ++k1) {
					n10 = (k1 * this.height + k) * this.width + nanoTime;
					level = 0;
					if(k1 <= n15) {
						level = Tile.dirt.blockID;
					}

					if(k1 <= j5) {
						level = Tile.stone.blockID;
					}

					this.blocks[n10] = (byte)level;
				}
			}
		}

		this.mcserver.setProgressText("Carving..");
		boolean var41 = true;
		var42 = this.width;
		l = this.height;
		i = this.depth;
		nanoTime = var42 * l * i / 256 / 64;

		for(k = 0; k < nanoTime; ++k) {
			float var45 = this.rand.nextFloat() * (float)var42;
			float var47 = this.rand.nextFloat() * (float)i;
			float var48 = this.rand.nextFloat() * (float)l;
			k1 = (int)((this.rand.nextFloat() + this.rand.nextFloat()) * 75.0F);
			float var49 = (float)((double)this.rand.nextFloat() * Math.PI * 2.0D);
			float var50 = 0.0F;
			float n11 = (float)((double)this.rand.nextFloat() * Math.PI * 2.0D);
			float nextInt2 = 0.0F;

			for(int n21 = 0; n21 < k1; ++n21) {
				var45 += (float)(Math.sin((double)var49) * Math.cos((double)n11));
				var48 += (float)(Math.cos((double)var49) * Math.cos((double)n11));
				var47 += (float)Math.sin((double)n11);
				var49 += var50 * 0.2F;
				var50 *= 0.9F;
				var50 += this.rand.nextFloat() - this.rand.nextFloat();
				n11 += nextInt2 * 0.5F;
				n11 *= 0.5F;
				nextInt2 *= 0.9F;
				nextInt2 += this.rand.nextFloat() - this.rand.nextFloat();
				float n22 = (float)(Math.sin((double)n21 * Math.PI / (double)k1) * 2.5D + 1.0D);

				for(int n23 = (int)(var45 - n22); n23 <= (int)(var45 + n22); ++n23) {
					for(int n24 = (int)(var47 - n22); n24 <= (int)(var47 + n22); ++n24) {
						for(var39 = (int)(var48 - n22); var39 <= (int)(var48 + n22); ++var39) {
							float n25 = (float)n23 - var45;
							float n26 = (float)n24 - var47;
							float n27 = (float)var39 - var48;
							n25 = n25 * n25 + n26 * n26 * 2.0F + n27 * n27;
							if(n25 < n22 * n22 && n23 >= 1 && n24 >= 1 && var39 >= 1 && n23 < this.width - 1 && n24 < this.depth - 1 && var39 < this.height - 1) {
								int n28 = (n24 * this.height + var39) * this.width + n23;
								if(this.blocks[n28] == Tile.stone.blockID) {
									this.blocks[n28] = 0;
								}
							}
						}
					}
				}
			}
		}

		this.generateOres(Tile.f70o.blockID, 90, 1, 4);
		this.generateOres(Tile.f69n.blockID, 70, 2, 4);
		this.generateOres(Tile.f68m.blockID, 50, 3, 4);
		this.mcserver.setProgressText("Watering..");
		long var44 = System.nanoTime();
		long var46 = 0L;
		j5 = Tile.water.blockID;

		for(k1 = 0; k1 < this.width; ++k1) {
			var46 += this.a(k1, this.depth / 2 - 1, 0, 0, j5);
			var46 += this.a(k1, this.depth / 2 - 1, this.height - 1, 0, j5);
		}

		for(k1 = 0; k1 < this.height; ++k1) {
			var46 += this.a(0, this.depth / 2 - 1, k1, 0, j5);
			var46 += this.a(this.width - 1, this.depth / 2 - 1, k1, 0, j5);
		}

		k1 = this.width * this.height / 200;

		for(n10 = 0; n10 < k1; ++n10) {
			level = this.rand.nextInt(this.width);
			int var51 = this.depth / 2 - 1 - this.rand.nextInt(3);
			int var53 = this.rand.nextInt(this.height);
			if(this.blocks[(var51 * this.height + var53) * this.width + level] == 0) {
				var46 += this.a(level, var51, var53, 0, j5);
			}
		}

		System.out.println("Flood filled " + var46 + " tiles in " + (double)(System.nanoTime() - var44) / 1000000.0D + " ms");
		this.mcserver.setProgressText("Melting..");
		this.m48a();
		this.mcserver.setProgressText("Growing..");
		this.m50a(iArr);
		this.mcserver.setProgressText("Planting..");
		this.m51b(iArr);
		LevelServer var52 = new LevelServer();
		var52.setData(256, 64, 256, this.blocks);
		var52.createTime = System.currentTimeMillis();
		var52.creator = str;
		var52.f53name = "A Nice World";
		return var52;
	}
}
