package ru.r2cloud.jradio.kostka;

import ru.r2cloud.jradio.fec.ccsds.UncorrectableException;

public class Imu {

	static final int LENGTH = 10;

	private double accelX;
	private double accelY;
	private double accelZ;
	private double gyroX;
	private double gyroY;
	private double gyroZ;
	private double magX;
	private double magY;
	private double magZ;
	// degC
	private double temp;

	public Imu() {
		// do nothing
	}

	// values without the "IMU" prefix
	Imu(String[] values) throws UncorrectableException {
		accelX = Values.toLong(values[0]) / 100.0;
		accelY = Values.toLong(values[1]) / 100.0;
		accelZ = Values.toLong(values[2]) / 100.0;
		gyroX = Values.toLong(values[3]) / 100.0;
		gyroY = Values.toLong(values[4]) / 100.0;
		gyroZ = Values.toLong(values[5]) / 100.0;
		magX = Values.toLong(values[6]) / 100.0;
		magY = Values.toLong(values[7]) / 100.0;
		magZ = Values.toLong(values[8]) / 100.0;
		temp = Values.toLong(values[9]) / 100.0;
	}

	public double getAccelX() {
		return accelX;
	}

	public void setAccelX(double accelX) {
		this.accelX = accelX;
	}

	public double getAccelY() {
		return accelY;
	}

	public void setAccelY(double accelY) {
		this.accelY = accelY;
	}

	public double getAccelZ() {
		return accelZ;
	}

	public void setAccelZ(double accelZ) {
		this.accelZ = accelZ;
	}

	public double getGyroX() {
		return gyroX;
	}

	public void setGyroX(double gyroX) {
		this.gyroX = gyroX;
	}

	public double getGyroY() {
		return gyroY;
	}

	public void setGyroY(double gyroY) {
		this.gyroY = gyroY;
	}

	public double getGyroZ() {
		return gyroZ;
	}

	public void setGyroZ(double gyroZ) {
		this.gyroZ = gyroZ;
	}

	public double getMagX() {
		return magX;
	}

	public void setMagX(double magX) {
		this.magX = magX;
	}

	public double getMagY() {
		return magY;
	}

	public void setMagY(double magY) {
		this.magY = magY;
	}

	public double getMagZ() {
		return magZ;
	}

	public void setMagZ(double magZ) {
		this.magZ = magZ;
	}

	public double getTemp() {
		return temp;
	}

	public void setTemp(double temp) {
		this.temp = temp;
	}

}
