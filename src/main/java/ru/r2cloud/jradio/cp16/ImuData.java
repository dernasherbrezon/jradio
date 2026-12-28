package ru.r2cloud.jradio.cp16;

import java.io.DataInputStream;
import java.io.IOException;

public class ImuData {

	private int accelX;
	private int accelY;
	private int accelZ;
	private int gyroX;
	private int gyroY;
	private int gyroZ;
	private int magX;
	private int magY;
	private int magZ;

	public ImuData() {
		// do nothing
	}

	public ImuData(DataInputStream dis) throws IOException {
		accelX = dis.readByte();
		accelY = dis.readByte();
		accelZ = dis.readByte();
		gyroX = dis.readByte();
		gyroY = dis.readByte();
		gyroZ = dis.readByte();
		magX = dis.readByte();
		magY = dis.readByte();
		magZ = dis.readByte();
	}

	public int getAccelX() {
		return accelX;
	}

	public void setAccelX(int accelX) {
		this.accelX = accelX;
	}

	public int getAccelY() {
		return accelY;
	}

	public void setAccelY(int accelY) {
		this.accelY = accelY;
	}

	public int getAccelZ() {
		return accelZ;
	}

	public void setAccelZ(int accelZ) {
		this.accelZ = accelZ;
	}

	public int getGyroX() {
		return gyroX;
	}

	public void setGyroX(int gyroX) {
		this.gyroX = gyroX;
	}

	public int getGyroY() {
		return gyroY;
	}

	public void setGyroY(int gyroY) {
		this.gyroY = gyroY;
	}

	public int getGyroZ() {
		return gyroZ;
	}

	public void setGyroZ(int gyroZ) {
		this.gyroZ = gyroZ;
	}

	public int getMagX() {
		return magX;
	}

	public void setMagX(int magX) {
		this.magX = magX;
	}

	public int getMagY() {
		return magY;
	}

	public void setMagY(int magY) {
		this.magY = magY;
	}

	public int getMagZ() {
		return magZ;
	}

	public void setMagZ(int magZ) {
		this.magZ = magZ;
	}

}
