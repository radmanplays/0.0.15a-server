package com.mojang.minecraft.server;

import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.util.zip.GZIPOutputStream;

final class MonitorBlocksThread extends Thread {
	private byte[] f122a;
	private PlayerInstance f123b;

	MonitorBlocksThread(PlayerInstance dVar, byte[] bArr) {
		this.f123b = dVar;
		this.f122a = bArr;
	}

	public final void run() {
		try {
			ByteArrayOutputStream e = new ByteArrayOutputStream();
			Thread.sleep(500L);
			byte[] bArr = this.f122a;
			DataOutputStream dataOutputStream = new DataOutputStream(new GZIPOutputStream(e));
			dataOutputStream.writeInt(bArr.length);
			dataOutputStream.write(bArr);
			dataOutputStream.close();
			Thread.sleep(500L);
			this.f123b.mo98a(e.toByteArray());
		} catch (Exception var4) {
			throw new RuntimeException(var4);
		}
	}
}
