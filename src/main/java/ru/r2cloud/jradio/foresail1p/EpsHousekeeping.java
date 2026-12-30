package ru.r2cloud.jradio.foresail1p;

import java.io.DataInputStream;
import java.io.IOException;

import ru.r2cloud.jradio.util.LittleEndianDataInputStream;
import ru.r2cloud.jradio.util.StreamUtils;

public class EpsHousekeeping {

	private long timestamp;
	private long pcduUptime;
	private int pcduBootCount;
	private int bbBootCount;
	private int aprBootCount;
	private int pdmExpected;
	private int pdmFaulted;
	private int paddingByte;
	private int epsSubsystemState;
	private int heaterPwmOnTime;
	private short currentAprX;
	private short currentAprY;
	private short voltageAprX;
	private short voltageAprY;
	private short currentAprXAtMpp;
	private short voltageAprXAtMpp;
	private short currentAprYAtMpp;
	private short voltageAprYAtMpp;
	private short voltageBattery;
	private short voltageBatteryLower;
	private short voltagePayloads;
	private short voltageObcAdcs;
	private short voltageUhf;
	private short temperatureMcuPcdu;
	private short temperatureMcuBb;
	private short temperatureMcuApr;
	private short temperatureBattery;
	private short temperatureSpXMinus;
	private short temperatureSpXPlus;
	private short temperatureSpYMinus;
	private short temperatureSpYPlus;
	private short currentBattery;
	private short currentBatteryMin;
	private short currentBatteryMax;
	private short currentPateBatt;
	private short currentPbBatt;
	private short currentPb3v6;
	private short currentCam3v6;
	private short currentMag3v6;
	private short currentObc3v6;
	private short currentUhf3v6;
	private short currentAdcs3v6;
	private short currentMinPate;
	private short currentMinPbBatt;
	private short currentMinPb3v6;
	private short currentMinCam3v6;
	private short currentMinMag3v6;
	private short currentMinObc3v6;
	private short currentMinUhf3v6;
	private short currentMinAdcs3v6;
	private short currentMaxPate;
	private short currentMaxPbBatt;
	private short currentMaxPb3v6;
	private short currentMaxCam3v6;
	private short currentMaxMag3v6;
	private short currentMaxObc3v6;
	private short currentMaxUhf3v6;
	private short currentMaxAdcs3v6;

	public EpsHousekeeping() {
		// do nothing
	}

	public EpsHousekeeping(DataInputStream dis) throws IOException {
		// timestamp is big endian, everything else is little endian
		timestamp = StreamUtils.readUnsignedInt(dis);
		LittleEndianDataInputStream ldis = new LittleEndianDataInputStream(dis);
		pcduUptime = ldis.readUnsignedInt();
		pcduBootCount = ldis.readUnsignedByte();
		bbBootCount = ldis.readUnsignedByte();
		aprBootCount = ldis.readUnsignedByte();
		pdmExpected = ldis.readUnsignedByte();
		pdmFaulted = ldis.readUnsignedByte();
		paddingByte = ldis.readUnsignedByte();
		epsSubsystemState = ldis.readUnsignedShort();
		heaterPwmOnTime = ldis.readUnsignedShort();
		currentAprX = ldis.readShort();
		currentAprY = ldis.readShort();
		voltageAprX = ldis.readShort();
		voltageAprY = ldis.readShort();
		currentAprXAtMpp = ldis.readShort();
		voltageAprXAtMpp = ldis.readShort();
		currentAprYAtMpp = ldis.readShort();
		voltageAprYAtMpp = ldis.readShort();
		voltageBattery = ldis.readShort();
		voltageBatteryLower = ldis.readShort();
		voltagePayloads = ldis.readShort();
		voltageObcAdcs = ldis.readShort();
		voltageUhf = ldis.readShort();
		temperatureMcuPcdu = ldis.readShort();
		temperatureMcuBb = ldis.readShort();
		temperatureMcuApr = ldis.readShort();
		temperatureBattery = ldis.readShort();
		temperatureSpXMinus = ldis.readShort();
		temperatureSpXPlus = ldis.readShort();
		temperatureSpYMinus = ldis.readShort();
		temperatureSpYPlus = ldis.readShort();
		currentBattery = ldis.readShort();
		currentBatteryMin = ldis.readShort();
		currentBatteryMax = ldis.readShort();
		currentPateBatt = ldis.readShort();
		currentPbBatt = ldis.readShort();
		currentPb3v6 = ldis.readShort();
		currentCam3v6 = ldis.readShort();
		currentMag3v6 = ldis.readShort();
		currentObc3v6 = ldis.readShort();
		currentUhf3v6 = ldis.readShort();
		currentAdcs3v6 = ldis.readShort();
		currentMinPate = ldis.readShort();
		currentMinPbBatt = ldis.readShort();
		currentMinPb3v6 = ldis.readShort();
		currentMinCam3v6 = ldis.readShort();
		currentMinMag3v6 = ldis.readShort();
		currentMinObc3v6 = ldis.readShort();
		currentMinUhf3v6 = ldis.readShort();
		currentMinAdcs3v6 = ldis.readShort();
		currentMaxPate = ldis.readShort();
		currentMaxPbBatt = ldis.readShort();
		currentMaxPb3v6 = ldis.readShort();
		currentMaxCam3v6 = ldis.readShort();
		currentMaxMag3v6 = ldis.readShort();
		currentMaxObc3v6 = ldis.readShort();
		currentMaxUhf3v6 = ldis.readShort();
		currentMaxAdcs3v6 = ldis.readShort();
	}

