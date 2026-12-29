package ru.r2cloud.jradio.rs18s;

import java.io.IOException;
import ru.r2cloud.jradio.util.LittleEndianDataInputStream;

public class GeneralTelemetry {

	private PowerTelemetry power;
	private int temperatureAmplifier;
	private int temperatureUhf;
	private int rssiRx;
	private int pf;
	private int pb;
	private int resetCounter;
	private int flags;
	private long time;
	private long uptime;
	private int current;
	private int voltage;

	public GeneralTelemetry() {
		// do nothing
	}

	public GeneralTelemetry(LittleEndianDataInputStream dis) throws IOException {
		power = new PowerTelemetry(dis, false);
		temperatureAmplifier = dis.readUnsignedByte();
		temperatureUhf = dis.readUnsignedByte();
		rssiRx = dis.getBigEndianDataInputStream().readShort();
		pf = dis.readUnsignedByte();
		pb = dis.readUnsignedByte();
		resetCounter = dis.readUnsignedByte();
		flags = dis.readUnsignedByte();
		time = dis.readUnsignedInt();
		uptime = dis.readUnsignedInt();
		current = dis.readUnsignedShort();
		voltage = dis.readUnsignedShort();
	}

	public PowerTelemetry getPower() {
		return power;
	}

	public void setPower(PowerTelemetry power) {
		this.power = power;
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

}
