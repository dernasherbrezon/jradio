package ru.r2cloud.jradio.fossasat;

import java.io.IOException;

import ru.r2cloud.jradio.util.LittleEndianDataInputStream;

public class FossaSat2e27Telemetry {

	private int unknown1;
	private long gpsTime;
	private int unknown2;
	private int unknown3;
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
		unknown1 = dis.readUnsignedByte();
		gpsTime = dis.readUnsignedInt();
		unknown2 = dis.readUnsignedShort();
		unknown3 = dis.readUnsignedByte();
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

	public int getUnknown1() {
		return unknown1;
	}

	public void setUnknown1(int unknown1) {
		this.unknown1 = unknown1;
	}

	public long getGpsTime() {
		return gpsTime;
	}

	public void setGpsTime(long gpsTime) {
		this.gpsTime = gpsTime;
	}

	public int getUnknown2() {
		return unknown2;
	}

	public void setUnknown2(int unknown2) {
		this.unknown2 = unknown2;
	}

	public int getUnknown3() {
		return unknown3;
	}

	public void setUnknown3(int unknown3) {
		this.unknown3 = unknown3;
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
