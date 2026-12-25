package ru.r2cloud.jradio.sprite;

public enum SequenceState {

	IDLE(0), ACTIVE(1), SUSPEND(2), PAUSE(3), STALE(4), UNKNOWN(255);

	private final int code;

	private SequenceState(int code) {
		this.code = code;
	}

	public static SequenceState valueOfCode(int code) {
		for (SequenceState cur : values()) {
			if (cur.code == code) {
				return cur;
			}
		}
		return UNKNOWN;
	}
}
