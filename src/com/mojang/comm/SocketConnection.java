package com.mojang.comm;

import java.io.IOException;
import java.net.Socket;
import java.nio.ByteBuffer;
import java.nio.channels.SocketChannel;
import java.nio.charset.Charset;
import java.util.Arrays;

import com.mojang.minecraft.net.Packets;
import com.mojang.minecraft.server.PlayerInstance;

public final class SocketConnection {
	public volatile boolean boolean1;
	public SocketChannel socket1;
	public ByteBuffer buffer1 = ByteBuffer.allocate(1048576);
	public ByteBuffer buffer2 = ByteBuffer.allocate(1048576);
	public PlayerInstance f7e;
	public String username;
	private Socket socket2;
	private boolean bool2 = false;
	public byte[] byte1 = new byte[64];

	public SocketConnection(SocketChannel socketChannel) throws IOException {
		this.socket1 = socketChannel;
		this.socket1.configureBlocking(false);
		System.currentTimeMillis();
		this.socket2 = this.socket1.socket();
		this.boolean1 = true;
		this.buffer1.clear();
		this.buffer2.clear();
		this.socket2.setTcpNoDelay(true);
		this.socket2.setTrafficClass(24);
		this.socket2.setKeepAlive(false);
		this.socket2.setReuseAddress(false);
		this.socket2.setSoTimeout(100);
		this.username = this.socket2.getInetAddress().toString();
	}

	public Object mo1a(Class var1) {
		if(!this.boolean1) {
			return null;
		} else {
			try {
				if(var1 == Long.TYPE) {
					return Long.valueOf(this.buffer1.getLong());
				} else if(var1 == Integer.TYPE) {
					return Integer.valueOf(this.buffer1.getInt());
				} else if(var1 == Short.TYPE) {
					return Short.valueOf(this.buffer1.getShort());
				} else if(var1 == Byte.TYPE) {
					return Byte.valueOf(this.buffer1.get());
				} else if(var1 == Double.TYPE) {
					return Double.valueOf(this.buffer1.getDouble());
				} else if(var1 == Float.TYPE) {
					return Float.valueOf(this.buffer1.getFloat());
				} else if(var1 == String.class) {
					this.buffer1.get(this.byte1);
					return (new String(this.byte1, Charset.forName("UTF-8"))).trim();
				} else if(var1 == byte[].class) {
					byte[] var2 = new byte[1024];
					this.buffer1.get(var2);
					return var2;
				} else {
					return null;
				}
			} catch (Exception var3) {
				this.f7e.mo96a(var3);
				return null;
			}
		}
	}

	public final void mo2a() {
		try {
			if(this.buffer2.position() > 0) {
				this.buffer2.flip();
				this.socket1.write(this.buffer2);
				this.buffer2.compact();
			}
		} catch (Exception var3) {
		}

		this.boolean1 = false;

		try {
			this.socket1.close();
		} catch (Exception var2) {
		}

		this.socket2 = null;
		this.socket1 = null;
	}

	public final void mo3a(Packets var1, Object... var2) {
		if(this.boolean1) {
			this.buffer2.put(var1.packetsToProcess);

			for(int var3 = 0; var3 < var2.length; ++var3) {
				Class var10001 = var1.packetLength[var3];
				Object var6 = var2[var3];
				Class var5 = var10001;
				SocketConnection var4 = this;
				if(this.boolean1) {
					try {
						if(var5 == Long.TYPE) {
							var4.buffer2.putLong(((Long)var6).longValue());
						} else if(var5 == Integer.TYPE) {
							var4.buffer2.putInt(((Long)var6).intValue());
						} else if(var5 == Short.TYPE) {
							var4.buffer2.putShort(((Number)var6).shortValue());
						} else if(var5 == Byte.TYPE) {
							var4.buffer2.put(((Number)var6).byteValue());
						} else if(var5 == Double.TYPE) {
							var4.buffer2.putDouble(((Double)var6).doubleValue());
						} else if(var5 == Float.TYPE) {
							var4.buffer2.putFloat(((Float)var6).floatValue());
						} else {
							byte[] var7;
							if(var5 != String.class) {
								if(var5 == byte[].class) {
									var7 = (byte[])var6;
									if(var7.length < 1024) {
										var7 = Arrays.copyOf(var7, 1024);
									}

									var4.buffer2.put(var7);
								}
							} else {
								var7 = ((String)var6).getBytes(Charset.forName("UTF-8"));
								Arrays.fill(var4.byte1, (byte)32);

								int var9;
								for(var9 = 0; var9 < 64 && var9 < var7.length; ++var9) {
									var4.byte1[var9] = var7[var9];
								}

								for(var9 = var7.length; var9 < 64; ++var9) {
									var4.byte1[var9] = 32;
								}

								var4.buffer2.put(var4.byte1);
							}
						}
					} catch (Exception var10) {
						this.f7e.mo96a(var10);
					}
				}
			}
		}

	}
}
