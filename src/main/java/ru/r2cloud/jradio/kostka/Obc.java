package ru.r2cloud.jradio.kostka;

import ru.r2cloud.jradio.fec.ccsds.UncorrectableException;

public class Obc {

	static final int LEGACY_LENGTH = 9;
	static final int LENGTH = 10;

	private long sysStat;
	private long satOpmode;
	private long cpuLoadPerc;
	private long uptime;
	private long uptimeTot;
	private long unixTime;
	private long lastErr;
	// degC
	private double tempMcu;
	// degC
	private double tempExt;
	// null in the legacy format
	private Long resetCount;

	public Obc() {
		// do nothing
	}

	// values without the "OBC" prefix
	Obc(String[] values) throws UncorrectableException {
		boolean legacy = values.length == LEGACY_LENGTH;
		sysStat = Values.toLong(values[0]);
		satOpmode = Values.toLong(values[1]);
		cpuLoadPerc = Values.toLong(values[2]);
		uptime = Values.toLong(values[3]);
		uptimeTot = Values.toLong(values[4]);
		unixTime = Values.toLong(values[5]);
		lastErr = Values.toLong(values[6]);
		if (legacy) {
			tempMcu = Values.toFixedPoint(values[7]);
			tempExt = Values.toFixedPoint(values[8]);
		} else {
			tempMcu = Values.toLong(values[7]) / 100.0;
			tempExt = Values.toLong(values[8]) / 100.0;
			resetCount = Values.toLong(values[9]);
		}
	}

	public long getSysStat() {
		return sysStat;
	}

	public void setSysStat(long sysStat) {
		this.sysStat = sysStat;
	}

	public long getSatOpmode() {
		return satOpmode;
	}

	public void setSatOpmode(long satOpmode) {
		this.satOpmode = satOpmode;
	}

	public long getCpuLoadPerc() {
		return cpuLoadPerc;
	}

	public void setCpuLoadPerc(long cpuLoadPerc) {
		this.cpuLoadPerc = cpuLoadPerc;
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

	public long getUnixTime() {
		return unixTime;
	}

	public void setUnixTime(long unixTime) {
		this.unixTime = unixTime;
	}

	public long getLastErr() {
		return lastErr;
	}

	public void setLastErr(long lastErr) {
		this.lastErr = lastErr;
	}

	public double getTempMcu() {
		return tempMcu;
	}

	public void setTempMcu(double tempMcu) {
		this.tempMcu = tempMcu;
	}

	public double getTempExt() {
		return tempExt;
	}

	public void setTempExt(double tempExt) {
		this.tempExt = tempExt;
	}

	public Long getResetCount() {
		return resetCount;
	}

	public void setResetCount(Long resetCount) {
		this.resetCount = resetCount;
	}

}
