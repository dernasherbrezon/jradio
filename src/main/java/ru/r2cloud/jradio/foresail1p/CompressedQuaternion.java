package ru.r2cloud.jradio.foresail1p;

import java.io.IOException;

import ru.r2cloud.jradio.util.LittleEndianDataInputStream;

public class CompressedQuaternion {

	private long low;
	private int high;
	private int q1;
	private int q2;
	private int q3;
	private int q4Index;
	private int q4Sign;

	public CompressedQuaternion() {
		// do nothing
	}

	public CompressedQuaternion(LittleEndianDataInputStream ldis) throws IOException {
		low = ldis.readUnsignedInt();
		high = ldis.readUnsignedByte();
		long combined = (low << 8) | high;
		q1 = (int) ((combined >> 28) & 0xFFF);
		q2 = (int) ((combined >> 16) & 0xFFF);
		q3 = (int) ((combined >> 4) & 0xFFF);
		// 2 bits: index of the largest component, 1 bit: its sign, 1 bit: unused
		q4Index = (int) ((combined >> 2) & 0x3);
		q4Sign = (int) ((combined >> 1) & 0x1);
	}

	public long getLow() {
		return low;
	}

	public void setLow(long low) {
		this.low = low;
	}

	public int getHigh() {
		return high;
	}

	public void setHigh(int high) {
		this.high = high;
	}

	public int getQ1() {
		return q1;
	}

	public void setQ1(int q1) {
		this.q1 = q1;
	}

	public int getQ2() {
		return q2;
	}

	public void setQ2(int q2) {
		this.q2 = q2;
	}

	public int getQ3() {
		return q3;
	}

	public void setQ3(int q3) {
		this.q3 = q3;
	}

	public int getQ4Index() {
		return q4Index;
	}

	public void setQ4Index(int q4Index) {
		this.q4Index = q4Index;
	}

	public int getQ4Sign() {
		return q4Sign;
	}

	public void setQ4Sign(int q4Sign) {
		this.q4Sign = q4Sign;
	}

}
