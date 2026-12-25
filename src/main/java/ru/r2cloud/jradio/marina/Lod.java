package ru.r2cloud.jradio.marina;

public class Lod {

	private float tempBoard;
	private int magX;
	private int magY;
	private int magZ;
	private float tempImu;
	private int accelX;
	private int accelY;
	private int accelZ;
	private int gyrX;
	private int gyrY;
	private int gyrZ;

	public Lod() {
		// do nothing
	}

	public Lod(String[] parts) {
		int i = 1;
		tempBoard = Integer.parseInt(parts[i++]) * 0.01f;
		magX = Integer.parseInt(parts[i++]);
		magY = Integer.parseInt(parts[i++]);
		magZ = Integer.parseInt(parts[i++]);
		tempImu = Integer.parseInt(parts[i++]) * 0.01f;
		accelX = Integer.parseInt(parts[i++]);
		accelY = Integer.parseInt(parts[i++]);
		accelZ = Integer.parseInt(parts[i++]);
		gyrX = Integer.parseInt(parts[i++]);
		gyrY = Integer.parseInt(parts[i++]);
		gyrZ = Integer.parseInt(parts[i++]);
	}

	public float getTempBoard() {
		return tempBoard;
	}

	public void setTempBoard(float tempBoard) {
		this.tempBoard = tempBoard;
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

	public float getTempImu() {
		return tempImu;
	}

	public void setTempImu(float tempImu) {
		this.tempImu = tempImu;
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

	public int getGyrX() {
		return gyrX;
	}

	public void setGyrX(int gyrX) {
		this.gyrX = gyrX;
	}

	public int getGyrY() {
		return gyrY;
	}

	public void setGyrY(int gyrY) {
		this.gyrY = gyrY;
	}

	public int getGyrZ() {
		return gyrZ;
	}

	public void setGyrZ(int gyrZ) {
		this.gyrZ = gyrZ;
	}

}
