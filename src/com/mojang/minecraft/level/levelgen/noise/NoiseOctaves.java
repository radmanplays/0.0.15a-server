package com.mojang.minecraft.level.levelgen.noise;

import java.util.Random;

public final class NoiseOctaves extends NoiseGen {
	private NoisePerlin[] a = new NoisePerlin[8];
	private int b = 8;

	public NoiseOctaves(Random random, int i) {
		for(int i2 = 0; i2 < 8; ++i2) {
			this.a[i2] = new NoisePerlin(random);
		}

	}

	public final double generatenoise(double d, double d2) {
		double d3 = 0.0D;
		double d4 = 1.0D;

		for(int i = 0; i < this.b; ++i) {
			d3 += this.a[i].generatenoise(d / d4, d2 / d4) * d4;
			d4 *= 2.0D;
		}

		return d3;
	}
}
