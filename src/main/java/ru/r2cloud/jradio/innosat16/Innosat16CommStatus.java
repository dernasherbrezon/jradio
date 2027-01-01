package ru.r2cloud.jradio.innosat16;

public enum Innosat16CommStatus {

	ANTENNA_DETECTOR(0), MODE_CORRECT(1), FEC_ON(2), UNKNOWN(255);

	private final int bit;

	private Innosat16CommStatus(int bit) {
		this.bit = bit;
	}

	public static Innosat16CommStatus valuesOfBit(int bitfield) {
		for (Innosat16CommStatus cur : values()) {
			if (cur.bit == bitfield) {
				return cur;
			}
		}
		return UNKNOWN;
	}
}
