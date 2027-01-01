package ru.r2cloud.jradio.innosat16;

import java.io.IOException;

import ru.r2cloud.jradio.util.LittleEndianDataInputStream;

/**
 * Voltage is in mV, RSSI in dBm, temperature in degrees Celsius
 */
public class Innosat16Comm {

	private int type;
	private int vbusVoltage;
	private int bootCount;
	private byte rssi;
	private byte rssiMinimal;
	private int receivedValidPackets;
	private int receivedInvalidPackets;
	private int sentPackets;
	private Innosat16CommStatus status;
	private int mode;
	private byte ampTemperature;
	private int reserved1;
	private int reserved2;

	public Innosat16Comm() {
		// do nothing
	}

	public Innosat16Comm(LittleEndianDataInputStream dis) throws IOException {
		type = dis.readUnsignedByte();
		vbusVoltage = dis.readUnsignedShort();
		bootCount = dis.readUnsignedShort();
		rssi = dis.readByte();
		rssiMinimal = dis.readByte();
		receivedValidPackets = dis.readUnsignedByte();
		receivedInvalidPackets = dis.readUnsignedByte();
		sentPackets = dis.readUnsignedByte();
		status = Innosat16CommStatus.valuesOfBit(dis.readUnsignedByte());
		mode = dis.readUnsignedByte();
		ampTemperature = dis.readByte();
		reserved1 = dis.readUnsignedShort();
		reserved2 = dis.readUnsignedByte();
	}

	public int getType() {
		return type;
	}

	public void setType(int type) {
		this.type = type;
	}

	public int getVbusVoltage() {
		return vbusVoltage;
	}

	public void setVbusVoltage(int vbusVoltage) {
		this.vbusVoltage = vbusVoltage;
	}

	public int getBootCount() {
		return bootCount;
	}

	public void setBootCount(int bootCount) {
		this.bootCount = bootCount;
	}

	public byte getRssi() {
		return rssi;
	}

	public void setRssi(byte rssi) {
		this.rssi = rssi;
	}

	public byte getRssiMinimal() {
		return rssiMinimal;
	}

	public void setRssiMinimal(byte rssiMinimal) {
		this.rssiMinimal = rssiMinimal;
	}

	public int getReceivedValidPackets() {
		return receivedValidPackets;
	}

	public void setReceivedValidPackets(int receivedValidPackets) {
		this.receivedValidPackets = receivedValidPackets;
	}

	public int getReceivedInvalidPackets() {
		return receivedInvalidPackets;
	}

	public void setReceivedInvalidPackets(int receivedInvalidPackets) {
		this.receivedInvalidPackets = receivedInvalidPackets;
	}

	public int getSentPackets() {
		return sentPackets;
	}

	public void setSentPackets(int sentPackets) {
		this.sentPackets = sentPackets;
	}

	public Innosat16CommStatus getStatus() {
		return status;
	}

	public void setStatus(Innosat16CommStatus status) {
		this.status = status;
	}

	public int getMode() {
		return mode;
	}

	public void setMode(int mode) {
		this.mode = mode;
	}

	public byte getAmpTemperature() {
		return ampTemperature;
	}

	public void setAmpTemperature(byte ampTemperature) {
		this.ampTemperature = ampTemperature;
	}

	public int getReserved1() {
		return reserved1;
	}

	public void setReserved1(int reserved1) {
		this.reserved1 = reserved1;
	}

	public int getReserved2() {
		return reserved2;
	}

	public void setReserved2(int reserved2) {
		this.reserved2 = reserved2;
	}

}
