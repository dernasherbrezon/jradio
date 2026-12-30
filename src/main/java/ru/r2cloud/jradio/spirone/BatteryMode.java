package ru.r2cloud.jradio.spirone;

public enum BatteryMode {

	INITIAL(0), UNDERVOLTAGE(1), SAFEMODE(2), NOMINAL(3), FULL(4), UNKNOWN(-1);

	private final int code;

	private BatteryMode(int code) {
		this.code = code;
	}

	public int getCode() {
		return code;
	}

	public static BatteryMode valueOfCode(int code) {
		for (BatteryMode cur : values()) {
			if (cur.code == code) {
				return cur;
			}
		}
		return UNKNOWN;
	}
}
