package ru.r2cloud.jradio.foresail1p;

import java.io.DataInputStream;
import java.io.IOException;

import ru.r2cloud.jradio.util.LittleEndianDataInputStream;
import ru.r2cloud.jradio.util.StreamUtils;

public class UhfHousekeeping {

	private long timestamp;
	private long uptime;
	private int bootcount;
	private int fdirCounter;
	private int mcuWdResetCount;
	private int mbeCount;
	private int busSyncErrors;
	private int busLenErrors;
	private int busCrcErrors;
	private int busReceiveTimeouts;
	private long totalTxFrames;
	private long totalRxFrames;
	private long totalHamTxFrames;
	private long totalHamRxFrames;
	private int hardwareSideABootcount;
	private int hardwareSideBBootcount;
	private int side;
	private SymbolRate symbolRateRx;
	private SymbolRate symbolRateTx;
	private long myWindowLength;
	private long peerWindowLength;
	private short mcuTemperature;
	private short paTemperature;
	private short backgroundRssi;
	private short backgroundMaxRssi;
	private short lastRssi;
	private short lastFreqOffset;

	public UhfHousekeeping() {
		// do nothing
	}

	public UhfHousekeeping(DataInputStream dis) throws IOException {
		// timestamp is big endian, everything else is little endian
		timestamp = StreamUtils.readUnsignedInt(dis);
		LittleEndianDataInputStream ldis = new LittleEndianDataInputStream(dis);
		uptime = ldis.readUnsignedInt();
		bootcount = ldis.readUnsignedShort();
		fdirCounter = ldis.readUnsignedByte();
		mcuWdResetCount = ldis.readUnsignedByte();
		mbeCount = ldis.readUnsignedByte();
		busSyncErrors = ldis.readUnsignedByte();
		busLenErrors = ldis.readUnsignedByte();
		busCrcErrors = ldis.readUnsignedByte();
		busReceiveTimeouts = ldis.readUnsignedByte();
		totalTxFrames = ldis.readUnsignedInt();
		totalRxFrames = ldis.readUnsignedInt();
		totalHamTxFrames = ldis.readUnsignedInt();
		totalHamRxFrames = ldis.readUnsignedInt();
		hardwareSideABootcount = ldis.readUnsignedShort();
		hardwareSideBBootcount = ldis.readUnsignedShort();
		side = ldis.readUnsignedByte();
		symbolRateRx = SymbolRate.valueOfCode(ldis.readUnsignedByte());
		symbolRateTx = SymbolRate.valueOfCode(ldis.readUnsignedByte());
		myWindowLength = ldis.readUnsignedInt();
		peerWindowLength = ldis.readUnsignedInt();
		mcuTemperature = ldis.readShort();
		paTemperature = ldis.readShort();
		backgroundRssi = ldis.readShort();
		backgroundMaxRssi = ldis.readShort();
		lastRssi = ldis.readShort();
		lastFreqOffset = ldis.readShort();
	}

	public long getTimestamp() {
		return timestamp;
	}

	public void setTimestamp(long timestamp) {
		this.timestamp = timestamp;
	}

	public long getUptime() {
		return uptime;
	}

	public void setUptime(long uptime) {
		this.uptime = uptime;
	}

	public int getBootcount() {
		return bootcount;
	}

	public void setBootcount(int bootcount) {
		this.bootcount = bootcount;
	}

	public int getFdirCounter() {
		return fdirCounter;
	}

	public void setFdirCounter(int fdirCounter) {
		this.fdirCounter = fdirCounter;
	}

	public int getMcuWdResetCount() {
		return mcuWdResetCount;
	}

	public void setMcuWdResetCount(int mcuWdResetCount) {
		this.mcuWdResetCount = mcuWdResetCount;
	}

	public int getMbeCount() {
		return mbeCount;
	}

	public void setMbeCount(int mbeCount) {
		this.mbeCount = mbeCount;
	}

	public int getBusSyncErrors() {
		return busSyncErrors;
	}

