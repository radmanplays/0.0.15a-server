package com.mojang.minecraft.level.liquid;

public final class Liquid {
	private static Liquid[] f98d = new Liquid[4];
	public static final Liquid f95a = new Liquid(0);
	public static final Liquid f96b = new Liquid(1);
	public static final Liquid f97c = new Liquid(2);

	private Liquid(int i) {
		f98d[i] = this;
	}
}
