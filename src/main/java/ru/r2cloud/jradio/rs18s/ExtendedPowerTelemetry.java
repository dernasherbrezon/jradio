package ru.r2cloud.jradio.rs18s;

import java.io.IOException;

import ru.r2cloud.jradio.util.LittleEndianDataInputStream;

public class ExtendedPowerTelemetry {

	private int chargeLimit;
	private int temperatureMin;
	private int temperatureMax;
	private int batteryVoltage;
	private int batteryTime;
	private int currentLimit1;
	private int currentLimit2;
	private int currentLimit3;
	private int currentLimit4;
	private int pssDeviceAddress;
	private int sourceAddress;
	private int telemetryPeriod;
	private int extendedTelemetryPeriod;
	private int recordId;
	private int startDelay;
	private int softwareVersion;
	private int deployStartTimer;
	private int deployStopTimer;
	private int deployMode;

	public ExtendedPowerTelemetry() {
		// do nothing
	}

	public ExtendedPowerTelemetry(LittleEndianDataInputStream dis) throws IOException {
		chargeLimit = dis.readShort();
		temperatureMin = dis.readShort();
		temperatureMax = dis.readShort();
		batteryVoltage = dis.readUnsignedShort();
		batteryTime = dis.readUnsignedShort();
		currentLimit1 = dis.readUnsignedShort();
		currentLimit2 = dis.readShort();
		currentLimit3 = dis.readUnsignedShort();
		currentLimit4 = dis.readUnsignedShort();
		pssDeviceAddress = dis.readUnsignedShort();
		sourceAddress = dis.readUnsignedShort();
		telemetryPeriod = dis.readShort();
		extendedTelemetryPeriod = dis.readShort();
		recordId = dis.readInt();
		startDelay = dis.readShort();
		softwareVersion = dis.readUnsignedShort();
		deployStartTimer = dis.readUnsignedShort();
		deployStopTimer = dis.readUnsignedByte();
		deployMode = dis.readUnsignedByte();
	}

	public int getChargeLimit() {
		return chargeLimit;
	}

	public void setChargeLimit(int chargeLimit) {
		this.chargeLimit = chargeLimit;
	}

	public int getTemperatureMin() {
		return temperatureMin;
	}

	public void setTemperatureMin(int temperatureMin) {
		this.temperatureMin = temperatureMin;
	}

	public int getTemperatureMax() {
		return temperatureMax;
	}

	public void setTemperatureMax(int temperatureMax) {
		this.temperatureMax = temperatureMax;
	}

	public int getBatteryVoltage() {
		return batteryVoltage;
	}

	public void setBatteryVoltage(int batteryVoltage) {
		this.batteryVoltage = batteryVoltage;
	}

	public int getBatteryTime() {
		return batteryTime;
	}

	public void setBatteryTime(int batteryTime) {
		this.batteryTime = batteryTime;
	}

	public int getCurrentLimit1() {
		return currentLimit1;
	}

	public void setCurrentLimit1(int currentLimit1) {
		this.currentLimit1 = currentLimit1;
	}

	public int getCurrentLimit2() {
		return currentLimit2;
	}

	public void setCurrentLimit2(int currentLimit2) {
		this.currentLimit2 = currentLimit2;
	}

	public int getCurrentLimit3() {
		return currentLimit3;
	}

	public void setCurrentLimit3(int currentLimit3) {
		this.currentLimit3 = currentLimit3;
	}

	public int getCurrentLimit4() {
		return currentLimit4;
	}

	public void setCurrentLimit4(int currentLimit4) {
		this.currentLimit4 = currentLimit4;
	}

	public int getPssDeviceAddress() {
		return pssDeviceAddress;
	}

	public void setPssDeviceAddress(int pssDeviceAddress) {
		this.pssDeviceAddress = pssDeviceAddress;
	}

	public int getSourceAddress() {
		return sourceAddress;
	}

	public void setSourceAddress(int sourceAddress) {
		this.sourceAddress = sourceAddress;
	}

	public int getTelemetryPeriod() {
		return telemetryPeriod;
	}

	public void setTelemetryPeriod(int telemetryPeriod) {
		this.telemetryPeriod = telemetryPeriod;
	}

	public int getExtendedTelemetryPeriod() {
		return extendedTelemetryPeriod;
	}

	public void setExtendedTelemetryPeriod(int extendedTelemetryPeriod) {
		this.extendedTelemetryPeriod = extendedTelemetryPeriod;
	}

	public int getRecordId() {
		return recordId;
	}

	public void setRecordId(int recordId) {
		this.recordId = recordId;
	}

	public int getStartDelay() {
		return startDelay;
	}

	public void setStartDelay(int startDelay) {
		this.startDelay = startDelay;
	}

	public int getSoftwareVersion() {
		return softwareVersion;
	}

	public void setSoftwareVersion(int softwareVersion) {
		this.softwareVersion = softwareVersion;
	}

	public int getDeployStartTimer() {
		return deployStartTimer;
	}

	public void setDeployStartTimer(int deployStartTimer) {
		this.deployStartTimer = deployStartTimer;
	}

	public int getDeployStopTimer() {
		return deployStopTimer;
	}

	public void setDeployStopTimer(int deployStopTimer) {
		this.deployStopTimer = deployStopTimer;
	}

	public int getDeployMode() {
		return deployMode;
	}

	public void setDeployMode(int deployMode) {
		this.deployMode = deployMode;
	}

}
