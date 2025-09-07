package com.mojang.minecraft.level;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.OutputStream;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

import com.mojang.minecraft.server.MinecraftServer;

public final class LevelIO {
	private MinecraftServer f55a;

	public LevelIO(MinecraftServer minecraftServer) {
		this.f55a = minecraftServer;
	}

	public static void m14a(LevelServer level, OutputStream outputStream) {
		try {
			DataOutputStream e = new DataOutputStream(new GZIPOutputStream(outputStream));
			e.writeInt(656127880);
			e.writeByte(2);
			ObjectOutputStream objectOutputStream = new ObjectOutputStream(e);
			objectOutputStream.writeObject(level);
			objectOutputStream.close();
		} catch (Exception var4) {
			var4.printStackTrace();
		}

	}

	public final LevelServer mo54a(InputStream inputStream) {
		if(this.f55a != null) {
			this.f55a.setMainText("Loading level");
		}

		if(this.f55a != null) {
			this.f55a.setProgressText("Reading..");
		}

		try {
			DataInputStream e = new DataInputStream(new GZIPInputStream(inputStream));
			if(e.readInt() != 656127880) {
				return null;
			} else {
				byte readByte = e.readByte();
				if(readByte > 2) {
					return null;
				} else if(readByte <= 1) {
					System.out.println("Version is 1!");
					String objectInputStream1 = e.readUTF();
					String level21 = e.readUTF();
					long readLong = e.readLong();
					short readShort = e.readShort();
					short readShort2 = e.readShort();
					short readShort3 = e.readShort();
					byte[] bArr = new byte[readShort * readShort2 * readShort3];
					e.readFully(bArr);
					e.close();
					LevelServer level = new LevelServer();
					level.setData(readShort, readShort3, readShort2, bArr);
					level.f53name = objectInputStream1;
					level.creator = level21;
					level.createTime = readLong;
					return level;
				} else {
					ObjectInputStream objectInputStream = new ObjectInputStream(e);
					LevelServer level2 = (LevelServer)objectInputStream.readObject();
					level2.initTransient();
					objectInputStream.close();
					return level2;
				}
			}
		} catch (Exception var13) {
			var13.printStackTrace();
			this.f55a.setProgressText("Failed to load level: " + var13.toString());
			return null;
		}
	}
}
