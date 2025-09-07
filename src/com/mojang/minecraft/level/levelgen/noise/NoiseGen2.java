package com.mojang.minecraft.level.levelgen.noise;

public final class NoiseGen2 extends NoiseGen {
	private NoiseGen a;
	private NoiseGen b;

	public NoiseGen2(NoiseGen cVar, NoiseGen cVar2) {
		this.a = cVar;
		this.b = cVar2;
	}

	public final double generatenoise(double d, double d2) {
		return this.a.generatenoise(this.b.generatenoise(d, d2) + d, d2);
	}
}
