package ru.r2cloud.jradio.sprite;

public enum FpState {

	DIS(0), PASSIVE(1), ENA(2), UNKNOWN(255);

	private final int code;

	private FpState(int code) {
		this.code = code;
	}

	public static FpState valueOfCode(int code) {
		for (FpState cur : values()) {
			if (cur.code == code) {
				return cur;
			}
		}
		return UNKNOWN;
	}
}
