package com.mojang.minecraft;

import java.io.Serializable;
import java.util.ArrayList;

import com.mojang.minecraft.gui.Interface;
import com.mojang.minecraft.level.LevelServer;
import com.mojang.minecraft.level.liquid.Liquid;
import com.mojang.minecraft.net.Empty;
import com.mojang.minecraft.phys.AABB;

public class Entity implements Serializable {
	public static final long serialVersionUID = 0L;
	public AABB f12bb;
	protected float bbHeight = 1.8F;
	protected float bbWidth = 0.6F;
	public float heightOffset = 0.0F;
	public boolean horizontalCollision = false;
	protected LevelServer f13level;
	public boolean onGround = false;
	public boolean removed = false;
	public float f14x;
	public float f15xRot;
	public float f16xRotO;
	public float f17xd;
	public float f18xo;
	public float f19y;
	public float f20yRot;
	public float f21yRotO;
	public float f22yd;
	public float f23yo;
	public float f24z;
	public float f25zd;
	public float f26zo;

	public Entity(LevelServer level) {
		this.f13level = level;
		this.setPos(0.0F, 0.0F, 0.0F);
	}

	public float getBrightness() {
		return this.f13level.getBrightness((int)this.f14x, (int)(this.f19y + this.heightOffset / 2.0F), (int)this.f24z);
	}

	public void interpolateTurn(float f, float f2) {
		this.f20yRot = (float)((double)this.f20yRot + (double)f * 0.15D);
		this.f15xRot = (float)((double)this.f15xRot - (double)f2 * 0.15D);
		if(this.f15xRot < -90.0F) {
			this.f15xRot = -90.0F;
		}

		if(this.f15xRot > 90.0F) {
			this.f15xRot = 90.0F;
		}

	}

	public boolean isFree(float f, float f2, float f3) {
		AABB cloneMove = this.f12bb.cloneMove(f, f2, f3);
		return this.f13level.getCubes(cloneMove).size() <= 0 && !this.f13level.containsAnyLiquid(cloneMove);
	}

	public boolean isInLava() {
		return this.f13level.containsLiquid(this.f12bb.mo72grow(0.0F, -0.4F, 0.0F), Liquid.f97c);
	}

	public boolean isInWater() {
		return this.f13level.containsLiquid(this.f12bb.mo72grow(0.0F, -0.4F, 0.0F), Liquid.f96b);
	}

	public boolean mo9isLit() {
		return this.f13level.mo42isLit((int)this.f14x, (int)this.f19y, (int)this.f24z);
	}

	public void mo10move(float f, float f2, float f3) {
		boolean z = true;
		ArrayList cubes = this.f13level.getCubes(this.f12bb.expand(f, f2, f3));
		float f4 = f2;

		for(int f5 = 0; f5 < cubes.size(); ++f5) {
			f4 = ((AABB)cubes.get(f5)).clipYCollide(this.f12bb, f4);
		}

		this.f12bb.mo74move(0.0F, f4, 0.0F);
		float var10 = f;

		for(int f6 = 0; f6 < cubes.size(); ++f6) {
			var10 = ((AABB)cubes.get(f6)).clipXCollide(this.f12bb, var10);
		}

		this.f12bb.mo74move(var10, 0.0F, 0.0F);
		float var11 = f3;

		for(int i3 = 0; i3 < cubes.size(); ++i3) {
			var11 = ((AABB)cubes.get(i3)).clipZCollide(this.f12bb, var11);
		}

		this.f12bb.mo74move(0.0F, 0.0F, var11);
		this.horizontalCollision = f != var10 || f3 != var11;
		if(f2 == f4 || f2 >= 0.0F) {
			z = false;
		}

		this.onGround = z;
		if(f != var10) {
			this.f17xd = 0.0F;
		}

		if(f2 != f4) {
			this.f22yd = 0.0F;
		}

		if(f3 != var11) {
			this.f25zd = 0.0F;
		}

		this.f14x = (this.f12bb.f99x0 + this.f12bb.f100x1) / 2.0F;
		this.f19y = this.f12bb.f101y0 + this.heightOffset;
		this.f24z = (this.f12bb.f103z0 + this.f12bb.f104z1) / 2.0F;
	}

