package ru.r2cloud.jradio.fossasat;

import java.io.IOException;

import ru.r2cloud.jradio.util.LittleEndianDataInputStream;

public class FossaSat2e27Telemetry {

	private long gpsTime;
	private int x;
	private int y;
	private int z;
	private byte temperatureObc;
	private byte temperatureAdcs;
	private byte temperature;
	private byte temperatureEps;
	private byte temperatureSband;
	private int batteryBus;

	public FossaSat2e27Telemetry() {
		// do nothing
	}

	public FossaSat2e27Telemetry(LittleEndianDataInputStream dis) throws IOException {
		dis.skipBytes(1);
		gpsTime = dis.readUnsignedInt();
		dis.skipBytes(3);
		// ECEF, centimeters
		x = dis.readInt();
		y = dis.readInt();
		z = dis.readInt();
		temperatureObc = dis.readByte();
		temperatureAdcs = dis.readByte();
		// not labeled on the official website
		temperature = dis.readByte();
		temperatureEps = dis.readByte();
		temperatureSband = dis.readByte();
		batteryBus = dis.readUnsignedShort();
	}

	public long getGpsTime() {
		return gpsTime;
	}

	public void setGpsTime(long gpsTime) {
		this.gpsTime = gpsTime;
	}

	public int getX() {
		return x;
	}

	public void setX(int x) {
		this.x = x;
	}

	public int getY() {
		return y;
	}

	public void setY(int y) {
		this.y = y;
	}

	public int getZ() {
		return z;
	}

	public void setZ(int z) {
		this.z = z;
	}

	public byte getTemperatureObc() {
		return temperatureObc;
	}

	public void setTemperatureObc(byte temperatureObc) {
		this.temperatureObc = temperatureObc;
	}

	public byte getTemperatureAdcs() {
		return temperatureAdcs;
	}

	public void setTemperatureAdcs(byte temperatureAdcs) {
		this.temperatureAdcs = temperatureAdcs;
	}

	public byte getTemperature() {
		return temperature;
	}

	public void setTemperature(byte temperature) {
		this.temperature = temperature;
	}

	public byte getTemperatureEps() {
		return temperatureEps;
	}

	public void setTemperatureEps(byte temperatureEps) {
		this.temperatureEps = temperatureEps;
	}

	public byte getTemperatureSband() {
		return temperatureSband;
	}

	public void setTemperatureSband(byte temperatureSband) {
		this.temperatureSband = temperatureSband;
	}

	public int getBatteryBus() {
		return batteryBus;
	}

	public void setBatteryBus(int batteryBus) {
		this.batteryBus = batteryBus;
	}

}
