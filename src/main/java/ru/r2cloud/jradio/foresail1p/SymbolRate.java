package ru.r2cloud.jradio.foresail1p;

public enum SymbolRate {

	GFSK_4800(0), GFSK_9600(1), GFSK_19200(2), GFSK_38400(3), UNKNOWN(255);

	private final int code;

	private SymbolRate(int code) {
		this.code = code;
	}

	public int getCode() {
		return code;
	}

	public static SymbolRate valueOfCode(int code) {
		for (SymbolRate cur : values()) {
			if (cur.code == code) {
				return cur;
			}
		}
		return UNKNOWN;
	}
}
