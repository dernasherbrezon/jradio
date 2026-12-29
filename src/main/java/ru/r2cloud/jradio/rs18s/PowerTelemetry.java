package ru.r2cloud.jradio.rs18s;

import java.io.IOException;
import ru.r2cloud.jradio.util.LittleEndianDataInputStream;

public class PowerTelemetry {

	private int usb1;
	private int usb2;
	private int usb3;
	private int isb1;
	private int isb2;
	private int isb3;
	private int iab;
	private int ich1;
	private int ich2;
	private int ich3;
	private int ich4;
	private float temperatureBattery1;
	private float temperatureBattery2;
	private float temperatureBattery3;
	private float temperatureBattery4;
	private int flags1;
	private int flags2;
	private int flags3;
	private int reserved1;
	private int uab;
	private long telemetryCounter;
	private long time;
	private int resetCounter;
	private int flags;

	public PowerTelemetry() {
		// do nothing
	}

	/**
	 * @param standalone true for the PS_regular_telemetry message, which has
	 *                   temperatures in 0.01 units and signed battery voltage.
	 *                   False when embedded into general telemetry.
	 */
	public PowerTelemetry(LittleEndianDataInputStream dis, boolean standalone) throws IOException {
		float temperatureDivisor = standalone ? 100.0f : 1.0f;
		usb1 = dis.readUnsignedShort();
		usb2 = dis.readUnsignedShort();
		usb3 = dis.readUnsignedShort();
		isb1 = dis.readUnsignedShort();
		isb2 = dis.readUnsignedShort();
		isb3 = dis.readUnsignedShort();
		iab = dis.readShort();
		ich1 = dis.readUnsignedShort();
		ich2 = dis.readUnsignedShort();
		ich3 = dis.readUnsignedShort();
		ich4 = dis.readUnsignedShort();
		temperatureBattery1 = dis.readShort() / temperatureDivisor;
		temperatureBattery2 = dis.readShort() / temperatureDivisor;
		temperatureBattery3 = dis.readShort() / temperatureDivisor;
		temperatureBattery4 = dis.readShort() / temperatureDivisor;
		flags1 = dis.readUnsignedByte();
		flags2 = dis.readUnsignedByte();
		flags3 = dis.readUnsignedByte();
		reserved1 = dis.readUnsignedByte();
		uab = standalone ? dis.readShort() : dis.readUnsignedShort();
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

	public int getIch1() {
		return ich1;
	}

	public void setIch1(int ich1) {
		this.ich1 = ich1;
	}

	public int getIch2() {
		return ich2;
	}

	public void setIch2(int ich2) {
		this.ich2 = ich2;
	}

	public int getIch3() {
		return ich3;
	}

	public void setIch3(int ich3) {
		this.ich3 = ich3;
	}

	public int getIch4() {
		return ich4;
	}

	public void setIch4(int ich4) {
		this.ich4 = ich4;
	}

	public float getTemperatureBattery1() {
		return temperatureBattery1;
	}

	public void setTemperatureBattery1(float temperatureBattery1) {
		this.temperatureBattery1 = temperatureBattery1;
	}

	public float getTemperatureBattery2() {
		return temperatureBattery2;
	}

	public void setTemperatureBattery2(float temperatureBattery2) {
		this.temperatureBattery2 = temperatureBattery2;
	}

	public float getTemperatureBattery3() {
		return temperatureBattery3;
	}

	public void setTemperatureBattery3(float temperatureBattery3) {
		this.temperatureBattery3 = temperatureBattery3;
	}

	public float getTemperatureBattery4() {
		return temperatureBattery4;
	}

	public void setTemperatureBattery4(float temperatureBattery4) {
		this.temperatureBattery4 = temperatureBattery4;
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

	public int getUab() {
		return uab;
	}

	public void setUab(int uab) {
		this.uab = uab;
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
