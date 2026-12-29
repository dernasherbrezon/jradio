package ru.r2cloud.jradio.rs18s;

import java.io.IOException;
import ru.r2cloud.jradio.util.LittleEndianDataInputStream;

public class UhfBeacon {

	private int temperatureAmplifier;
	private int temperatureUhf;
	private int rssiRx;
	private int rssiIdle;
	private int pf;
	private int pb;
	private int resetCounter;
	private int flags;
	private long time;
	private long uptime;
	private long rxBitrate;
	private int current;
	private int voltage;
	private int numActiveSchedules;
	private boolean backupScheduleActive;
	private boolean resetDuringSchedule;

	public UhfBeacon() {
		// do nothing
	}

	public UhfBeacon(LittleEndianDataInputStream dis) throws IOException {
		temperatureAmplifier = dis.readByte();
		temperatureUhf = dis.readByte();
		rssiRx = dis.readUnsignedByte();
		rssiIdle = dis.readUnsignedByte();
		pf = dis.readByte();
		pb = dis.readByte();
		resetCounter = dis.readUnsignedByte();
		flags = dis.readUnsignedByte();
		time = dis.readUnsignedInt();
		uptime = dis.readUnsignedInt();
		rxBitrate = dis.readUnsignedInt();
		current = dis.readUnsignedShort();
		voltage = dis.readShort();
		int schedule = dis.readUnsignedByte();
		numActiveSchedules = schedule & 0x1f;
		backupScheduleActive = (schedule & 0x40) != 0;
		resetDuringSchedule = (schedule & 0x20) != 0;
	}

	public int getTemperatureAmplifier() {
		return temperatureAmplifier;
	}

	public void setTemperatureAmplifier(int temperatureAmplifier) {
		this.temperatureAmplifier = temperatureAmplifier;
	}

	public int getTemperatureUhf() {
		return temperatureUhf;
	}

	public void setTemperatureUhf(int temperatureUhf) {
		this.temperatureUhf = temperatureUhf;
	}

	public int getRssiRx() {
		return rssiRx;
	}

	public void setRssiRx(int rssiRx) {
		this.rssiRx = rssiRx;
	}

	public int getRssiIdle() {
		return rssiIdle;
	}

	public void setRssiIdle(int rssiIdle) {
		this.rssiIdle = rssiIdle;
	}

	public int getPf() {
		return pf;
	}

	public void setPf(int pf) {
		this.pf = pf;
	}

	public int getPb() {
		return pb;
	}

	public void setPb(int pb) {
		this.pb = pb;
	}

	public int getResetCounter() {
		return resetCounter;
	}

	public void setResetCounter(int resetCounter) {
		this.resetCounter = resetCounter;
	}

	public int getFlags() {
		return flags;
	}

	public void setFlags(int flags) {
		this.flags = flags;
	}

	public long getTime() {
		return time;
	}

	public void setTime(long time) {
		this.time = time;
	}

	public long getUptime() {
		return uptime;
	}

	public void setUptime(long uptime) {
		this.uptime = uptime;
	}

	public long getRxBitrate() {
		return rxBitrate;
	}

	public void setRxBitrate(long rxBitrate) {
		this.rxBitrate = rxBitrate;
	}

	public int getCurrent() {
		return current;
	}

	public void setCurrent(int current) {
		this.current = current;
	}

	public int getVoltage() {
		return voltage;
	}

	public void setVoltage(int voltage) {
		this.voltage = voltage;
	}

	public int getNumActiveSchedules() {
		return numActiveSchedules;
	}

	public void setNumActiveSchedules(int numActiveSchedules) {
		this.numActiveSchedules = numActiveSchedules;
	}

	public boolean isBackupScheduleActive() {
		return backupScheduleActive;
	}

	public void setBackupScheduleActive(boolean backupScheduleActive) {
		this.backupScheduleActive = backupScheduleActive;
	}

	public boolean isResetDuringSchedule() {
		return resetDuringSchedule;
	}

	public void setResetDuringSchedule(boolean resetDuringSchedule) {
		this.resetDuringSchedule = resetDuringSchedule;
	}

}
