package ru.r2cloud.jradio.cp16;

import java.io.DataInputStream;
import java.io.IOException;

import ru.r2cloud.jradio.util.StreamUtils;

public class FlightSoftwareTelemetry {

	private long userCpuTime;
	private long niceCpuTime;
	private long sysCpuTime;
	private long idleCpuTime;
	private int processes;
	private int procsRunning;
	private int procsBlocked;
	private long memFree;
	private long memBuffered;
	private long memCached;
	private long vmallocTotal;
	private long vmallocUsed;
	private long dirDataFreeBytes;
	private long dirSdcardFreeBytes;
	private long loBytes;
	private int loPackets;
	private long nandErasures;
	private int load1min;
	private int load5min;
	private int load15min;
	private int beaconCount;
	private long rtc;
	private long bootTime;
	private int longDurCounter;

	public FlightSoftwareTelemetry() {
		// do nothing
	}

	public FlightSoftwareTelemetry(DataInputStream dis) throws IOException {
		userCpuTime = StreamUtils.readUnsignedInt(dis);
		niceCpuTime = StreamUtils.readUnsignedInt(dis);
		sysCpuTime = StreamUtils.readUnsignedInt(dis);
		idleCpuTime = StreamUtils.readUnsignedInt(dis);
		processes = dis.readUnsignedShort();
		procsRunning = dis.readUnsignedShort();
		procsBlocked = dis.readUnsignedShort();
		memFree = StreamUtils.readUnsignedInt(dis);
		memBuffered = StreamUtils.readUnsignedInt(dis);
		memCached = StreamUtils.readUnsignedInt(dis);
		vmallocTotal = StreamUtils.readUnsignedInt(dis);
		vmallocUsed = StreamUtils.readUnsignedInt(dis);

		dirDataFreeBytes = readBytes(dis);
		dirSdcardFreeBytes = readBytes(dis);
		loBytes = StreamUtils.readUnsignedInt(dis);
		loPackets = dis.readUnsignedShort();
		nandErasures = StreamUtils.readUnsignedInt(dis);
		load1min = dis.readUnsignedShort();
		load5min = dis.readUnsignedShort();
		load15min = dis.readUnsignedShort();
		beaconCount = dis.readUnsignedShort();
		rtc = StreamUtils.readUnsignedInt(dis);
		bootTime = StreamUtils.readUnsignedInt(dis);
		longDurCounter = dis.readUnsignedShort();
	}

	private static long readBytes(DataInputStream dis) throws IOException {
		long raw = StreamUtils.readUnsignedInt(dis);
		if ((raw & 0x80000000L) != 0) {
			return (raw & 0x7fffffffL) * 1024;
		} else {
			return (raw & 0x7fffffffL);
		}
	}

	public long getUserCpuTime() {
		return userCpuTime;
	}

	public void setUserCpuTime(long userCpuTime) {
		this.userCpuTime = userCpuTime;
	}

	public long getNiceCpuTime() {
		return niceCpuTime;
	}

	public void setNiceCpuTime(long niceCpuTime) {
		this.niceCpuTime = niceCpuTime;
	}

	public long getSysCpuTime() {
		return sysCpuTime;
	}

	public void setSysCpuTime(long sysCpuTime) {
		this.sysCpuTime = sysCpuTime;
	}

	public long getIdleCpuTime() {
		return idleCpuTime;
	}

	public void setIdleCpuTime(long idleCpuTime) {
		this.idleCpuTime = idleCpuTime;
	}

	public int getProcesses() {
		return processes;
	}

	public void setProcesses(int processes) {
		this.processes = processes;
	}

	public int getProcsRunning() {
		return procsRunning;
	}

	public void setProcsRunning(int procsRunning) {
		this.procsRunning = procsRunning;
	}

	public int getProcsBlocked() {
		return procsBlocked;
	}

	public void setProcsBlocked(int procsBlocked) {
		this.procsBlocked = procsBlocked;
	}

	public long getMemFree() {
		return memFree;
	}

	public void setMemFree(long memFree) {
		this.memFree = memFree;
	}

	public long getMemBuffered() {
		return memBuffered;
	}

	public void setMemBuffered(long memBuffered) {
		this.memBuffered = memBuffered;
	}

	public long getMemCached() {
		return memCached;
	}

	public void setMemCached(long memCached) {
		this.memCached = memCached;
	}

	public long getVmallocTotal() {
		return vmallocTotal;
	}

	public void setVmallocTotal(long vmallocTotal) {
		this.vmallocTotal = vmallocTotal;
	}

	public long getVmallocUsed() {
		return vmallocUsed;
	}

	public void setVmallocUsed(long vmallocUsed) {
		this.vmallocUsed = vmallocUsed;
	}

	public long getDirDataFreeBytes() {
		return dirDataFreeBytes;
	}

	public void setDirDataFreeBytes(long dirDataFreeBytes) {
		this.dirDataFreeBytes = dirDataFreeBytes;
	}

	public long getDirSdcardFreeBytes() {
		return dirSdcardFreeBytes;
	}

	public void setDirSdcardFreeBytes(long dirSdcardFreeBytes) {
		this.dirSdcardFreeBytes = dirSdcardFreeBytes;
	}

	public long getLoBytes() {
		return loBytes;
	}

	public void setLoBytes(long loBytes) {
		this.loBytes = loBytes;
	}

	public int getLoPackets() {
		return loPackets;
	}

	public void setLoPackets(int loPackets) {
		this.loPackets = loPackets;
	}

	public long getNandErasures() {
		return nandErasures;
	}

	public void setNandErasures(long nandErasures) {
		this.nandErasures = nandErasures;
	}

	public int getLoad1min() {
		return load1min;
	}

	public void setLoad1min(int load1min) {
		this.load1min = load1min;
	}

	public int getLoad5min() {
		return load5min;
	}

	public void setLoad5min(int load5min) {
		this.load5min = load5min;
	}

	public int getLoad15min() {
		return load15min;
	}

	public void setLoad15min(int load15min) {
		this.load15min = load15min;
	}

	public int getBeaconCount() {
		return beaconCount;
	}

	public void setBeaconCount(int beaconCount) {
		this.beaconCount = beaconCount;
	}

	public long getRtc() {
		return rtc;
	}

	public void setRtc(long rtc) {
		this.rtc = rtc;
	}

	public long getBootTime() {
		return bootTime;
	}

	public void setBootTime(long bootTime) {
		this.bootTime = bootTime;
	}

	public int getLongDurCounter() {
		return longDurCounter;
	}

	public void setLongDurCounter(int longDurCounter) {
		this.longDurCounter = longDurCounter;
	}

}
