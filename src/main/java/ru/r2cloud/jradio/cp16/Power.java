package ru.r2cloud.jradio.cp16;

import java.io.DataInputStream;
import java.io.IOException;

public class Power {

	private int atmelPwrCurr;
	private int atmelPwrVolt;
	private int bus3v3Curr;
	private int bus3v3Volt;
	private int payload3v3Curr;
	private int payload3v3Volt;
	private int payload5v0Curr;
	private int payload5v0Volt;
	private int rfAmpCurr;
	private int rfAmpVolt;

	public Power() {
		// do nothing
	}

	public Power(DataInputStream dis) throws IOException {
		atmelPwrCurr = dis.readUnsignedByte();
		atmelPwrVolt = dis.readUnsignedByte();
		bus3v3Curr = dis.readUnsignedByte();
		bus3v3Volt = dis.readUnsignedByte();
		payload3v3Curr = dis.readUnsignedByte();
		payload3v3Volt = dis.readUnsignedByte();
		payload5v0Curr = dis.readUnsignedByte();
		payload5v0Volt = dis.readUnsignedByte();
		rfAmpCurr = dis.readUnsignedByte();
		rfAmpVolt = dis.readUnsignedByte();
	}

	public int getAtmelPwrCurr() {
		return atmelPwrCurr;
	}

	public void setAtmelPwrCurr(int atmelPwrCurr) {
		this.atmelPwrCurr = atmelPwrCurr;
	}

	public int getAtmelPwrVolt() {
		return atmelPwrVolt;
	}

	public void setAtmelPwrVolt(int atmelPwrVolt) {
		this.atmelPwrVolt = atmelPwrVolt;
	}

	public int getBus3v3Curr() {
		return bus3v3Curr;
	}

	public void setBus3v3Curr(int bus3v3Curr) {
		this.bus3v3Curr = bus3v3Curr;
	}

	public int getBus3v3Volt() {
		return bus3v3Volt;
	}

	public void setBus3v3Volt(int bus3v3Volt) {
		this.bus3v3Volt = bus3v3Volt;
	}

	public int getPayload3v3Curr() {
		return payload3v3Curr;
	}

	public void setPayload3v3Curr(int payload3v3Curr) {
		this.payload3v3Curr = payload3v3Curr;
	}

	public int getPayload3v3Volt() {
		return payload3v3Volt;
	}

	public void setPayload3v3Volt(int payload3v3Volt) {
		this.payload3v3Volt = payload3v3Volt;
	}

	public int getPayload5v0Curr() {
		return payload5v0Curr;
	}

	public void setPayload5v0Curr(int payload5v0Curr) {
		this.payload5v0Curr = payload5v0Curr;
	}

	public int getPayload5v0Volt() {
		return payload5v0Volt;
	}

	public void setPayload5v0Volt(int payload5v0Volt) {
		this.payload5v0Volt = payload5v0Volt;
	}

	public int getRfAmpCurr() {
		return rfAmpCurr;
	}

	public void setRfAmpCurr(int rfAmpCurr) {
		this.rfAmpCurr = rfAmpCurr;
	}

	public int getRfAmpVolt() {
		return rfAmpVolt;
	}

	public void setRfAmpVolt(int rfAmpVolt) {
		this.rfAmpVolt = rfAmpVolt;
	}

}
