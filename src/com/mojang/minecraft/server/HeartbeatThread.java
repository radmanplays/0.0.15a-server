package com.mojang.minecraft.server;

import java.io.DataOutputStream;
import java.net.HttpURLConnection;

final class HeartbeatThread extends Thread {
	private HttpURLConnection f146a;
	private String f147b;

	HeartbeatThread(MinecraftServer minecraftServer, HttpURLConnection httpURLConnection, String str) {
		this.f146a = httpURLConnection;
		this.f147b = str;
	}

	public final void run() {
		try {
			this.f146a.connect();
			DataOutputStream e = new DataOutputStream(this.f146a.getOutputStream());
			e.writeBytes(this.f147b);
			e.flush();
			e.close();
			this.f146a.getInputStream();
		} catch (Exception var5) {
			MinecraftServer.logger.warning("Failed to send heartbeat: " + var5);
			var5.printStackTrace();
		} finally {
			this.f146a.disconnect();
		}

	}
}
