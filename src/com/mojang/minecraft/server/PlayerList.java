package com.mojang.minecraft.server;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.logging.Logger;

public final class PlayerList {
	private static Logger f124a = MinecraftServer.logger;
	private String f125b;
	private File f126c;
	private boolean f127d;
	private Set<String> f128e = new HashSet();

	public PlayerList(String str, File file, boolean z) {
		this.f125b = str;
		this.f126c = file;
		this.f127d = false;
		this.m84a();
	}

	private void m84a() {
		try {
			BufferedReader e = new BufferedReader(new FileReader(this.f126c));

			while(true) {
				String e2 = e.readLine();
				if(e2 == null) {
					e.close();
					return;
				}

				if(!this.f127d) {
					e2 = e2.toLowerCase();
				}

				this.f128e.add(e2);
			}
		} catch (IOException var4) {
			try {
				this.f126c.createNewFile();
			} catch (IOException var3) {
				var3.printStackTrace();
			}

			f124a.warning("Failed to load player list \"" + this.f125b + "\". (" + var4 + ")");
		}
	}

	private void m85b() {
		try {
			PrintWriter e = new PrintWriter(new FileWriter(this.f126c));
			Iterator var3 = this.f128e.iterator();

			while(var3.hasNext()) {
				String println = (String)var3.next();
				e.println(println);
			}

			e.close();
		} catch (IOException var4) {
			f124a.warning("Failed to save player list \"" + this.f125b + "\". (" + var4 + ")");
		}

	}

	public final void mo91a(String str) {
		if(!this.f127d) {
			str = str.toLowerCase();
		}

		this.f128e.add(str);
		this.m85b();
	}

	public final void mo92b(String str) {
		if(!this.f127d) {
			str = str.toLowerCase();
		}

		this.f128e.remove(str);
		this.m85b();
	}

	public final boolean mo93c(String str) {
		if(!this.f127d) {
			str = str.toLowerCase();
		}

		return this.f128e.contains(str);
	}
}
