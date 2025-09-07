package com.mojang.minecraft.server;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.nio.channels.SocketChannel;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.logging.ConsoleHandler;
import java.util.logging.Handler;
import java.util.logging.Level;
import java.util.logging.Logger;

import com.mojang.comm.ConnectionList;
import com.mojang.comm.SocketConnection;
import com.mojang.minecraft.level.LevelIO;
import com.mojang.minecraft.level.LevelServer;
import com.mojang.minecraft.level.levelgen.LevelGen;
import com.mojang.minecraft.net.Packets;

public class MinecraftServer implements Runnable {
	static Logger logger = Logger.getLogger("MinecraftServer");
	static DateFormat f106b = new SimpleDateFormat("HH:mm:ss");
	public LevelServer level;
	public String f108d;
	public String f109e;
	public PlayerList f110f = new PlayerList("Admins", new File("admins.txt"), false);
	public PlayerList f111g = new PlayerList("Banned", new File("banned.txt"), false);
	private ConnectionList f112h;
	private Map f113i = new HashMap();
	public List<PlayerInstance> f114j = new ArrayList();
	private List f115k = new ArrayList();
	private int f116l;
	private Properties f117m = new Properties();
	private boolean f118n = false;
	private int f119o;
	private PlayerInstance[] playerNetwork;
	private PlayerList f121q = new PlayerList("Banned (IP)", new File("banned-ip.txt"), false);

	static {
		ConsoleHandler consoleHandler = new ConsoleHandler();
		consoleHandler.setFormatter(new LogFormatter());
		Handler[] var4 = logger.getParent().getHandlers();
		int var3 = var4.length;

		for(int var2 = 0; var2 < var3; ++var2) {
			Handler removeHandler = var4[var2];
			logger.getParent().removeHandler(removeHandler);
		}

		logger.addHandler(consoleHandler);
	}

	public MinecraftServer() throws IOException {
		try {
			this.f117m.load(new FileReader("server.properties"));
		} catch (Exception var4) {
			logger.warning("Failed to load server.properties!");
		}

		try {
			this.f108d = this.f117m.getProperty("server-name", "Minecraft Server");
			this.f109e = this.f117m.getProperty("motd", "Welcome to my Minecraft Server!");
			this.f119o = Integer.parseInt(this.f117m.getProperty("port", "25565"));
			this.f116l = Integer.parseInt(this.f117m.getProperty("max-players", "16"));
			this.f118n = Boolean.parseBoolean(this.f117m.getProperty("public", "true"));
			if(this.f116l < 1) {
				this.f116l = 1;
			}

			if(this.f116l > 64) {
				this.f116l = 64;
			}

			this.f117m.setProperty("server-name", this.f108d);
			this.f117m.setProperty("motd", this.f109e);
			this.f117m.setProperty("max-players", "" + this.f116l);
			this.f117m.setProperty("port", "" + this.f119o);
			this.f117m.setProperty("public", "" + this.f118n);
		} catch (Exception var3) {
			logger.warning("server.properties is broken! Delete it or fix it!");
			System.exit(0);
		}

		try {
			this.f117m.store(new FileWriter("server.properties"), "Minecraft server properties");
		} catch (Exception var2) {
			logger.warning("Failed to save server.properties!");
		}

		this.playerNetwork = new PlayerInstance[this.f116l];
		this.f112h = new ConnectionList(this.f119o, this);
	}

	private void m62b() {
		int i = 0;
		this.level.tick();
		int i2 = 0;

		while(true) {
			int i3 = i2;
			if(i2 >= this.f115k.size()) {
				return;
			}

			SendTimer cVar = (SendTimer)this.f115k.get(i2);
			this.disconnectUser(cVar.f129a);
			SocketConnection bVar = cVar.f129a;

			try {
				if(bVar.buffer2.position() > 0) {
					bVar.buffer2.flip();
					bVar.socket1.write(bVar.buffer2);
					bVar.buffer2.compact();
				}
			} catch (IOException var13) {
			}

			int i4 = cVar.f130b;
			cVar.f130b = i4 - 1;
			if(i4 <= 0) {
				try {
					cVar.f129a.mo2a();
				} catch (Exception var12) {
				}

				try {
					i = i3 - 1;
				} catch (Exception var11) {
					try {
						cVar.f129a.mo2a();
					} catch (Exception var10) {
					}

					++i2;
				}

				try {
					this.f115k.remove(i3);
					i3 = i;
				} catch (Exception var9) {
					i3 = i;
					cVar.f129a.mo2a();
					i2 = i + 1;
				}
			}

			i2 = i3 + 1;
		}
	}

