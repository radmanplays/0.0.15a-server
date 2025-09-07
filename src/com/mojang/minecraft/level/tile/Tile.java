package com.mojang.minecraft.level.tile;

import java.util.Random;

import com.mojang.minecraft.level.LevelServer;
import com.mojang.minecraft.level.liquid.Liquid;
import com.mojang.minecraft.phys.AABB;

public class Tile {
	private static int[] f73s = new int[256];
	public static final Tile[] f56a = new Tile[256];
	public static final boolean[] f57b = new boolean[256];
	public static final Tile stone = new Tile(1, 1);
	public static final Tile f59d = new C0015i(2);
	public static final Tile dirt = new C0010d(3, 2);
	public static final Tile f61f = new Tile(7, 17);
	public static final Tile f62g = new C0014h(8, Liquid.f96b);
	public static final Tile water = new C0012f(9, Liquid.f96b);
	public static final Tile f64i = new C0014h(10, Liquid.f97c);
	public static final Tile f65j = new C0012f(11, Liquid.f97c);
	public static final Tile f66k = new C0011e(12, 18);
	public static final Tile f67l = new C0011e(13, 19);
	public static final Tile f68m = new Tile(14, 32);
	public static final Tile f69n = new Tile(15, 33);
	public static final Tile f70o = new Tile(16, 34);
	public static final Tile f71p = new C0013g(17);
	public static final Tile f72q = new C0009c(18, 22);
	public final int blockID;

	static {
		new Tile(4, 16);
		new Tile(5, 4);
		new C0007a(6);
	}

	protected Tile(int i) {
		new Random();
		f56a[i] = this;
		this.blockID = i;
	}

	protected Tile(int i, int i2) {
		this(i);
	}

	public AABB mo55a(int i, int i2, int i3) {
		return new AABB((float)i, (float)i2, (float)i3, (float)(i + 1), (float)(i2 + 1), (float)(i3 + 1));
	}

	public final void mo59a(int i) {
		f73s[this.blockID] = 16;
	}

	public void mo60a(LevelServer level, int i, int i2, int i3) {
	}

	public void mo61a(LevelServer level, int i, int i2, int i3, int i4) {
	}

	public void mo56a(LevelServer level, int i, int i2, int i3, Random random) {
	}

	public final void mo62a(boolean z) {
		f57b[this.blockID] = z;
	}

	public boolean mo57a() {
		return true;
	}

	public boolean mo58b() {
		return true;
	}

	public Liquid mo63c() {
		return Liquid.f95a;
	}

	public int mo64d() {
		return 0;
	}
}
