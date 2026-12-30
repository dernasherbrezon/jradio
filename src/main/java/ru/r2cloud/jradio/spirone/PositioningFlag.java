package ru.r2cloud.jradio.spirone;

public enum PositioningFlag {

	TLE(0), GPS(1), NOT_USED(255), UNKNOWN(-1);

	private final int code;

	private PositioningFlag(int code) {
		this.code = code;
	}

	public int getCode() {
		return code;
	}

	public static PositioningFlag valueOfCode(int code) {
		for (PositioningFlag cur : values()) {
			if (cur.code == code) {
				return cur;
			}
		}
		return UNKNOWN;
	}
}
