package net.smileycorp.atlas.api.util;

import com.google.common.collect.Lists;
import net.minecraft.client.gui.FontRenderer;

import java.util.List;

public class TextUtils {

	public static String toProperCase(String string) {
		char[] chars = string.replace('_', ' ').toCharArray();
		chars[0] = String.valueOf(chars[0]).toUpperCase().charAt(0);
		for (int n = 0; n<chars.length; n++) {
			if (chars[n]==' ') {
				chars[n+1] = String.valueOf(chars[n+1]).toUpperCase().charAt(0);
			}
		}
		return String.valueOf(chars);
	}

	public static String getOrdinalSuffix(int value) {
		int units = value%10;
		int tens = (int) Math.floor(value/10)%10;
		String suffix = "th";
		if (tens!=1) {
			if (units == 1) {
				suffix = "st";
			} else if (units == 2) {
				suffix = "nd";
			} else if (units == 3) {
				suffix = "rd";
			}
		}
		return String.valueOf(value) + suffix;
	}

	public static List<String> splitText(String text, FontRenderer font, int guiWidth) {
		List<String> lines = Lists.newArrayList();
		int position = 0;
		while (position < text.length()) {
			int size = Math.min(guiWidth / 5, text.length() - position);
			while (font.getStringWidth(text.substring(position, position + size)) > guiWidth) size--;
			int newPos = position + size;
			if (newPos >= text.length()) {
				lines.add(text.substring(position));
				break;
			}
			for (int i = 0; i <= size; i++) {
				if (i == size) {
					lines.add(text.substring(position, newPos + 1));
					position = newPos;
					break;
				} else if (text.charAt(newPos - i) == ' ') {
					lines.add(text.substring(position, newPos - i + 1));
					position = newPos - i + 1;
					break;
				}
			}
		}
		return lines;
	}
	
}
