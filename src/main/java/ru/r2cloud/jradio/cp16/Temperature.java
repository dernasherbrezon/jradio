package ru.r2cloud.jradio.cp16;

import java.io.DataInputStream;
import java.io.IOException;

public class Temperature {

	private int daughterATemp;
	private int payload3v3Temp;
	private int rfAmpTemp;

	public Temperature() {
		// do nothing
	}

	public Temperature(DataInputStream dis) throws IOException {
		daughterATemp = dis.readUnsignedByte();
		payload3v3Temp = dis.readUnsignedByte();
		rfAmpTemp = dis.readUnsignedByte();
	}

	public int getDaughterATemp() {
		return daughterATemp;
	}

	public void setDaughterATemp(int daughterATemp) {
		this.daughterATemp = daughterATemp;
	}

	public int getPayload3v3Temp() {
		return payload3v3Temp;
	}

	public void setPayload3v3Temp(int payload3v3Temp) {
		this.payload3v3Temp = payload3v3Temp;
	}

	public int getRfAmpTemp() {
		return rfAmpTemp;
	}

	public void setRfAmpTemp(int rfAmpTemp) {
		this.rfAmpTemp = rfAmpTemp;
	}

}
