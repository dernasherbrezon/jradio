package ru.r2cloud.jradio.sprite;

public enum AdcsMode {

	SUN_POINT(0), FINE_REF_POINT(1), UNKNOWN(255);

	private final int code;

	private AdcsMode(int code) {
		this.code = code;
	}

	public static AdcsMode valueOfCode(int code) {
		for (AdcsMode cur : values()) {
			if (cur.code == code) {
				return cur;
			}
		}
		return UNKNOWN;
	}
}
