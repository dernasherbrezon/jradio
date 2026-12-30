package ru.r2cloud.jradio.foresail1p;

import java.io.DataInputStream;
import java.io.IOException;

import ru.r2cloud.jradio.util.LittleEndianDataInputStream;
import ru.r2cloud.jradio.util.StreamUtils;

public class ObcHousekeeping {

	private long timestamp;
	private int side;
	private int fdirMode;
	private int sysWatchdogCounter;
	private int scheduler;
	private int softwareRevision;
	private long uptime;
	private int heapFree;
	private int cpuLoad;
	private int fsFreeSpace;
	private int arbiterUptime;
	private int arbiterAge;
	private int arbiterBootcount;
	private short arbiterTemperature;
	private int sideABootcount;
	private int sideAHeartbeat;
	private int sideAFailCounter;
	private int sideAFailReason;
	private int sideBBootcount;
	private int sideBHeartbeat;
	private int sideBFailCounter;
	private int sideBFailReason;
	private int arbiterLog1;
	private int arbiterLog2;
	private int arbiterLog3;
	private int arbiterLog4;

	public ObcHousekeeping() {
		// do nothing
	}

	public ObcHousekeeping(DataInputStream dis) throws IOException {
		// timestamp is big endian, everything else is little endian
		timestamp = StreamUtils.readUnsignedInt(dis);
		LittleEndianDataInputStream ldis = new LittleEndianDataInputStream(dis);
		side = ldis.readUnsignedByte();
		fdirMode = ldis.readUnsignedByte();
		sysWatchdogCounter = ldis.readUnsignedShort();
		scheduler = ldis.readUnsignedByte();
		softwareRevision = ldis.readUnsignedByte();
		uptime = ldis.readUnsignedInt();
		heapFree = ldis.readUnsignedByte();
		cpuLoad = ldis.readUnsignedByte();
		fsFreeSpace = ldis.readUnsignedShort();
		arbiterUptime = ldis.readUnsignedShort();
		arbiterAge = ldis.readUnsignedShort();
		arbiterBootcount = ldis.readUnsignedShort();
		arbiterTemperature = ldis.readShort();
		sideABootcount = ldis.readUnsignedByte();
		sideAHeartbeat = ldis.readUnsignedByte();
		sideAFailCounter = ldis.readUnsignedByte();
		sideAFailReason = ldis.readUnsignedByte();
		sideBBootcount = ldis.readUnsignedByte();
		sideBHeartbeat = ldis.readUnsignedByte();
		sideBFailCounter = ldis.readUnsignedByte();
		sideBFailReason = ldis.readUnsignedByte();
		arbiterLog1 = ldis.readUnsignedShort();
		arbiterLog2 = ldis.readUnsignedShort();
		arbiterLog3 = ldis.readUnsignedShort();
		arbiterLog4 = ldis.readUnsignedShort();
	}

	public long getTimestamp() {
		return timestamp;
	}

	public void setTimestamp(long timestamp) {
		this.timestamp = timestamp;
	}

	public int getSide() {
		return side;
	}

	public void setSide(int side) {
		this.side = side;
	}

	public int getFdirMode() {
		return fdirMode;
	}

	public void setFdirMode(int fdirMode) {
		this.fdirMode = fdirMode;
	}

	public int getSysWatchdogCounter() {
		return sysWatchdogCounter;
	}

	public void setSysWatchdogCounter(int sysWatchdogCounter) {
		this.sysWatchdogCounter = sysWatchdogCounter;
	}

	public int getScheduler() {
		return scheduler;
	}

	public void setScheduler(int scheduler) {
		this.scheduler = scheduler;
	}

	public int getSoftwareRevision() {
		return softwareRevision;
	}

	public void setSoftwareRevision(int softwareRevision) {
		this.softwareRevision = softwareRevision;
	}

	public long getUptime() {
		return uptime;
	}

	public void setUptime(long uptime) {
		this.uptime = uptime;
	}

	public int getHeapFree() {
		return heapFree;
	}

	public void setHeapFree(int heapFree) {
		this.heapFree = heapFree;
	}

	public int getCpuLoad() {
		return cpuLoad;
	}

	public void setCpuLoad(int cpuLoad) {
		this.cpuLoad = cpuLoad;
	}

	public int getFsFreeSpace() {
		return fsFreeSpace;
	}

	public void setFsFreeSpace(int fsFreeSpace) {
		this.fsFreeSpace = fsFreeSpace;
	}

	public int getArbiterUptime() {
		return arbiterUptime;
	}

	public void setArbiterUptime(int arbiterUptime) {
		this.arbiterUptime = arbiterUptime;
	}

	public int getArbiterAge() {
		return arbiterAge;
	}

	public void setArbiterAge(int arbiterAge) {
		this.arbiterAge = arbiterAge;
	}

	public int getArbiterBootcount() {
		return arbiterBootcount;
	}

	public void setArbiterBootcount(int arbiterBootcount) {
		this.arbiterBootcount = arbiterBootcount;
	}

	public short getArbiterTemperature() {
		return arbiterTemperature;
	}

	public void setArbiterTemperature(short arbiterTemperature) {
		this.arbiterTemperature = arbiterTemperature;
	}

	public int getSideABootcount() {
		return sideABootcount;
	}

	public void setSideABootcount(int sideABootcount) {
		this.sideABootcount = sideABootcount;
	}

	public int getSideAHeartbeat() {
		return sideAHeartbeat;
	}

	public void setSideAHeartbeat(int sideAHeartbeat) {
		this.sideAHeartbeat = sideAHeartbeat;
	}

	public int getSideAFailCounter() {
		return sideAFailCounter;
	}

	public void setSideAFailCounter(int sideAFailCounter) {
		this.sideAFailCounter = sideAFailCounter;
	}

	public int getSideAFailReason() {
		return sideAFailReason;
	}

	public void setSideAFailReason(int sideAFailReason) {
		this.sideAFailReason = sideAFailReason;
	}

	public int getSideBBootcount() {
		return sideBBootcount;
	}

	public void setSideBBootcount(int sideBBootcount) {
		this.sideBBootcount = sideBBootcount;
	}

	public int getSideBHeartbeat() {
		return sideBHeartbeat;
	}

	public void setSideBHeartbeat(int sideBHeartbeat) {
		this.sideBHeartbeat = sideBHeartbeat;
	}

	public int getSideBFailCounter() {
		return sideBFailCounter;
	}

	public void setSideBFailCounter(int sideBFailCounter) {
		this.sideBFailCounter = sideBFailCounter;
	}

	public int getSideBFailReason() {
		return sideBFailReason;
	}

	public void setSideBFailReason(int sideBFailReason) {
		this.sideBFailReason = sideBFailReason;
	}

	public int getArbiterLog1() {
		return arbiterLog1;
	}

	public void setArbiterLog1(int arbiterLog1) {
		this.arbiterLog1 = arbiterLog1;
	}

	public int getArbiterLog2() {
		return arbiterLog2;
	}

	public void setArbiterLog2(int arbiterLog2) {
		this.arbiterLog2 = arbiterLog2;
	}

	public int getArbiterLog3() {
		return arbiterLog3;
	}

	public void setArbiterLog3(int arbiterLog3) {
		this.arbiterLog3 = arbiterLog3;
	}

	public int getArbiterLog4() {
		return arbiterLog4;
	}

	public void setArbiterLog4(int arbiterLog4) {
		this.arbiterLog4 = arbiterLog4;
	}

}
