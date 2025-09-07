package com.mojang.minecraft.level.tile;

import java.util.Random;

import com.mojang.minecraft.level.LevelServer;
import com.mojang.minecraft.phys.AABB;

public final class C0007a extends Tile {
	protected C0007a(int i) {
		super(6);
		this.mo62a(true);
	}

	public final AABB mo55a(int i, int i2, int i3) {
		return null;
	}

	public final void mo56a(LevelServer level, int i, int i2, int i3, Random random) {
		int tile = level.getTile(i, i2 - 1, i3);
		if(!level.mo42isLit(i, i2, i3) || tile != Tile.dirt.blockID && tile != Tile.f59d.blockID) {
			level.setTile(i, i2, i3, 0);
		}

	}

	public final boolean mo57a() {
		return false;
	}

	public final boolean mo58b() {
		return false;
	}
}
