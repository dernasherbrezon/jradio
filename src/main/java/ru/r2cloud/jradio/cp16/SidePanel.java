package ru.r2cloud.jradio.cp16;

import java.io.DataInputStream;
import java.io.IOException;

public class SidePanel {

	// solar3Volt and solar3Curr are incorrectly populated for -Y panel and should be ignored
	private int solar1Volt;
	private int solar1Curr;
	private int solar2Volt;
	private int solar2Curr;
	private int solar3Volt;
	private int solar3Curr;
	private int sideTemp;

	public SidePanel() {
		// do nothing
	}

	public SidePanel(DataInputStream dis) throws IOException {
		solar1Volt = dis.readUnsignedByte();
		solar1Curr = dis.readByte();
		solar2Volt = dis.readUnsignedByte();
		solar2Curr = dis.readByte();
		solar3Volt = dis.readUnsignedByte();
		solar3Curr = dis.readByte();
		sideTemp = dis.readUnsignedByte();
	}

	public int getSolar1Volt() {
		return solar1Volt;
	}

	public void setSolar1Volt(int solar1Volt) {
		this.solar1Volt = solar1Volt;
	}

	public int getSolar1Curr() {
		return solar1Curr;
	}

	public void setSolar1Curr(int solar1Curr) {
		this.solar1Curr = solar1Curr;
	}

	public int getSolar2Volt() {
		return solar2Volt;
	}

	public void setSolar2Volt(int solar2Volt) {
		this.solar2Volt = solar2Volt;
	}

	public int getSolar2Curr() {
		return solar2Curr;
	}

	public void setSolar2Curr(int solar2Curr) {
		this.solar2Curr = solar2Curr;
	}

	public int getSolar3Volt() {
		return solar3Volt;
	}

	public void setSolar3Volt(int solar3Volt) {
		this.solar3Volt = solar3Volt;
	}

	public int getSolar3Curr() {
		return solar3Curr;
	}

	public void setSolar3Curr(int solar3Curr) {
		this.solar3Curr = solar3Curr;
	}

	public int getSideTemp() {
		return sideTemp;
	}

	public void setSideTemp(int sideTemp) {
		this.sideTemp = sideTemp;
	}

}
