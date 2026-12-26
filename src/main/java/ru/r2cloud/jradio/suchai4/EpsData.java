package ru.r2cloud.jradio.suchai4;

import java.io.DataInputStream;
import java.io.IOException;

import ru.r2cloud.jradio.util.StreamUtils;

public class EpsData {

	private long index;
	private long timestamp;
	private long curSun;
	private long curSys;
	private long vbatt;
	private int tempEps;
	private int tempBat;

	public EpsData() {
		// do nothing
	}

	public EpsData(DataInputStream dis) throws IOException {
		index = StreamUtils.readUnsignedInt(dis);
		timestamp = StreamUtils.readUnsignedInt(dis);
		curSun = StreamUtils.readUnsignedInt(dis);
		curSys = StreamUtils.readUnsignedInt(dis);
		vbatt = StreamUtils.readUnsignedInt(dis);
		tempEps = dis.readInt();
		tempBat = dis.readInt();
	}

	public long getIndex() {
		return index;
	}

	public void setIndex(long index) {
		this.index = index;
	}

	public long getTimestamp() {
		return timestamp;
	}

	public void setTimestamp(long timestamp) {
		this.timestamp = timestamp;
	}

	public long getCurSun() {
		return curSun;
	}

	public void setCurSun(long curSun) {
		this.curSun = curSun;
	}

	public long getCurSys() {
		return curSys;
	}

	public void setCurSys(long curSys) {
		this.curSys = curSys;
	}

	public long getVbatt() {
		return vbatt;
	}

	public void setVbatt(long vbatt) {
		this.vbatt = vbatt;
	}

	public int getTempEps() {
		return tempEps;
	}

	public void setTempEps(int tempEps) {
		this.tempEps = tempEps;
	}

	public int getTempBat() {
		return tempBat;
	}

	public void setTempBat(int tempBat) {
		this.tempBat = tempBat;
	}

}
