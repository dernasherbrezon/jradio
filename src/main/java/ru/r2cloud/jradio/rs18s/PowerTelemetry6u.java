package ru.r2cloud.jradio.rs18s;

import java.io.IOException;
import ru.r2cloud.jradio.util.LittleEndianDataInputStream;

public class PowerTelemetry6u {

	private int usb1;
	private int usb2;
	private int usb3;
	private int isb1;
	private int isb2;
	private int isb3;
	private int iab;
	private int uab;
	private int uab1;
	private int uab2;
	private int temperatureBattery1;
	private int temperatureBattery2;
	private int capacity;
	private boolean[] channelStatus;
	private int flags1;
	private int flags2;
	private int flags3;
	private int reserved1;
	private long telemetryCounter;
	private long time;
	private int resetCounter;
	private int flags;

	public PowerTelemetry6u() {
		// do nothing
	}

	public PowerTelemetry6u(LittleEndianDataInputStream dis) throws IOException {
		usb1 = dis.readUnsignedShort();
		usb2 = dis.readUnsignedShort();
		usb3 = dis.readUnsignedShort();
		isb1 = dis.readUnsignedShort();
		isb2 = dis.readUnsignedShort();
		isb3 = dis.readUnsignedShort();
		iab = dis.readShort();
		uab = dis.readUnsignedShort();
		uab1 = dis.readUnsignedShort();
		uab2 = dis.readUnsignedShort();
		temperatureBattery1 = dis.readShort();
		temperatureBattery2 = dis.readShort();
		capacity = dis.readUnsignedByte();
		channelStatus = new boolean[30];
		int status = Integer.reverseBytes(dis.readInt());
		for (int i = 0; i < channelStatus.length; i++) {
		 channelStatus[i] = (status & (0x80000000 >>> i)) != 0;
		}
		flags1 = dis.readUnsignedByte();
		flags2 = dis.readUnsignedByte();
		flags3 = dis.readUnsignedByte();
		reserved1 = dis.readUnsignedByte();
		telemetryCounter = dis.readUnsignedInt();
		time = dis.readUnsignedInt();
		resetCounter = dis.readUnsignedByte();
		flags = dis.readUnsignedByte();
	}

	public int getUsb1() {
		return usb1;
	}

	public void setUsb1(int usb1) {
		this.usb1 = usb1;
	}

	public int getUsb2() {
		return usb2;
	}

	public void setUsb2(int usb2) {
		this.usb2 = usb2;
	}

	public int getUsb3() {
		return usb3;
	}

	public void setUsb3(int usb3) {
		this.usb3 = usb3;
	}

	public int getIsb1() {
		return isb1;
	}

	public void setIsb1(int isb1) {
		this.isb1 = isb1;
	}

	public int getIsb2() {
		return isb2;
	}

	public void setIsb2(int isb2) {
		this.isb2 = isb2;
	}

	public int getIsb3() {
		return isb3;
	}

	public void setIsb3(int isb3) {
		this.isb3 = isb3;
	}

	public int getIab() {
		return iab;
	}

	public void setIab(int iab) {
		this.iab = iab;
	}

	public int getUab() {
		return uab;
	}

	public void setUab(int uab) {
		this.uab = uab;
	}

	public int getUab1() {
		return uab1;
	}

	public void setUab1(int uab1) {
		this.uab1 = uab1;
	}

	public int getUab2() {
		return uab2;
	}

	public void setUab2(int uab2) {
		this.uab2 = uab2;
	}

	public int getTemperatureBattery1() {
		return temperatureBattery1;
	}

	public void setTemperatureBattery1(int temperatureBattery1) {
		this.temperatureBattery1 = temperatureBattery1;
	}

	public int getTemperatureBattery2() {
		return temperatureBattery2;
	}

	public void setTemperatureBattery2(int temperatureBattery2) {
		this.temperatureBattery2 = temperatureBattery2;
	}

	public int getCapacity() {
		return capacity;
	}

	public void setCapacity(int capacity) {
		this.capacity = capacity;
	}

	public boolean[] getChannelStatus() {
		return channelStatus;
	}

	public void setChannelStatus(boolean[] channelStatus) {
		this.channelStatus = channelStatus;
	}

	public int getFlags1() {
		return flags1;
	}

	public void setFlags1(int flags1) {
		this.flags1 = flags1;
	}

	public int getFlags2() {
		return flags2;
	}

	public void setFlags2(int flags2) {
		this.flags2 = flags2;
	}

	public int getFlags3() {
		return flags3;
	}

	public void setFlags3(int flags3) {
		this.flags3 = flags3;
	}

	public int getReserved1() {
		return reserved1;
	}

	public void setReserved1(int reserved1) {
		this.reserved1 = reserved1;
	}

	public long getTelemetryCounter() {
		return telemetryCounter;
	}

	public void setTelemetryCounter(long telemetryCounter) {
		this.telemetryCounter = telemetryCounter;
	}

	public long getTime() {
		return time;
	}

	public void setTime(long time) {
		this.time = time;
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

}
