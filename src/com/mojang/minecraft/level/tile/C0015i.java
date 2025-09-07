package com.mojang.minecraft.level.tile;

import java.util.Random;

import com.mojang.minecraft.level.LevelServer;

public final class C0015i extends Tile {
	protected C0015i(int i) {
		super(2);
		this.mo62a(true);
	}

	public final void mo56a(LevelServer level, int i, int i2, int i3, Random random) {
		if(random.nextInt(4) == 0) {
			if(!level.mo42isLit(i, i2 + 1, i3)) {
				level.setTile(i, i2, i3, Tile.dirt.blockID);
				return;
			}

			for(int i4 = 0; i4 < 4; ++i4) {
				int nextInt = random.nextInt(3) + i - 1;
				int nextInt2 = random.nextInt(5) + i2 - 3;
				int nextInt3 = random.nextInt(3) + i3 - 1;
				if(level.getTile(nextInt, nextInt2, nextInt3) == Tile.dirt.blockID && level.mo42isLit(nextInt, nextInt2 + 1, nextInt3)) {
					level.setTile(nextInt, nextInt2, nextInt3, Tile.f59d.blockID);
				}
			}
		}

	}
}