	public void moveRelative(float f, float f2, float f3) {
		float f4 = 1.0F;
		float sqrt = (float)Math.sqrt((double)(f * f + f2 * f2));
		if(sqrt >= 0.01F) {
			if(sqrt >= 1.0F) {
				f4 = sqrt;
			}

			float f5 = f3 / f4;
			float f6 = f * f5;
			float f7 = f5 * f2;
			float sin = (float)Math.sin((double)this.f20yRot * Math.PI / 180.0D);
			float cos = (float)Math.cos((double)this.f20yRot * Math.PI / 180.0D);
			this.f17xd += f6 * cos - f7 * sin;
			this.f25zd += f7 * cos + f6 * sin;
		}

	}

	public void moveTo(float f, float f2, float f3, float f4, float f5) {
		this.f14x = f;
		this.f18xo = f;
		this.f19y = f2;
		this.f23yo = f2;
		this.f24z = f3;
		this.f26zo = f3;
		this.f15xRot = f4;
		this.f20yRot = f5;
		this.setPos(f, f2, f3);
	}

	public void remove() {
		this.removed = true;
	}

	public void render(Interface aVar, float f) {
	}

	public void resetPos() {
		if(this.f13level != null) {
			float f = (float)this.f13level.xSpawn + 0.5F;
			float f2 = (float)this.f13level.zSpawn + 0.5F;

			for(float f3 = (float)this.f13level.ySpawn; f3 > 0.0F; ++f3) {
				this.setPos(f, f3, f2);
				if(this.f13level.getCubes(this.f12bb).size() == 0) {
					break;
				}
			}

			this.f25zd = 0.0F;
			this.f22yd = 0.0F;
			this.f17xd = 0.0F;
			this.f20yRot = this.f13level.rotSpawn;
			this.f15xRot = 0.0F;
		}

	}

	public void setLevel(LevelServer level) {
		this.f13level = level;
	}

	public void setPos(float f, float f2, float f3) {
		this.f14x = f;
		this.f19y = f2;
		this.f24z = f3;
		float f4 = this.bbWidth / 2.0F;
		float f5 = this.bbHeight / 2.0F;
		this.f12bb = new AABB(f - f4, f2 - f5, f3 - f4, f + f4, f5 + f2, f4 + f3);
	}

	public void setPos(Empty bVar) {
		this.setPos(this.f14x, this.f19y, this.f24z);
		this.setRot(this.f20yRot, this.f15xRot);
	}

	public void setRot(float f, float f2) {
		this.f20yRot = f;
		this.f15xRot = f2;
	}

	public void setSize(float f, float f2) {
		this.bbWidth = f;
		this.bbHeight = f2;
	}

	public void mo21tick() {
		this.f18xo = this.f14x;
		this.f23yo = this.f19y;
		this.f26zo = this.f24z;
		this.f16xRotO = this.f15xRot;
		this.f21yRotO = this.f20yRot;
	}

	public void mo22turn(float f, float f2) {
		float f3 = this.f15xRot;
		float f4 = this.f20yRot;
		this.f20yRot = (float)((double)this.f20yRot + (double)f * 0.15D);
		this.f15xRot = (float)((double)this.f15xRot - (double)f2 * 0.15D);
		if(this.f15xRot < -90.0F) {
			this.f15xRot = -90.0F;
		}

		if(this.f15xRot > 90.0F) {
			this.f15xRot = 90.0F;
		}

		this.f16xRotO += this.f15xRot - f3;
		this.f21yRotO += this.f20yRot - f4;
	}
}
