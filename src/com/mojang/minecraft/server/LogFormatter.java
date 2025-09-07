package com.mojang.minecraft.server;

import java.util.logging.Formatter;
import java.util.logging.Level;
import java.util.logging.LogRecord;

final class LogFormatter extends Formatter {
	public final String format(LogRecord logRecord) {
		Level level = logRecord.getLevel();
		String str = "   ";
		if(level == Level.WARNING) {
			str = "  !";
		}

		if(level == Level.SEVERE) {
			str = "***";
		}

		return str + "  " + MinecraftServer.f106b.format(Long.valueOf(logRecord.getMillis())) + "  " + logRecord.getMessage() + "\n";
	}
}
