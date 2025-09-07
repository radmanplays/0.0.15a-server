package com.mojang.minecraft.net;

public final class Packets {
	public static final Packets[] packetList = new Packets[256];
	public static final Packets IDENTIFICATION = new Packets(new Class[]{String.class});
	public static final Packets f29c = new Packets(new Class[0]);
	public static final Packets c = new Packets(new Class[0]);
	public static final Packets d = new Packets(new Class[]{Short.TYPE, byte[].class, Byte.TYPE});
	public static final Packets e = new Packets(new Class[]{Short.TYPE, Short.TYPE, Short.TYPE});
	public static final Packets f = new Packets(new Class[]{Short.TYPE, Short.TYPE, Short.TYPE, Byte.TYPE, Byte.TYPE});
	public static final Packets g = new Packets(new Class[]{Short.TYPE, Short.TYPE, Short.TYPE, Byte.TYPE});
	public static final Packets h = new Packets(new Class[]{Byte.TYPE, String.class, Short.TYPE, Short.TYPE, Short.TYPE, Byte.TYPE, Byte.TYPE});
	public static final Packets i = new Packets(new Class[]{Byte.TYPE, Short.TYPE, Short.TYPE, Short.TYPE, Byte.TYPE, Byte.TYPE});
	public static final Packets DISCONNECTION = new Packets(new Class[]{Byte.TYPE});
	public final int packetSize;
	private static int packets = 0;
	public final byte packetsToProcess = (byte)(packets++);
	public Class[] packetLength;

	private Packets(Class... array) {
		packetList[this.packetsToProcess] = this;
		this.packetLength = new Class[array.length];
		int k = 0;

		for(int i = 0; i < array.length; ++i) {
			Class clazz = array[i];
			if((this.packetLength[i] = clazz) == Long.TYPE) {
				k += 8;
			} else if(clazz == Integer.TYPE) {
				k += 4;
			} else if(clazz == Short.TYPE) {
				k += 2;
			} else if(clazz == Byte.TYPE) {
				++k;
			} else if(clazz == Float.TYPE) {
				k += 4;
			} else if(clazz == Double.TYPE) {
				k += 8;
			} else if(clazz == byte[].class) {
				k += 1024;
			}
		}

		this.packetSize = k;
	}
}
