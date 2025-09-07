package com.mojang.minecraft.server;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.logging.Level;
import java.util.logging.Logger;

import com.mojang.comm.SocketConnection;
import com.mojang.minecraft.level.LevelServer;
import com.mojang.minecraft.level.tile.Tile;
import com.mojang.minecraft.net.Packets;

public final class PlayerInstance {
	private static Logger svLogger = MinecraftServer.logger;
	public final SocketConnection networkManager;
	public String playerUsername = "";
	public final int playerID;
	private final MinecraftServer mcServer;
	private boolean f136f = false;
	private boolean f137g = false;
	private ArrayList list1 = new ArrayList();
	private int f139i;
	private int f140j;
	private int f141k;
	private int f142l;
	private int f143m;
	private int f144n = 0;
	private volatile byte[] f145o = null;
	private long lastMoveTime = System.currentTimeMillis();

	public PlayerInstance(MinecraftServer minecraftServer, SocketConnection bVar, int i) {
		this.mcServer = minecraftServer;
		this.networkManager = bVar;
		this.playerID = i;
		bVar.f7e = this;
		LevelServer level = minecraftServer.level;
		this.f139i = (level.xSpawn << 5) + 16;
		this.f140j = (level.ySpawn << 5) + 16;
		this.f141k = (level.zSpawn << 5) + 16;
		this.f143m = (int)(level.rotSpawn * 256.0F / 360.0F);
		this.f142l = 0;
		if(i == -1) {
			this.f136f = false;
		}

	}

	public final void mo94a() {
		int i = 0;
		if(this.f145o != null) {
			LevelServer level = this.mcServer.level;
			byte[] bArr = new byte[1024];
			int length = this.f145o.length;
			this.networkManager.mo3a(Packets.c, new Object[0]);

			int i4;
			for(int i2 = 0; length > 0; i2 += i4) {
				i4 = length > bArr.length ? bArr.length : length;
				System.arraycopy(this.f145o, i2, bArr, 0, i4);
				this.networkManager.mo3a(Packets.d, new Object[]{Integer.valueOf(i4), bArr, Integer.valueOf((i2 + i4) * 100 / this.f145o.length)});
				length -= i4;
			}

			this.networkManager.mo3a(Packets.e, new Object[]{Integer.valueOf(level.f54width), Integer.valueOf(level.f51depth), Integer.valueOf(level.height)});
			this.networkManager.mo3a(Packets.h, new Object[]{Integer.valueOf(-1), this.playerUsername, Integer.valueOf(this.f139i), Integer.valueOf(this.f140j), Integer.valueOf(this.f141k), Integer.valueOf(this.f143m), Integer.valueOf(this.f142l)});
			this.mcServer.mo80a(this, Packets.h, new Object[]{Integer.valueOf(this.playerID), this.playerUsername, Integer.valueOf((level.xSpawn << 5) + 16), Integer.valueOf((level.ySpawn << 5) + 16), Integer.valueOf((level.zSpawn << 5) + 16), Integer.valueOf((int)(level.rotSpawn * 256.0F / 360.0F)), Integer.valueOf(0)});
			Iterator i5 = this.mcServer.f114j.iterator();

			while(i5.hasNext()) {
				PlayerInstance i41 = (PlayerInstance)i5.next();
				if(i41 != null && i41 != this && i41.f136f) {
					this.networkManager.mo3a(Packets.h, new Object[]{Integer.valueOf(i41.playerID), i41.playerUsername, Integer.valueOf(i41.f139i), Integer.valueOf(i41.f140j), Integer.valueOf(i41.f141k), Integer.valueOf(i41.f143m), Integer.valueOf(i41.f142l)});
				}
			}

			this.f137g = true;

			while(true) {
				i4 = i;
				if(i >= this.list1.size()) {
					this.list1 = null;
					this.f145o = null;
					return;
				}

				int i51 = i + 1;
				i = i51 + 1;
				this.mo99b((Packets)this.list1.get(i4), (Object[])this.list1.get(i51));
			}
		}
	}

