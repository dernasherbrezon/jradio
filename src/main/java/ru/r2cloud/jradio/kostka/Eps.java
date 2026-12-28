package ru.r2cloud.jradio.kostka;

import ru.r2cloud.jradio.fec.ccsds.UncorrectableException;

public class Eps {

	static final int LEGACY_LENGTH = 15;
	static final int LENGTH = 16;

	private long uptime;
	private long uptimeTot;
	private long resetCount;
	private long tempBoard;
	private long tempBat;
	private long batCharge;
	private long batIn;
	private long batOut;
	private long unreg;
	private long ch1;
	private long ch2;
	private long ch3;
	private long ch4;
	private long ch5;
	private long ch6;
	// null in the legacy format
	private Long gndWdtTimeout;

	public Eps() {
		// do nothing
	}

	// values without the "EPS" prefix
	Eps(String[] values) throws UncorrectableException {
		uptime = Values.toLong(values[0]);
		uptimeTot = Values.toLong(values[1]);
		resetCount = Values.toLong(values[2]);
		tempBoard = Values.toLong(values[3]);
		tempBat = Values.toLong(values[4]);
		batCharge = Values.toLong(values[5]);
		batIn = Values.toLong(values[6]);
		batOut = Values.toLong(values[7]);
		unreg = Values.toLong(values[8]);
		ch1 = Values.toLong(values[9]);
		ch2 = Values.toLong(values[10]);
		ch3 = Values.toLong(values[11]);
		ch4 = Values.toLong(values[12]);
		ch5 = Values.toLong(values[13]);
		ch6 = Values.toLong(values[14]);
		if (values.length == LENGTH) {
			gndWdtTimeout = Values.toLong(values[15]);
		}
	}

	public long getUptime() {
		return uptime;
	}

	public void setUptime(long uptime) {
		this.uptime = uptime;
	}

	public long getUptimeTot() {
		return uptimeTot;
	}

	public void setUptimeTot(long uptimeTot) {
		this.uptimeTot = uptimeTot;
	}

	public long getResetCount() {
		return resetCount;
	}

	public void setResetCount(long resetCount) {
		this.resetCount = resetCount;
	}

	public long getTempBoard() {
		return tempBoard;
	}

	public void setTempBoard(long tempBoard) {
		this.tempBoard = tempBoard;
	}

	public long getTempBat() {
		return tempBat;
	}

	public void setTempBat(long tempBat) {
		this.tempBat = tempBat;
	}

	public long getBatCharge() {
		return batCharge;
	}

	public void setBatCharge(long batCharge) {
		this.batCharge = batCharge;
	}

	public long getBatIn() {
		return batIn;
	}

	public void setBatIn(long batIn) {
		this.batIn = batIn;
	}

	public long getBatOut() {
		return batOut;
	}

	public void setBatOut(long batOut) {
		this.batOut = batOut;
	}

	public long getUnreg() {
		return unreg;
	}

	public void setUnreg(long unreg) {
		this.unreg = unreg;
	}

	public long getCh1() {
		return ch1;
	}

	public void setCh1(long ch1) {
		this.ch1 = ch1;
	}

	public long getCh2() {
		return ch2;
	}

	public void setCh2(long ch2) {
		this.ch2 = ch2;
	}

	public long getCh3() {
		return ch3;
	}

	public void setCh3(long ch3) {
		this.ch3 = ch3;
	}

	public long getCh4() {
		return ch4;
	}

	public void setCh4(long ch4) {
		this.ch4 = ch4;
	}

	public long getCh5() {
		return ch5;
	}

	public void setCh5(long ch5) {
		this.ch5 = ch5;
	}

	public long getCh6() {
		return ch6;
	}

	public void setCh6(long ch6) {
		this.ch6 = ch6;
	}

	public Long getGndWdtTimeout() {
		return gndWdtTimeout;
	}

	public void setGndWdtTimeout(Long gndWdtTimeout) {
		this.gndWdtTimeout = gndWdtTimeout;
	}

}
