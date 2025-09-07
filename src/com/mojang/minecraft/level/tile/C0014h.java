package com.mojang.minecraft.level.tile;

import java.util.Random;

import com.mojang.minecraft.level.LevelServer;
import com.mojang.minecraft.level.liquid.Liquid;
import com.mojang.minecraft.phys.AABB;

public class C0014h extends Tile {
	protected Liquid f75s;
	protected int f76t;
	protected int f77u;

	protected C0014h(int i, Liquid aVar) {
		super(i);
		this.f75s = aVar;
		this.f77u = i;
		this.f76t = i + 1;
		this.mo62a(true);
		if(aVar == Liquid.f97c) {
			this.mo59a(16);
		}

	}

	private boolean m37b(LevelServer level, int i, int i2, int i3) {
		if(level.getTile(i, i2, i3) == 0 && level.setTile(i, i2, i3, this.f77u)) {
			level.addToTickNextTick(i, i2, i3, this.f77u);
		}

		return false;
	}

	public final AABB mo55a(int i, int i2, int i3) {
		return null;
	}

	public final void mo60a(LevelServer level, int i, int i2, int i3) {
		level.addToTickNextTick(i, i2, i3, this.f77u);
	}

	public void mo61a(LevelServer level, int i, int i2, int i3, int i4) {
		if(i4 != 0) {
			Liquid c = Tile.f56a[i4].mo63c();
			if(this.f75s == Liquid.f96b && c == Liquid.f97c || c == Liquid.f96b && this.f75s == Liquid.f97c) {
				level.setTile(i, i2, i3, Tile.stone.blockID);
				return;
			}
		}

		level.addToTickNextTick(i, i2, i3, i4);
	}

	public void mo56a(LevelServer level, int i, int i2, int i3, Random random) {
		boolean z = false;

		boolean i4;
		do {
			--i2;
			if(level.getTile(i, i2, i3) != 0) {
				break;
			}

			i4 = level.setTile(i, i2, i3, this.f77u);
			if(i4) {
				z = true;
			}
		} while(i4 && this.f75s != Liquid.f97c);

		int var8 = i2 + 1;
		if(this.f75s == Liquid.f96b || !z) {
			z = z | this.m37b(level, i - 1, var8, i3) | this.m37b(level, i + 1, var8, i3) | this.m37b(level, i, var8, i3 - 1) | this.m37b(level, i, var8, i3 + 1);
		}

		if(!z) {
			level.setTileNoUpdate(i, var8, i3, this.f76t);
		} else {
			level.addToTickNextTick(i, var8, i3, this.f77u);
		}

	}

	public final boolean mo57a() {
		return true;
	}

	public final boolean mo58b() {
		return false;
	}

	public final Liquid mo63c() {
		return this.f75s;
	}

	public final int mo64d() {
		return this.f75s == Liquid.f97c ? 5 : 0;
	}
}
