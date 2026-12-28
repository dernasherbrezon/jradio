package ru.r2cloud.jradio.cp16;

import java.io.DataInputStream;
import java.io.IOException;

public class Carp {

	private int carpB3v3Volt;
	private int carpB3v3Curr;
	private int carpB1v8Volt;
	private int carpB1v8Curr;
	private int carpBEventCount;
	private int carpBLatchCount;
	private int pibTempIntern;
	private int pibTempExtern;

	public Carp() {
		// do nothing
	}

	public Carp(DataInputStream dis) throws IOException {
		carpB3v3Volt = dis.readUnsignedByte();
		carpB3v3Curr = dis.readUnsignedByte();
		carpB1v8Volt = dis.readUnsignedByte();
		carpB1v8Curr = dis.readUnsignedByte();
		carpBEventCount = dis.readUnsignedShort();
		carpBLatchCount = dis.readUnsignedShort();
		pibTempIntern = dis.readUnsignedByte();
		pibTempExtern = dis.readUnsignedByte();
	}

	public int getCarpB3v3Volt() {
		return carpB3v3Volt;
	}

	public void setCarpB3v3Volt(int carpB3v3Volt) {
		this.carpB3v3Volt = carpB3v3Volt;
	}

	public int getCarpB3v3Curr() {
		return carpB3v3Curr;
	}

	public void setCarpB3v3Curr(int carpB3v3Curr) {
		this.carpB3v3Curr = carpB3v3Curr;
	}

	public int getCarpB1v8Volt() {
		return carpB1v8Volt;
	}

	public void setCarpB1v8Volt(int carpB1v8Volt) {
		this.carpB1v8Volt = carpB1v8Volt;
	}

	public int getCarpB1v8Curr() {
		return carpB1v8Curr;
	}

	public void setCarpB1v8Curr(int carpB1v8Curr) {
		this.carpB1v8Curr = carpB1v8Curr;
	}

	public int getCarpBEventCount() {
		return carpBEventCount;
	}

	public void setCarpBEventCount(int carpBEventCount) {
		this.carpBEventCount = carpBEventCount;
	}

	public int getCarpBLatchCount() {
		return carpBLatchCount;
	}

	public void setCarpBLatchCount(int carpBLatchCount) {
		this.carpBLatchCount = carpBLatchCount;
	}

	public int getPibTempIntern() {
		return pibTempIntern;
	}

	public void setPibTempIntern(int pibTempIntern) {
		this.pibTempIntern = pibTempIntern;
	}

	public int getPibTempExtern() {
		return pibTempExtern;
	}

	public void setPibTempExtern(int pibTempExtern) {
		this.pibTempExtern = pibTempExtern;
	}

}
