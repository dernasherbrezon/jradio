package ru.r2cloud.jradio.innosat16;

public enum Innosat16EpsMode {

	INIT(0), RESERVED(1), SAFE(2), NORMAL(3), UNKNOWN(255);

	private final int code;

	private Innosat16EpsMode(int code) {
		this.code = code;
	}

	public int getCode() {
		return code;
	}

	public static Innosat16EpsMode valueOfCode(int code) {
		for (Innosat16EpsMode cur : values()) {
			if (cur.code == code) {
				return cur;
			}
		}
		return UNKNOWN;
	}
}
