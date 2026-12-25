package ru.r2cloud.jradio.sprite;

public enum AdcsAliveState {

	OFF(0), DEAD(1), ALIVE(2), UNKNOWN(255);

	private final int code;

	private AdcsAliveState(int code) {
		this.code = code;
	}

	public static AdcsAliveState valueOfCode(int code) {
		for (AdcsAliveState cur : values()) {
			if (cur.code == code) {
				return cur;
			}
		}
		return UNKNOWN;
	}
}