	public long getTimestamp() {
		return timestamp;
	}

	public void setTimestamp(long timestamp) {
		this.timestamp = timestamp;
	}

	public long getPcduUptime() {
		return pcduUptime;
	}

	public void setPcduUptime(long pcduUptime) {
		this.pcduUptime = pcduUptime;
	}

	public int getPcduBootCount() {
		return pcduBootCount;
	}

	public void setPcduBootCount(int pcduBootCount) {
		this.pcduBootCount = pcduBootCount;
	}

	public int getBbBootCount() {
		return bbBootCount;
	}

	public void setBbBootCount(int bbBootCount) {
		this.bbBootCount = bbBootCount;
	}

	public int getAprBootCount() {
		return aprBootCount;
	}

	public void setAprBootCount(int aprBootCount) {
		this.aprBootCount = aprBootCount;
	}

	public int getPdmExpected() {
		return pdmExpected;
	}

	public void setPdmExpected(int pdmExpected) {
		this.pdmExpected = pdmExpected;
	}

	public int getPdmFaulted() {
		return pdmFaulted;
	}

	public void setPdmFaulted(int pdmFaulted) {
		this.pdmFaulted = pdmFaulted;
	}

	public int getPaddingByte() {
		return paddingByte;
	}

	public void setPaddingByte(int paddingByte) {
		this.paddingByte = paddingByte;
	}

	public int getEpsSubsystemState() {
		return epsSubsystemState;
	}

	public void setEpsSubsystemState(int epsSubsystemState) {
		this.epsSubsystemState = epsSubsystemState;
	}

	public int getHeaterPwmOnTime() {
		return heaterPwmOnTime;
	}

	public void setHeaterPwmOnTime(int heaterPwmOnTime) {
		this.heaterPwmOnTime = heaterPwmOnTime;
	}

	public short getCurrentAprX() {
		return currentAprX;
	}

	public void setCurrentAprX(short currentAprX) {
		this.currentAprX = currentAprX;
	}

	public short getCurrentAprY() {
		return currentAprY;
	}

	public void setCurrentAprY(short currentAprY) {
		this.currentAprY = currentAprY;
	}

	public short getVoltageAprX() {
		return voltageAprX;
	}

	public void setVoltageAprX(short voltageAprX) {
		this.voltageAprX = voltageAprX;
	}

	public short getVoltageAprY() {
		return voltageAprY;
	}

	public void setVoltageAprY(short voltageAprY) {
		this.voltageAprY = voltageAprY;
	}

	public short getCurrentAprXAtMpp() {
		return currentAprXAtMpp;
	}

	public void setCurrentAprXAtMpp(short currentAprXAtMpp) {
		this.currentAprXAtMpp = currentAprXAtMpp;
	}

	public short getVoltageAprXAtMpp() {
		return voltageAprXAtMpp;
	}

	public void setVoltageAprXAtMpp(short voltageAprXAtMpp) {
		this.voltageAprXAtMpp = voltageAprXAtMpp;
	}

	public short getCurrentAprYAtMpp() {
		return currentAprYAtMpp;
	}

	public void setCurrentAprYAtMpp(short currentAprYAtMpp) {
		this.currentAprYAtMpp = currentAprYAtMpp;
	}

	public short getVoltageAprYAtMpp() {
		return voltageAprYAtMpp;
	}

