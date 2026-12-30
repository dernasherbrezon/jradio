package ru.r2cloud.jradio.spirone;

import java.io.DataInputStream;
import java.io.IOException;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.TimeZone;

public class SimpleBeacon {

	private int firmwareVersion;
	private Date satelliteTime;
	private PositioningFlag positioningFlag;
	private int positionX;
	private int positionY;
	private int positionZ;
	private int velocityX;
	private int velocityY;
	private int velocityZ;
	private BatteryMode batteryMode;
	private int batteryVoltage;

	public SimpleBeacon() {
		// do nothing
	}

	public SimpleBeacon(DataInputStream dis) throws IOException {
		firmwareVersion = dis.readUnsignedByte();
		satelliteTime = readTime(dis);
		positioningFlag = PositioningFlag.valueOfCode(dis.readUnsignedByte());
		positionX = dis.readInt();
		positionY = dis.readInt();
		positionZ = dis.readInt();
		velocityX = dis.readInt();
		velocityY = dis.readInt();
		velocityZ = dis.readInt();
		batteryMode = BatteryMode.valueOfCode(dis.readUnsignedByte());
		batteryVoltage = dis.readUnsignedShort();
	}

	private static Date readTime(DataInputStream dis) throws IOException {
		int year = 2000 + dis.readUnsignedByte();
		int month = dis.readUnsignedByte();
		int day = dis.readUnsignedByte();
		int hour = dis.readUnsignedByte();
		int minute = dis.readUnsignedByte();
		int second = dis.readUnsignedByte();
		Calendar calendar = new GregorianCalendar(TimeZone.getTimeZone("UTC"));
		calendar.clear();
		calendar.set(year, month - 1, day, hour, minute, second);
		return calendar.getTime();
	}

	public int getFirmwareVersion() {
		return firmwareVersion;
	}

	public void setFirmwareVersion(int firmwareVersion) {
		this.firmwareVersion = firmwareVersion;
	}

	public Date getSatelliteTime() {
		return satelliteTime;
	}

	public void setSatelliteTime(Date satelliteTime) {
		this.satelliteTime = satelliteTime;
	}

	public PositioningFlag getPositioningFlag() {
		return positioningFlag;
	}

	public void setPositioningFlag(PositioningFlag positioningFlag) {
		this.positioningFlag = positioningFlag;
	}

	public int getPositionX() {
		return positionX;
	}

	public void setPositionX(int positionX) {
		this.positionX = positionX;
	}

	public int getPositionY() {
		return positionY;
	}

	public void setPositionY(int positionY) {
		this.positionY = positionY;
	}

	public int getPositionZ() {
		return positionZ;
	}

	public void setPositionZ(int positionZ) {
		this.positionZ = positionZ;
	}

	public int getVelocityX() {
		return velocityX;
	}

	public void setVelocityX(int velocityX) {
		this.velocityX = velocityX;
	}

	public int getVelocityY() {
		return velocityY;
	}

	public void setVelocityY(int velocityY) {
		this.velocityY = velocityY;
	}

	public int getVelocityZ() {
		return velocityZ;
	}

	public void setVelocityZ(int velocityZ) {
		this.velocityZ = velocityZ;
	}

	public BatteryMode getBatteryMode() {
		return batteryMode;
	}

	public void setBatteryMode(BatteryMode batteryMode) {
		this.batteryMode = batteryMode;
	}

	public int getBatteryVoltage() {
		return batteryVoltage;
	}

	public void setBatteryVoltage(int batteryVoltage) {
		this.batteryVoltage = batteryVoltage;
	}
}