	public final void mo95a(Packets aVar, Object[] objArr) {
		if(aVar == Packets.IDENTIFICATION) {
			String byteValue3 = ((String)objArr[0]).trim();
			
		    for (PlayerInstance other : mcServer.f114j) {
		        if (other != null && other.playerUsername.equalsIgnoreCase(byteValue3)) {
		            networkManager.mo3a(Packets.DISCONNECTION, new Object[]{"That username is already in use!"});
		            svLogger.info(this + " tried to log in as " + byteValue3 + " but that name is already taken.");
		            mcServer.mo79a(this);
		            return;
		        }
		    }
			svLogger.info(this + " logged in as " + byteValue3);
			this.f136f = true;
			this.playerUsername = byteValue3;
			this.networkManager.mo3a(Packets.IDENTIFICATION, new Object[]{byteValue3});
			(new MonitorBlocksThread(this, this.mcServer.level.copyBlocks())).start();
		} else if(aVar != Packets.f29c) {
			short shortValue4;
			short shortValue5;
			byte byteValue4;
			if(aVar == Packets.f) {
				short byteValue31 = ((Short)objArr[0]).shortValue();
				shortValue4 = ((Short)objArr[1]).shortValue();
				shortValue5 = ((Short)objArr[2]).shortValue();
				byte shortValue6 = ((Byte)objArr[3]).byteValue();
				byteValue4 = ((Byte)objArr[4]).byteValue();
				LevelServer byteValue5 = this.mcServer.level;
				if(shortValue6 == 0) {
					byteValue5.setTile(byteValue31, shortValue4, shortValue5, 0);
					return;
				}

				Tile i = Tile.f56a[byteValue5.getTile(byteValue31, shortValue4, shortValue5)];
				if(i == null || i == Tile.f62g || i == Tile.water || i == Tile.f64i || i == Tile.f65j) {
					byteValue5.setTile(byteValue31, shortValue4, shortValue5, byteValue4);
					Tile.f56a[byteValue4].mo60a(byteValue5, byteValue31, shortValue4, shortValue5);
				}
			} else if(aVar == Packets.i && this.f137g) {
				this.lastMoveTime = System.currentTimeMillis();
				byte byteValue32 = ((Byte)objArr[0]).byteValue();
				shortValue4 = ((Short)objArr[1]).shortValue();
				shortValue5 = ((Short)objArr[2]).shortValue();
				short shortValue61 = ((Short)objArr[3]).shortValue();
				byteValue4 = ((Byte)objArr[4]).byteValue();
				byte byteValue51 = ((Byte)objArr[5]).byteValue();
				int i1 = this.f144n;
				this.f144n = i1;
				int i2 = shortValue4 - this.f139i;
				int i3 = shortValue5 - this.f140j;
				int i4 = shortValue61 - this.f141k;
				if(i2 >= 128 || i2 < -128 || i3 >= 128 || i3 < -128 || i4 >= 128 || i4 < -128 || this.f144n % 20 <= 1) {
					this.f139i = shortValue4;
					this.f140j = shortValue5;
					this.f141k = shortValue61;
					this.f143m = byteValue4;
					this.f142l = byteValue51;
					this.mcServer.mo80a(this, Packets.i, new Object[]{Integer.valueOf(this.playerID), Short.valueOf(shortValue4), Short.valueOf(shortValue5), Short.valueOf(shortValue61), Byte.valueOf(byteValue4), Byte.valueOf(byteValue51)});
				}
			}
		}

	}
	
	public boolean hasTimedOut(long timeoutMillis) {
	    return System.currentTimeMillis() - lastMoveTime > timeoutMillis;
	}


	public final void mo96a(Exception exc) {
		if(exc instanceof IOException) {
			svLogger.info(this + " lost connection suddenly. (" + exc + ")");
		} else {
			svLogger.warning(this + ":" + exc);
			svLogger.log(Level.WARNING, "Exception handling " + this + "!", exc);
		}

		MinecraftServer.m64b(this);
	}

	public final void mo97a(String str) {
		this.networkManager.mo3a(Packets.DISCONNECTION, new Object[]{str});
		svLogger.info("Kicking " + this + ": " + str);
		this.mcServer.mo79a(this);
	}

	public final void mo98a(byte[] bArr) {
		this.f145o = bArr;
	}

	public final void mo99b(Packets aVar, Object... objArr) {
		if(!this.f137g) {
			this.list1.add(aVar);
			this.list1.add(objArr);
		} else {
			this.networkManager.mo3a(aVar, objArr);
		}
	}

	public final String toString() {
		return !this.f136f ? this.networkManager.username : this.playerUsername + " (" + this.networkManager.username + ")";
	}
}
