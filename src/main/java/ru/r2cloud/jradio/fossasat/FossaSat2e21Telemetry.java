package ru.r2cloud.jradio.fossasat;

import java.io.IOException;

import ru.r2cloud.jradio.util.LittleEndianDataInputStream;

public class FossaSat2e21Telemetry {

	private long gpsTime;
	private int x;
	private int y;
	private int z;
	private byte temperatureObc;
	private byte temperatureAdcs;
	private byte temperature;
	private byte temperatureMppt;

	public FossaSat2e21Telemetry() {
		// do nothing
	}

	public FossaSat2e21Telemetry(LittleEndianDataInputStream dis) throws IOException {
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
		temperatureMppt = dis.readByte();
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

	public byte getTemperatureMppt() {
		return temperatureMppt;
	}

	public void setTemperatureMppt(byte temperatureMppt) {
		this.temperatureMppt = temperatureMppt;
	}

}