	public void setVoltageAprYAtMpp(short voltageAprYAtMpp) {
		this.voltageAprYAtMpp = voltageAprYAtMpp;
	}

	public short getVoltageBattery() {
		return voltageBattery;
	}

	public void setVoltageBattery(short voltageBattery) {
		this.voltageBattery = voltageBattery;
	}

	public short getVoltageBatteryLower() {
		return voltageBatteryLower;
	}

	public void setVoltageBatteryLower(short voltageBatteryLower) {
		this.voltageBatteryLower = voltageBatteryLower;
	}

	public short getVoltagePayloads() {
		return voltagePayloads;
	}

	public void setVoltagePayloads(short voltagePayloads) {
		this.voltagePayloads = voltagePayloads;
	}

	public short getVoltageObcAdcs() {
		return voltageObcAdcs;
	}

	public void setVoltageObcAdcs(short voltageObcAdcs) {
		this.voltageObcAdcs = voltageObcAdcs;
	}

	public short getVoltageUhf() {
		return voltageUhf;
	}

	public void setVoltageUhf(short voltageUhf) {
		this.voltageUhf = voltageUhf;
	}

	public short getTemperatureMcuPcdu() {
		return temperatureMcuPcdu;
	}

	public void setTemperatureMcuPcdu(short temperatureMcuPcdu) {
		this.temperatureMcuPcdu = temperatureMcuPcdu;
	}

	public short getTemperatureMcuBb() {
		return temperatureMcuBb;
	}

	public void setTemperatureMcuBb(short temperatureMcuBb) {
		this.temperatureMcuBb = temperatureMcuBb;
	}

	public short getTemperatureMcuApr() {
		return temperatureMcuApr;
	}

	public void setTemperatureMcuApr(short temperatureMcuApr) {
		this.temperatureMcuApr = temperatureMcuApr;
	}

	public short getTemperatureBattery() {
		return temperatureBattery;
	}

	public void setTemperatureBattery(short temperatureBattery) {
		this.temperatureBattery = temperatureBattery;
	}

	public short getTemperatureSpXMinus() {
		return temperatureSpXMinus;
	}

	public void setTemperatureSpXMinus(short temperatureSpXMinus) {
		this.temperatureSpXMinus = temperatureSpXMinus;
	}

	public short getTemperatureSpXPlus() {
		return temperatureSpXPlus;
	}

	public void setTemperatureSpXPlus(short temperatureSpXPlus) {
		this.temperatureSpXPlus = temperatureSpXPlus;
	}

	public short getTemperatureSpYMinus() {
		return temperatureSpYMinus;
	}

	public void setTemperatureSpYMinus(short temperatureSpYMinus) {
		this.temperatureSpYMinus = temperatureSpYMinus;
	}

	public short getTemperatureSpYPlus() {
		return temperatureSpYPlus;
	}

	public void setTemperatureSpYPlus(short temperatureSpYPlus) {
		this.temperatureSpYPlus = temperatureSpYPlus;
	}

	public short getCurrentBattery() {
		return currentBattery;
	}

	public void setCurrentBattery(short currentBattery) {
		this.currentBattery = currentBattery;
	}

	public short getCurrentBatteryMin() {
		return currentBatteryMin;
	}

	public void setCurrentBatteryMin(short currentBatteryMin) {
		this.currentBatteryMin = currentBatteryMin;
	}

	public short getCurrentBatteryMax() {
		return currentBatteryMax;
	}

	public void setCurrentBatteryMax(short currentBatteryMax) {
		this.currentBatteryMax = currentBatteryMax;
	}

	public short getCurrentPateBatt() {
		return currentPateBatt;
	}

	public void setCurrentPateBatt(short currentPateBatt) {
		this.currentPateBatt = currentPateBatt;
	}

	public short getCurrentPbBatt() {
		return currentPbBatt;
	}

	public void setCurrentPbBatt(short currentPbBatt) {
		this.currentPbBatt = currentPbBatt;
	}

	public short getCurrentPb3v6() {
		return currentPb3v6;
	}

	public void setCurrentPb3v6(short currentPb3v6) {
		this.currentPb3v6 = currentPb3v6;
	}

	public short getCurrentCam3v6() {
		return currentCam3v6;
	}

	public void setCurrentCam3v6(short currentCam3v6) {
		this.currentCam3v6 = currentCam3v6;
	}

	public short getCurrentMag3v6() {
		return currentMag3v6;
	}

	public void setCurrentMag3v6(short currentMag3v6) {
		this.currentMag3v6 = currentMag3v6;
	}

