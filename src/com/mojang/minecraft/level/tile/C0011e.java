package com.mojang.minecraft.level.tile;

import com.mojang.minecraft.level.LevelServer;

public final class C0011e extends Tile {
	public C0011e(int i, int i2) {
		super(i, i2);
	}

	private static void m32b(LevelServer level, int i, int i2, int i3) {
		int i4;
		for(i4 = i2; level.getTile(i, i4 - 1, i3) == 0 && i4 > 0; --i4) {
		}

		if(i4 != i2) {
			level.mo51swap(i, i2, i3, i, i4, i3);
		}

	}

	public final void mo60a(LevelServer level, int i, int i2, int i3) {
		m32b(level, i, i2, i3);
	}

	public final void mo61a(LevelServer level, int i, int i2, int i3, int i4) {
		m32b(level, i, i2, i3);
	}
}