	private void m63b(SocketConnection bVar) {
		this.f115k.add(new SendTimer(bVar, 40));
	}

	public static void m64b(PlayerInstance dVar) {
		dVar.networkManager.mo2a();
	}

	private void m65c() throws IOException {
		Iterator i2 = this.f114j.iterator();

		while(i2.hasNext()) {
			PlayerInstance aVar = (PlayerInstance)i2.next();

			try {
				aVar.mo94a();
			} catch (Exception var14) {
				aVar.mo96a(var14);
			}
		}

		ConnectionList var16 = this.f112h;

		while(true) {
			SocketChannel var17 = var16.f0a.accept();
			SocketConnection bVar2;
			int e6;
			PlayerInstance dVar3;
			if(var17 == null) {
				int i;
				for(int var18 = 0; var18 < var16.f2c.size(); var18 = i + 1) {
					bVar2 = (SocketConnection)var16.f2c.get(var18);

					try {
						if(bVar2.buffer2.position() > 0) {
							bVar2.buffer2.flip();
							bVar2.socket1.write(bVar2.buffer2);
							bVar2.buffer2.compact();
						}

						bVar2.socket1.read(bVar2.buffer1);

						for(int var19 = 0; bVar2.buffer1.position() > 0; var19 = e6) {
							e6 = var19 + 1;
							if(var19 == 100) {
								break;
							}

							bVar2.buffer1.flip();
							byte var20 = bVar2.buffer1.get(0);
							Packets aVar2 = Packets.packetList[var20];
							if(aVar2 == null) {
								throw new IOException("Bad command: " + var20);
							}

							if(bVar2.buffer1.remaining() < aVar2.packetSize + 1) {
								bVar2.buffer1.compact();
								break;
							}

							bVar2.buffer1.get();
							Object[] objArr = new Object[aVar2.packetLength.length];

							for(int i5 = 0; i5 < objArr.length; ++i5) {
								objArr[i5] = bVar2.mo1a(aVar2.packetLength[i5]);
							}

							bVar2.f7e.mo95a(aVar2, objArr);
							if(!bVar2.boolean1) {
								break;
							}

							bVar2.buffer1.compact();
						}
					} catch (Exception var15) {
						dVar3 = (PlayerInstance)var16.f1b.f113i.get(bVar2);
						if(dVar3 != null) {
							dVar3.mo96a(var15);
						}
					}

					try {
						if(!bVar2.boolean1) {
							bVar2.mo2a();
							var16.f1b.disconnectUser(bVar2);
							i = var18 - 1;

							try {
								var16.f2c.remove(var18);
							} catch (Exception var11) {
							}
						} else {
							i = var18;
						}
					} catch (Exception var12) {
						i = var18;
						var12.printStackTrace();
					}
				}

				return;
			}

			try {
				var17.configureBlocking(false);
				bVar2 = new SocketConnection(var17);
				var16.f2c.add(bVar2);
				MinecraftServer e = var16.f1b;
				if(e.f121q.mo93c(bVar2.username)) {
					bVar2.mo3a(Packets.DISCONNECTION, new Object[]{"You\'re banned!"});
					logger.info(bVar2.username + " tried to connect, but is banned.");
					e.m63b(bVar2);
				} else {
					e6 = e.m66d();
					if(e6 < 0) {
						bVar2.mo3a(Packets.DISCONNECTION, new Object[]{"The server is full!"});
						logger.info(bVar2.username + " tried to connect, but failed because the server was full.");
						e.m63b(bVar2);
					} else {
						dVar3 = new PlayerInstance(e, bVar2, e6);
						logger.info(dVar3 + " connected");
						e.f113i.put(bVar2, dVar3);
						e.f114j.add(dVar3);
						if(dVar3.playerID >= 0) {
							e.playerNetwork[dVar3.playerID] = dVar3;
						}
					}
				}
			} catch (IOException var13) {
				var17.close();
				throw var13;
			}
		}
	}

