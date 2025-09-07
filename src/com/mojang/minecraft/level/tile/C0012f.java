package com.mojang.minecraft.level.tile;

import java.util.Random;

import com.mojang.minecraft.level.LevelServer;
import com.mojang.minecraft.level.liquid.Liquid;

public final class C0012f extends C0014h {
	protected C0012f(int i, Liquid aVar) {
		super(i, aVar);
		this.f77u = i - 1;
		this.f76t = i;
		this.mo62a(false);
	}

	public final void mo61a(LevelServer level, int i, int i2, int i3, int i4) {
		boolean z = true;
		boolean z2 = false;
		if(level.getTile(i - 1, i2, i3) == 0) {
			z2 = true;
		}

		if(level.getTile(i + 1, i2, i3) == 0) {
			z2 = true;
		}

		if(level.getTile(i, i2, i3 - 1) == 0) {
			z2 = true;
		}

		if(level.getTile(i, i2, i3 + 1) == 0) {
			z2 = true;
		}

		if(level.getTile(i, i2 - 1, i3) != 0) {
			z = z2;
		}

		if(i4 != 0) {
			Liquid c = Tile.f56a[i4].mo63c();
			if(this.f75s == Liquid.f96b && c == Liquid.f97c || c == Liquid.f96b && this.f75s == Liquid.f97c) {
				level.setTile(i, i2, i3, Tile.stone.blockID);
				return;
			}
		}

		if(z) {
			level.setTileNoUpdate(i, i2, i3, this.f77u);
			level.addToTickNextTick(i, i2, i3, this.f77u);
		}

	}

	public final void mo56a(LevelServer level, int i, int i2, int i3, Random random) {
	}
}
