package ru.r2cloud.jradio.innosat16;

import java.io.IOException;

import ru.r2cloud.jradio.util.LittleEndianDataInputStream;

public class Innosat16Gnss2 {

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
	private float value5;
	private float value6;
	private float value7;
	private int value8;
	private long value9;

	public Innosat16Gnss2() {
		// do nothing
	}

	public Innosat16Gnss2(LittleEndianDataInputStream dis) throws IOException {
		timestamp = dis.readUnsignedInt();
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
		value5 = dis.readFloat();
		value6 = dis.readFloat();
		value7 = dis.readFloat();
		value8 = dis.readUnsignedShort();
		value9 = dis.readLong();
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

	public float getValue5() {
		return value5;
	}

	public void setValue5(float value5) {
		this.value5 = value5;
	}

	public float getValue6() {
		return value6;
	}

	public void setValue6(float value6) {
		this.value6 = value6;
	}

	public float getValue7() {
		return value7;
	}

	public void setValue7(float value7) {
		this.value7 = value7;
	}

	public int getValue8() {
		return value8;
	}

	public void setValue8(int value8) {
		this.value8 = value8;
	}

	public long getValue9() {
		return value9;
	}

	public void setValue9(long value9) {
		this.value9 = value9;
	}

}
