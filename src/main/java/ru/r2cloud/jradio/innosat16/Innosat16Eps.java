package ru.r2cloud.jradio.innosat16;

import java.io.IOException;

import ru.r2cloud.jradio.util.LittleEndianDataInputStream;

public class Innosat16Eps {

	private Innosat16EpsMode mode;
	private int consumptionCurrent;
	private int solarCellsCurrent;
	private int cellVoltageFull;
	private byte batteryTemperature;
	private byte temperatureSpYPos;
	private byte temperatureSpYNeg;
	private byte temperatureSpXPos;
	private byte temperatureSpXNeg;
	private int systemsStatus;
	private int bootCount;

	public Innosat16Eps() {
		// do nothing
	}

	public Innosat16Eps(LittleEndianDataInputStream dis) throws IOException {
		mode = Innosat16EpsMode.valueOfCode(dis.readUnsignedByte());
		consumptionCurrent = dis.readUnsignedShort();
		solarCellsCurrent = dis.readUnsignedShort();
		cellVoltageFull = dis.readUnsignedShort();
		batteryTemperature = dis.readByte();
		temperatureSpYPos = dis.readByte();
		temperatureSpYNeg = dis.readByte();
		temperatureSpXPos = dis.readByte();
		temperatureSpXNeg = dis.readByte();
		systemsStatus = dis.readUnsignedShort();
		bootCount = dis.readUnsignedShort();
	}

	public Innosat16EpsMode getMode() {
		return mode;
	}

	public void setMode(Innosat16EpsMode mode) {
		this.mode = mode;
	}

	public int getConsumptionCurrent() {
		return consumptionCurrent;
	}

	public void setConsumptionCurrent(int consumptionCurrent) {
		this.consumptionCurrent = consumptionCurrent;
	}

	public int getSolarCellsCurrent() {
		return solarCellsCurrent;
	}

	public void setSolarCellsCurrent(int solarCellsCurrent) {
		this.solarCellsCurrent = solarCellsCurrent;
	}

	public int getCellVoltageFull() {
		return cellVoltageFull;
	}

	public void setCellVoltageFull(int cellVoltageFull) {
		this.cellVoltageFull = cellVoltageFull;
	}

	public byte getBatteryTemperature() {
		return batteryTemperature;
	}

	public void setBatteryTemperature(byte batteryTemperature) {
		this.batteryTemperature = batteryTemperature;
	}

	public byte getTemperatureSpYPos() {
		return temperatureSpYPos;
	}

	public void setTemperatureSpYPos(byte temperatureSpYPos) {
		this.temperatureSpYPos = temperatureSpYPos;
	}

	public byte getTemperatureSpYNeg() {
		return temperatureSpYNeg;
	}

	public void setTemperatureSpYNeg(byte temperatureSpYNeg) {
		this.temperatureSpYNeg = temperatureSpYNeg;
	}

	public byte getTemperatureSpXPos() {
		return temperatureSpXPos;
	}

	public void setTemperatureSpXPos(byte temperatureSpXPos) {
		this.temperatureSpXPos = temperatureSpXPos;
	}

	public byte getTemperatureSpXNeg() {
		return temperatureSpXNeg;
	}

	public void setTemperatureSpXNeg(byte temperatureSpXNeg) {
		this.temperatureSpXNeg = temperatureSpXNeg;
	}

	public int getSystemsStatus() {
		return systemsStatus;
	}

	public void setSystemsStatus(int systemsStatus) {
		this.systemsStatus = systemsStatus;
	}

	public int getBootCount() {
		return bootCount;
	}

	public void setBootCount(int bootCount) {
		this.bootCount = bootCount;
	}

}