	private int m66d() {
		for(int i = 0; i < this.f116l; ++i) {
			if(this.playerNetwork[i] == null) {
				return i;
			}
		}

		return -1;
	}

	public static void main(String[] strArr) {
		try {
			MinecraftServer e3 = new MinecraftServer();
			logger.info("Setting up");

			try {
				e3.level = (new LevelIO(e3)).mo54a(new FileInputStream("server_level.dat"));
			} catch (Exception var4) {
				logger.warning("Failed to load level. Generating a new level");
				var4.printStackTrace();
			}

			if(e3.level == null) {
				e3.level = (new LevelGen(e3)).generateLevel("--", 256, 256, 64);
			}

			try {
				new LevelIO(e3);
				LevelIO.m14a(e3.level, new FileOutputStream("server_level.dat"));
			} catch (Exception var3) {
			}

			e3.level.addListener$74652038(e3);
			(new Thread(e3)).start();
		} catch (Exception var5) {
			logger.severe("Failed to start the server!");
			var5.printStackTrace();
		}

	}

	public final List mo75a() {
		return this.f114j;
	}

	public final void mo76a(int i, int i2, int i3) {
		this.mo78a(Packets.g, new Object[]{Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(this.level.getTile(i, i2, i3))});
	}

	public final void disconnectUser(SocketConnection bVar) {
		PlayerInstance dVar = (PlayerInstance)this.f113i.get(bVar);
		if(dVar != null) {
			logger.info(dVar + " disconnected");
			this.f113i.remove(dVar.networkManager);
			this.f114j.remove(dVar);
			if(dVar.playerID >= 0) {
				this.playerNetwork[dVar.playerID] = null;
			}

			this.mo78a(Packets.DISCONNECTION, new Object[]{Integer.valueOf(dVar.playerID)});
		}

	}

	public final void mo78a(Packets aVar, Object... objArr) {
		int i = 0;

		while(true) {
			int i2 = i;
			if(i >= this.f114j.size()) {
				return;
			}

			try {
				((PlayerInstance)this.f114j.get(i2)).mo99b(aVar, objArr);
			} catch (Exception var6) {
				((PlayerInstance)this.f114j.get(i)).mo96a(var6);
			}

			++i;
		}
	}

	public final void mo79a(PlayerInstance dVar) {
		this.f115k.add(new SendTimer(dVar.networkManager, 40));
	}

	public final void mo80a(PlayerInstance dVar, Packets aVar, Object... objArr) {
		int i = 0;

		while(true) {
			int i2 = i;
			if(i >= this.f114j.size()) {
				return;
			}

			if(this.f114j.get(i) != dVar) {
				try {
					((PlayerInstance)this.f114j.get(i2)).mo99b(aVar, objArr);
				} catch (Exception var7) {
					((PlayerInstance)this.f114j.get(i)).mo96a(var7);
				}
			}

			++i;
		}
	}

	public final void setMainText(String str) {
		logger.info(str);
	}

	public final void setProgressText(String str) {
		logger.fine(str);
	}

	public final void mo83c(String str) {
		boolean z2 = false;

		boolean z;
		for(Iterator var5 = this.f114j.iterator(); var5.hasNext(); z2 = z) {
			PlayerInstance dVar = (PlayerInstance)var5.next();
			if(dVar.playerUsername.equalsIgnoreCase(str)) {
				dVar.mo97a("You were kicked");
				z = true;
			} else {
				z = z2;
			}
		}

		if(z2) {
			this.mo78a(Packets.DISCONNECTION, new Object[]{Integer.valueOf(-1), str + " got kicked from the server!"});
		}

	}

