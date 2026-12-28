package ru.r2cloud.jradio.kostka;

import ru.r2cloud.jradio.fec.ccsds.UncorrectableException;

public class Atr {

	static final int LENGTH = 7;

	private long uptime;
	private long uptimeTot;
	private long resetCount;
	private long rssi;
	private long rxPacketCount;
	// degC, 0 if not valid
	private double tempMcu;
	// degC, 0 if not valid
	private double tempBoard;

	public Atr() {
		// do nothing
	}

	// values without the "ATR" prefix
	Atr(String[] values) throws UncorrectableException {
		uptime = Values.toLong(values[0]);
		uptimeTot = Values.toLong(values[1]);
		resetCount = Values.toLong(values[2]);
		rssi = Values.toLong(values[3]);
		rxPacketCount = Values.toLong(values[4]);
		tempMcu = Values.toLong(values[5]) / 100.0;
		tempBoard = Values.toLong(values[6]) / 100.0;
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

	public long getRssi() {
		return rssi;
	}

	public void setRssi(long rssi) {
		this.rssi = rssi;
	}

	public long getRxPacketCount() {
		return rxPacketCount;
	}

	public void setRxPacketCount(long rxPacketCount) {
		this.rxPacketCount = rxPacketCount;
	}

	public double getTempMcu() {
		return tempMcu;
	}

	public void setTempMcu(double tempMcu) {
		this.tempMcu = tempMcu;
	}

	public double getTempBoard() {
		return tempBoard;
	}

	public void setTempBoard(double tempBoard) {
		this.tempBoard = tempBoard;
	}

}