	public short getCurrentObc3v6() {
		return currentObc3v6;
	}

	public void setCurrentObc3v6(short currentObc3v6) {
		this.currentObc3v6 = currentObc3v6;
	}

	public short getCurrentUhf3v6() {
		return currentUhf3v6;
	}

	public void setCurrentUhf3v6(short currentUhf3v6) {
		this.currentUhf3v6 = currentUhf3v6;
	}

	public short getCurrentAdcs3v6() {
		return currentAdcs3v6;
	}

	public void setCurrentAdcs3v6(short currentAdcs3v6) {
		this.currentAdcs3v6 = currentAdcs3v6;
	}

	public short getCurrentMinPate() {
		return currentMinPate;
	}

	public void setCurrentMinPate(short currentMinPate) {
		this.currentMinPate = currentMinPate;
	}

	public short getCurrentMinPbBatt() {
		return currentMinPbBatt;
	}

	public void setCurrentMinPbBatt(short currentMinPbBatt) {
		this.currentMinPbBatt = currentMinPbBatt;
	}

	public short getCurrentMinPb3v6() {
		return currentMinPb3v6;
	}

	public void setCurrentMinPb3v6(short currentMinPb3v6) {
		this.currentMinPb3v6 = currentMinPb3v6;
	}

	public short getCurrentMinCam3v6() {
		return currentMinCam3v6;
	}

	public void setCurrentMinCam3v6(short currentMinCam3v6) {
		this.currentMinCam3v6 = currentMinCam3v6;
	}

	public short getCurrentMinMag3v6() {
		return currentMinMag3v6;
	}

	public void setCurrentMinMag3v6(short currentMinMag3v6) {
		this.currentMinMag3v6 = currentMinMag3v6;
	}

	public short getCurrentMinObc3v6() {
		return currentMinObc3v6;
	}

	public void setCurrentMinObc3v6(short currentMinObc3v6) {
		this.currentMinObc3v6 = currentMinObc3v6;
	}

	public short getCurrentMinUhf3v6() {
		return currentMinUhf3v6;
	}

	public void setCurrentMinUhf3v6(short currentMinUhf3v6) {
		this.currentMinUhf3v6 = currentMinUhf3v6;
	}

	public short getCurrentMinAdcs3v6() {
		return currentMinAdcs3v6;
	}

	public void setCurrentMinAdcs3v6(short currentMinAdcs3v6) {
		this.currentMinAdcs3v6 = currentMinAdcs3v6;
	}

	public short getCurrentMaxPate() {
		return currentMaxPate;
	}

	public void setCurrentMaxPate(short currentMaxPate) {
		this.currentMaxPate = currentMaxPate;
	}

	public short getCurrentMaxPbBatt() {
		return currentMaxPbBatt;
	}

	public void setCurrentMaxPbBatt(short currentMaxPbBatt) {
		this.currentMaxPbBatt = currentMaxPbBatt;
	}

	public short getCurrentMaxPb3v6() {
		return currentMaxPb3v6;
	}

	public void setCurrentMaxPb3v6(short currentMaxPb3v6) {
		this.currentMaxPb3v6 = currentMaxPb3v6;
	}

	public short getCurrentMaxCam3v6() {
		return currentMaxCam3v6;
	}

	public void setCurrentMaxCam3v6(short currentMaxCam3v6) {
		this.currentMaxCam3v6 = currentMaxCam3v6;
	}

	public short getCurrentMaxMag3v6() {
		return currentMaxMag3v6;
	}

	public void setCurrentMaxMag3v6(short currentMaxMag3v6) {
		this.currentMaxMag3v6 = currentMaxMag3v6;
	}

	public short getCurrentMaxObc3v6() {
		return currentMaxObc3v6;
	}

	public void setCurrentMaxObc3v6(short currentMaxObc3v6) {
		this.currentMaxObc3v6 = currentMaxObc3v6;
	}

	public short getCurrentMaxUhf3v6() {
		return currentMaxUhf3v6;
	}

	public void setCurrentMaxUhf3v6(short currentMaxUhf3v6) {
		this.currentMaxUhf3v6 = currentMaxUhf3v6;
	}

	public short getCurrentMaxAdcs3v6() {
		return currentMaxAdcs3v6;
	}

	public void setCurrentMaxAdcs3v6(short currentMaxAdcs3v6) {
		this.currentMaxAdcs3v6 = currentMaxAdcs3v6;
	}

}
