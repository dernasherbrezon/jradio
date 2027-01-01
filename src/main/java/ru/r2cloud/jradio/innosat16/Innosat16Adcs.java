package ru.r2cloud.jradio.innosat16;

import java.io.IOException;

import ru.r2cloud.jradio.util.LittleEndianDataInputStream;

public class Innosat16Adcs {

	private int mtMode;
	private int rmMode;
	private int kfMode;
	private int filterResetCount;
	private int sensorsState;
	private int flywheelState;

	public Innosat16Adcs() {
		// do nothing
	}

	public Innosat16Adcs(LittleEndianDataInputStream dis) throws IOException {
		mtMode = dis.readUnsignedByte();
		rmMode = dis.readUnsignedByte();
		kfMode = dis.readUnsignedByte();
		filterResetCount = dis.readUnsignedByte();
		sensorsState = dis.readUnsignedShort();
		flywheelState = dis.readUnsignedByte();
	}

	public int getMtMode() {
		return mtMode;
	}

	public void setMtMode(int mtMode) {
		this.mtMode = mtMode;
	}

	public int getRmMode() {
		return rmMode;
	}

	public void setRmMode(int rmMode) {
		this.rmMode = rmMode;
	}

	public int getKfMode() {
		return kfMode;
	}

	public void setKfMode(int kfMode) {
		this.kfMode = kfMode;
	}

	public int getFilterResetCount() {
		return filterResetCount;
	}

	public void setFilterResetCount(int filterResetCount) {
		this.filterResetCount = filterResetCount;
	}

	public int getSensorsState() {
		return sensorsState;
	}

	public void setSensorsState(int sensorsState) {
		this.sensorsState = sensorsState;
	}

	public int getFlywheelState() {
		return flywheelState;
	}

	public void setFlywheelState(int flywheelState) {
		this.flywheelState = flywheelState;
	}

}
