package ru.r2cloud.jradio.fossasat;

import java.io.IOException;

import ru.r2cloud.jradio.util.LittleEndianDataInputStream;

/**
 * Telemetry of FOSSASat-2E satellites. There are two layouts, which share the leading fields. Fields missing from a layout are null.
 */
public class FossaSatTelemetry {

	private long gpsTime;
	private int x;
	private int y;
	private int z;
	private byte temperatureObc;
	private byte temperatureAdcs;
	private byte temperature;
	// FOSSASat-2E18, 2E20, 2E21, 2E22, 2E23, 2E25, 2E26
	private Byte temperatureMppt;
	// FOSSASat-2E19, 2E27
	private Byte temperatureEps;
	private Byte temperatureSband;
	private Integer batteryBus;

	public FossaSatTelemetry() {
		// do nothing
	}

	public static FossaSatTelemetry read2e21(LittleEndianDataInputStream dis) throws IOException {
		FossaSatTelemetry result = new FossaSatTelemetry();
		result.readCommon(dis);
		result.temperatureMppt = dis.readByte();
		return result;
	}

	public static FossaSatTelemetry read2e27(LittleEndianDataInputStream dis) throws IOException {
		FossaSatTelemetry result = new FossaSatTelemetry();
		result.readCommon(dis);
		result.temperatureEps = dis.readByte();
		result.temperatureSband = dis.readByte();
		result.batteryBus = dis.readUnsignedShort();
		return result;
	}

	private void readCommon(LittleEndianDataInputStream dis) throws IOException {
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

	public Byte getTemperatureMppt() {
		return temperatureMppt;
	}

	public void setTemperatureMppt(Byte temperatureMppt) {
		this.temperatureMppt = temperatureMppt;
	}

	public Byte getTemperatureEps() {
		return temperatureEps;
	}

	public void setTemperatureEps(Byte temperatureEps) {
		this.temperatureEps = temperatureEps;
	}

	public Byte getTemperatureSband() {
		return temperatureSband;
	}

	public void setTemperatureSband(Byte temperatureSband) {
		this.temperatureSband = temperatureSband;
	}

	public Integer getBatteryBus() {
		return batteryBus;
	}

	public void setBatteryBus(Integer batteryBus) {
		this.batteryBus = batteryBus;
	}

}
