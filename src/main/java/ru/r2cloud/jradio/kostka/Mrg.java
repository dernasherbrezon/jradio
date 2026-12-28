package ru.r2cloud.jradio.kostka;

import ru.r2cloud.jradio.fec.ccsds.UncorrectableException;

public class Mrg {

	static final int LENGTH = 13;

	private long uptime;
	private long uptimeTot;
	private long resetCount;
	private long rfResetCount;
	private long tempMcu;
	private long tempRf;
	private long tempPa;
	private long digipeaterCount;
	private String lastDigipeater;
	private long rxPacketCount;
	private long txPacketCount;
	// dBm
	private long actRssi;
	// dBm
	private long dcdRssi;

	public Mrg() {
		// do nothing
	}

	// values without the "MRG" (or legacy "U") prefix
	Mrg(String[] values) throws UncorrectableException {
		uptime = Values.toLong(values[0]);
		uptimeTot = Values.toLong(values[1]);
		resetCount = Values.toLong(values[2]);
		rfResetCount = Values.toLong(values[3]);
		tempMcu = Values.toLong(values[4]);
		tempRf = Values.toLong(values[5]);
		tempPa = Values.toLong(values[6]);
		digipeaterCount = Values.toLong(values[7]);
		lastDigipeater = values[8];
		rxPacketCount = Values.toLong(values[9]);
		txPacketCount = Values.toLong(values[10]);
		actRssi = toDbm(values[11]);
		dcdRssi = toDbm(values[12]);
	}

	private static long toDbm(String value) throws UncorrectableException {
		return Values.toLong(value) / 2 - 134;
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

	public long getRfResetCount() {
		return rfResetCount;
	}

	public void setRfResetCount(long rfResetCount) {
		this.rfResetCount = rfResetCount;
	}

	public long getTempMcu() {
		return tempMcu;
	}

	public void setTempMcu(long tempMcu) {
		this.tempMcu = tempMcu;
	}

	public long getTempRf() {
		return tempRf;
	}

	public void setTempRf(long tempRf) {
		this.tempRf = tempRf;
	}

	public long getTempPa() {
		return tempPa;
	}

	public void setTempPa(long tempPa) {
		this.tempPa = tempPa;
	}

	public long getDigipeaterCount() {
		return digipeaterCount;
	}

	public void setDigipeaterCount(long digipeaterCount) {
		this.digipeaterCount = digipeaterCount;
	}

	public String getLastDigipeater() {
		return lastDigipeater;
	}

	public void setLastDigipeater(String lastDigipeater) {
		this.lastDigipeater = lastDigipeater;
	}

	public long getRxPacketCount() {
		return rxPacketCount;
	}

	public void setRxPacketCount(long rxPacketCount) {
		this.rxPacketCount = rxPacketCount;
	}

	public long getTxPacketCount() {
		return txPacketCount;
	}

	public void setTxPacketCount(long txPacketCount) {
		this.txPacketCount = txPacketCount;
	}

	public long getActRssi() {
		return actRssi;
	}

	public void setActRssi(long actRssi) {
		this.actRssi = actRssi;
	}

	public long getDcdRssi() {
		return dcdRssi;
	}

	public void setDcdRssi(long dcdRssi) {
		this.dcdRssi = dcdRssi;
	}

}
