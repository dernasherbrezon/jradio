package ru.r2cloud.jradio.sprite;

public enum SequenceStopCode {

	NOMINAL(0), CMD(1), INIT(2), REJECT(3), STALE(4), BAD_INT(5), INT_FAIL(6), UNKNOWN(255);

	private final int code;

	private SequenceStopCode(int code) {
		this.code = code;
	}

	public static SequenceStopCode valueOfCode(int code) {
		for (SequenceStopCode cur : values()) {
			if (cur.code == code) {
				return cur;
			}
		}
		return UNKNOWN;
	}
}
