package ru.r2cloud.jradio.innosat16;

import java.io.IOException;

import ru.r2cloud.jradio.util.LittleEndianDataInputStream;

/**
 * Timestamp is POSIX time in milliseconds
 */
public class Innosat16Gnss1 {

	private long timestamp;
	private float x;
	private float y;
	private float z;
	private float vx;
	private float vy;
	private float vz;
	private float value1;
	private float value2;
	private float value3;
	private float value4;
	private int value5;
	private int value6;
	private int value7;
	private int value8;
	private int value9;
	private float value10;
	private float value11;
	private float value12;

	public Innosat16Gnss1() {
		// do nothing
	}

	public Innosat16Gnss1(LittleEndianDataInputStream dis) throws IOException {
		timestamp = dis.readLong();
		x = dis.readFloat();
		y = dis.readFloat();
		z = dis.readFloat();
		vx = dis.readFloat();
		vy = dis.readFloat();
		vz = dis.readFloat();
		value1 = dis.readFloat();
		value2 = dis.readFloat();
		value3 = dis.readFloat();
		value4 = dis.readFloat();
		value5 = dis.readUnsignedByte();
		value6 = dis.readUnsignedByte();
		value7 = dis.readUnsignedByte();
		value8 = dis.readUnsignedByte();
		value9 = dis.readUnsignedShort();
		value10 = dis.readFloat();
		value11 = dis.readFloat();
		value12 = dis.readFloat();
	}

	public long getTimestamp() {
		return timestamp;
	}

	public void setTimestamp(long timestamp) {
		this.timestamp = timestamp;
	}

	public float getX() {
		return x;
	}

	public void setX(float x) {
		this.x = x;
	}

	public float getY() {
		return y;
	}

	public void setY(float y) {
		this.y = y;
	}

	public float getZ() {
		return z;
	}

	public void setZ(float z) {
		this.z = z;
	}

	public float getVx() {
		return vx;
	}

	public void setVx(float vx) {
		this.vx = vx;
	}

	public float getVy() {
		return vy;
	}

	public void setVy(float vy) {
		this.vy = vy;
	}

	public float getVz() {
		return vz;
	}

	public void setVz(float vz) {
		this.vz = vz;
	}

	public float getValue1() {
		return value1;
	}

	public void setValue1(float value1) {
		this.value1 = value1;
	}

	public float getValue2() {
		return value2;
	}

	public void setValue2(float value2) {
		this.value2 = value2;
	}

	public float getValue3() {
		return value3;
	}

	public void setValue3(float value3) {
		this.value3 = value3;
	}

	public float getValue4() {
		return value4;
	}

	public void setValue4(float value4) {
		this.value4 = value4;
	}

	public int getValue5() {
		return value5;
	}

	public void setValue5(int value5) {
		this.value5 = value5;
	}

	public int getValue6() {
		return value6;
	}

	public void setValue6(int value6) {
		this.value6 = value6;
	}

	public int getValue7() {
		return value7;
	}

	public void setValue7(int value7) {
		this.value7 = value7;
	}

	public int getValue8() {
		return value8;
	}

	public void setValue8(int value8) {
		this.value8 = value8;
	}

	public int getValue9() {
		return value9;
	}

	public void setValue9(int value9) {
		this.value9 = value9;
	}

	public float getValue10() {
		return value10;
	}

	public void setValue10(float value10) {
		this.value10 = value10;
	}

	public float getValue11() {
		return value11;
	}

	public void setValue11(float value11) {
		this.value11 = value11;
	}

	public float getValue12() {
		return value12;
	}

	public void setValue12(float value12) {
		this.value12 = value12;
	}

}
