package com.mojang.minecraft.level.levelgen.noise;

import java.util.Random;

public final class NoisePerlin extends NoiseGen {
	private int[] a;

	public NoisePerlin() {
		this(new Random());
	}

	public NoisePerlin(Random random) {
		this.a = new int[512];

		int i2;
		for(i2 = 0; i2 < 256; this.a[i2] = i2++) {
		}

		for(i2 = 0; i2 < 256; ++i2) {
			int nextInt = random.nextInt(256 - i2) + i2;
			int i3 = this.a[i2];
			this.a[i2] = this.a[nextInt];
			this.a[nextInt] = i3;
			this.a[i2 + 256] = this.a[i2];
		}

	}

	private static double a(double d) {
		return d * d * d * ((6.0D * d - 15.0D) * d + 10.0D);
	}

	private static double a(double d, double d2, double d3) {
		return (d3 - d2) * d + d2;
	}

	private static double a(int i, double d, double d2, double d3) {
		int i2 = i & 15;
		double d4 = i2 < 8 ? d : d2;
		double d5 = i2 < 4 ? d2 : (i2 != 12 && i2 != 14 ? d3 : d);
		if((i2 & 1) != 0) {
			d4 = -d4;
		}

		if((i2 & 2) != 0) {
			d5 = -d5;
		}

		return d5 + d4;
	}

	public final double generatenoise(double d, double d2) {
		int floor = (int)Math.floor(d) & 255;
		int floor2 = (int)Math.floor(d2) & 255;
		int floor3 = (int)Math.floor(0.0D) & 255;
		double floor4 = d - Math.floor(d);
		double floor5 = d2 - Math.floor(d2);
		double floor6 = 0.0D - Math.floor(0.0D);
		double a = a(floor4);
		double a2 = a(floor5);
		int i = this.a[floor] + floor2;
		int i2 = this.a[i] + floor3;
		int i3 = this.a[i + 1] + floor3;
		int i4 = this.a[floor + 1] + floor2;
		int i5 = this.a[i4] + floor3;
		int i6 = this.a[i4 + 1] + floor3;
		return a(a(floor6), a(a2, a(a, a(this.a[i2], floor4, floor5, floor6), a(this.a[i5], floor4 - 1.0D, floor5, floor6)), a(a, a(this.a[i3], floor4, floor5 - 1.0D, floor6), a(this.a[i6], floor4 - 1.0D, floor5 - 1.0D, floor6))), a(a2, a(a, a(this.a[i2 + 1], floor4, floor5, floor6 - 1.0D), a(this.a[i5 + 1], floor4 - 1.0D, floor5, floor6 - 1.0D)), a(a, a(this.a[i3 + 1], floor4, floor5 - 1.0D, floor6 - 1.0D), a(this.a[i6 + 1], floor4 - 1.0D, floor5 - 1.0D, floor6 - 1.0D))));
	}
}
