package com.mojang.comm;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.nio.channels.ServerSocketChannel;
import java.util.LinkedList;
import java.util.List;

import com.mojang.minecraft.server.MinecraftServer;

public final class ConnectionList {
	public ServerSocketChannel f0a;
	public MinecraftServer f1b;
	public List f2c = new LinkedList();

	public ConnectionList(int i, MinecraftServer minecraftServer) throws IOException {
		this.f1b = minecraftServer;
		this.f0a = ServerSocketChannel.open();
		this.f0a.socket().bind(new InetSocketAddress(i));
		this.f0a.configureBlocking(false);
	}
}
