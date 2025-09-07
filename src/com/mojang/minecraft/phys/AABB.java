package com.mojang.minecraft.phys;

import java.io.Serializable;

public class AABB implements Serializable {
	public static final long serialVersionUID = 0L;
	private float epsilon = 0.0F;
	public float f99x0;
	public float f100x1;
	public float f101y0;
	public float f102y1;
	public float f103z0;
	public float f104z1;

	public AABB(float f, float f2, float f3, float f4, float f5, float f6) {
		this.f99x0 = f;
		this.f101y0 = f2;
		this.f103z0 = f3;
		this.f100x1 = f4;
		this.f102y1 = f5;
		this.f104z1 = f6;
	}

	public float clipXCollide(AABB aabb, float f) {
		if(aabb.f102y1 > this.f101y0 && aabb.f101y0 < this.f102y1 && aabb.f104z1 > this.f103z0 && aabb.f103z0 < this.f104z1) {
			if(f > 0.0F && aabb.f100x1 <= this.f99x0) {
				float f2 = this.f99x0 - aabb.f100x1 - this.epsilon;
			}

			if(f < 0.0F && aabb.f99x0 >= this.f100x1) {
				float f3 = this.f100x1 - aabb.f99x0 + this.epsilon;
			}

			return f;
		} else {
			return f;
		}
	}

	public float clipYCollide(AABB aabb, float f) {
		if(aabb.f100x1 > this.f99x0 && aabb.f99x0 < this.f100x1 && aabb.f104z1 > this.f103z0 && aabb.f103z0 < this.f104z1) {
			if(f > 0.0F && aabb.f102y1 <= this.f101y0) {
				float f2 = this.f101y0 - aabb.f102y1 - this.epsilon;
			}

			if(f < 0.0F && aabb.f101y0 >= this.f102y1) {
				float f3 = this.f102y1 - aabb.f101y0 + this.epsilon;
			}

			return f;
		} else {
			return f;
		}
	}

	public float clipZCollide(AABB aabb, float f) {
		if(aabb.f100x1 > this.f99x0 && aabb.f99x0 < this.f100x1 && aabb.f102y1 > this.f101y0 && aabb.f101y0 < this.f102y1) {
			if(f > 0.0F && aabb.f104z1 <= this.f103z0) {
				float f2 = this.f103z0 - aabb.f104z1 - this.epsilon;
			}

			if(f < 0.0F && aabb.f103z0 >= this.f104z1) {
				float f3 = this.f104z1 - aabb.f103z0 + this.epsilon;
			}

			return f;
		} else {
			return f;
		}
	}

	public AABB cloneMove(float f, float f2, float f3) {
		return new AABB(this.f99x0 + f3, this.f101y0 + f2, this.f103z0 + f3, this.f100x1 + f, this.f102y1 + f2, this.f104z1 + f3);
	}

	public AABB expand(float f, float f2, float f3) {
		float f4 = this.f99x0;
		float f5 = this.f101y0;
		float f6 = this.f103z0;
		float f7 = this.f100x1;
		float f8 = this.f102y1;
		float f9 = this.f104z1;
		if(f < 0.0F) {
			f4 += f;
		}

		if(f > 0.0F) {
			f7 += f;
		}

		if(f2 < 0.0F) {
			f5 += f2;
		}

		if(f2 > 0.0F) {
			f8 += f2;
		}

		if(f3 < 0.0F) {
			f6 += f3;
		}

		if(f3 > 0.0F) {
			f9 += f3;
		}

		return new AABB(f4, f5, f6, f7, f8, f9);
	}

	public AABB mo72grow(float f, float f2, float f3) {
		return new AABB(this.f99x0 - f, this.f101y0 - f2, this.f103z0 - f3, this.f100x1 + f, this.f102y1 + f2, this.f104z1 + f3);
	}

	public boolean intersects(AABB aabb) {
		return aabb.f100x1 > this.f99x0 && aabb.f99x0 < this.f100x1 && aabb.f102y1 > this.f101y0 && aabb.f101y0 < this.f102y1 && aabb.f104z1 > this.f103z0 && aabb.f103z0 < this.f104z1;
	}

	public void mo74move(float f, float f2, float f3) {
		this.f99x0 += f;
		this.f101y0 += f2;
		this.f103z0 += f3;
		this.f100x1 += f;
		this.f102y1 += f2;
		this.f104z1 += f3;
	}
}