	public final void mo84d(String str) {
		this.f111g.mo91a(str);
		boolean z2 = false;

		boolean z;
		for(Iterator var5 = this.f114j.iterator(); var5.hasNext(); z2 = z) {
			PlayerInstance dVar = (PlayerInstance)var5.next();
			if(dVar.playerUsername.equalsIgnoreCase(str)) {
				dVar.mo97a("You were banned");
				z = true;
			} else {
				z = z2;
			}
		}

	}

	public final void mo85e(String str) {
		PlayerInstance var2;
		for(Iterator var3 = this.f114j.iterator(); var3.hasNext(); var2 = (PlayerInstance)var3.next()) {
		}

	}

	public final void mo86f(String str) {
		PlayerInstance var2;
		for(Iterator var3 = this.f114j.iterator(); var3.hasNext(); var2 = (PlayerInstance)var3.next()) {
		}

	}

	public final void mo87g(String str) {
		this.f111g.mo92b(str);
	}

	public final void mo88h(String str) {
		boolean z2 = false;

		boolean z;
		for(Iterator var5 = this.f114j.iterator(); var5.hasNext(); z2 = z) {
			PlayerInstance dVar = (PlayerInstance)var5.next();
			if(dVar.playerUsername.equalsIgnoreCase(str)) {
				this.f121q.mo91a(dVar.networkManager.username);
				dVar.mo97a("You were banned");
				z = true;
			} else {
				z = z2;
			}
		}

		if(z2) {
			this.mo78a(Packets.DISCONNECTION, new Object[]{Integer.valueOf(-1), str + " got banned!"});
		}

	}

	public void run() {
		int i = 0;
		logger.info("Now accepting input on " + this.f119o);

		try {
			long e3 = System.nanoTime();
			long nanoTime2 = System.nanoTime();

			while(true) {
				this.m65c();

				for(; System.nanoTime() - nanoTime2 > 50000000L; ++i) {
					nanoTime2 += 50000000L;
					this.m62b();
					if(i % 1200 == 0) {
						logger.info("Saving level");
						logger.info("Load: " + this.f114j.size() + "/" + this.f116l);

						try {
							new LevelIO(this);
							LevelIO.m14a(this.level, new FileOutputStream("server_level.dat"));
						} catch (Exception var9) {
							logger.severe("Failed to save the level! " + var9);
						}
					}

					if(i % 600 == 0) {
						logger.info("Sending heartbeat");

						try {
							HttpURLConnection j = (HttpURLConnection)(new URL("http://www.minecraft.net/heartbeat.jsp")).openConnection();
							j.setRequestMethod("POST");
							j.setDoOutput(true);
							String str = "name=" + URLEncoder.encode(this.f108d, "UTF-8") + "&users=" + URLEncoder.encode("" + this.f114j.size(), "UTF-8") + "&max=" + URLEncoder.encode("" + this.f116l, "UTF-8") + "&public=" + URLEncoder.encode("" + this.f118n, "UTF-8") + "&port=" + URLEncoder.encode("" + this.f119o, "UTF-8");
							j.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
							j.setRequestProperty("Content-Length", Integer.toString(str.getBytes().length));
							j.setRequestProperty("Content-Language", "en-US");
							j.setUseCaches(false);
							j.setDoInput(true);
							j.setDoOutput(true);
							(new HeartbeatThread(this, j, str)).start();
						} catch (Exception var8) {
							logger.severe("Failed to assemble heartbeat: " + var8);
							var8.printStackTrace();
						}
					}
				}
				
				long timeout = 15000;
				for (Iterator<PlayerInstance> it = f114j.iterator(); it.hasNext();) {
				    PlayerInstance player = it.next();
				    if (player.hasTimedOut(timeout)) {
				        player.mo97a("Timed out");
				        it.remove();
				    }
				}


				long var11 = e3;

				while(System.nanoTime() - var11 > 500000000L) {
					var11 += 500000000L;
					this.mo78a(Packets.f29c, new Object[0]);
				}

				Thread.sleep(5L);
				e3 = var11;
			}
		} catch (Exception var10) {
			logger.log(Level.SEVERE, "Error in main loop, server shutting down!", var10);
			var10.printStackTrace();
		}
	}
}