	public void setBusSyncErrors(int busSyncErrors) {
		this.busSyncErrors = busSyncErrors;
	}

	public int getBusLenErrors() {
		return busLenErrors;
	}

	public void setBusLenErrors(int busLenErrors) {
		this.busLenErrors = busLenErrors;
	}

	public int getBusCrcErrors() {
		return busCrcErrors;
	}

	public void setBusCrcErrors(int busCrcErrors) {
		this.busCrcErrors = busCrcErrors;
	}

	public int getBusReceiveTimeouts() {
		return busReceiveTimeouts;
	}

	public void setBusReceiveTimeouts(int busReceiveTimeouts) {
		this.busReceiveTimeouts = busReceiveTimeouts;
	}

	public long getTotalTxFrames() {
		return totalTxFrames;
	}

	public void setTotalTxFrames(long totalTxFrames) {
		this.totalTxFrames = totalTxFrames;
	}

	public long getTotalRxFrames() {
		return totalRxFrames;
	}

	public void setTotalRxFrames(long totalRxFrames) {
		this.totalRxFrames = totalRxFrames;
	}

	public long getTotalHamTxFrames() {
		return totalHamTxFrames;
	}

	public void setTotalHamTxFrames(long totalHamTxFrames) {
		this.totalHamTxFrames = totalHamTxFrames;
	}

	public long getTotalHamRxFrames() {
		return totalHamRxFrames;
	}

	public void setTotalHamRxFrames(long totalHamRxFrames) {
		this.totalHamRxFrames = totalHamRxFrames;
	}

	public int getHardwareSideABootcount() {
		return hardwareSideABootcount;
	}

	public void setHardwareSideABootcount(int hardwareSideABootcount) {
		this.hardwareSideABootcount = hardwareSideABootcount;
	}

	public int getHardwareSideBBootcount() {
		return hardwareSideBBootcount;
	}

	public void setHardwareSideBBootcount(int hardwareSideBBootcount) {
		this.hardwareSideBBootcount = hardwareSideBBootcount;
	}

	public int getSide() {
		return side;
	}

	public void setSide(int side) {
		this.side = side;
	}

	public SymbolRate getSymbolRateRx() {
		return symbolRateRx;
	}

	public void setSymbolRateRx(SymbolRate symbolRateRx) {
		this.symbolRateRx = symbolRateRx;
	}

	public SymbolRate getSymbolRateTx() {
		return symbolRateTx;
	}

	public void setSymbolRateTx(SymbolRate symbolRateTx) {
		this.symbolRateTx = symbolRateTx;
	}

	public long getMyWindowLength() {
		return myWindowLength;
	}

	public void setMyWindowLength(long myWindowLength) {
		this.myWindowLength = myWindowLength;
	}

	public long getPeerWindowLength() {
		return peerWindowLength;
	}

	public void setPeerWindowLength(long peerWindowLength) {
		this.peerWindowLength = peerWindowLength;
	}

	public short getMcuTemperature() {
		return mcuTemperature;
	}

	public void setMcuTemperature(short mcuTemperature) {
		this.mcuTemperature = mcuTemperature;
	}

	public short getPaTemperature() {
		return paTemperature;
	}

	public void setPaTemperature(short paTemperature) {
		this.paTemperature = paTemperature;
	}

	public short getBackgroundRssi() {
		return backgroundRssi;
	}

	public void setBackgroundRssi(short backgroundRssi) {
		this.backgroundRssi = backgroundRssi;
	}

	public short getBackgroundMaxRssi() {
		return backgroundMaxRssi;
	}

	public void setBackgroundMaxRssi(short backgroundMaxRssi) {
		this.backgroundMaxRssi = backgroundMaxRssi;
	}

	public short getLastRssi() {
		return lastRssi;
	}

	public void setLastRssi(short lastRssi) {
		this.lastRssi = lastRssi;
	}

	public short getLastFreqOffset() {
		return lastFreqOffset;
	}

	public void setLastFreqOffset(short lastFreqOffset) {
		this.lastFreqOffset = lastFreqOffset;
	}

}
