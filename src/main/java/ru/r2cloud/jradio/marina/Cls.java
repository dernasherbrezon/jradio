package ru.r2cloud.jradio.marina;

public class Cls {

	private int zCoilPowerSetpoint;
	private int zCoilCurrent;
	private int zCoilCurrentSensorTemp;
	private int yCoilPowerSetpoint;
	private int yCoilCurrent;
	private int yCoilCurrentSensorTemp;
	private int xCoilPowerSetpoint;
	private int xCoilCurrent;
	private int xCoilCurrentSensorTemp;

	public Cls() {
		// do nothing
	}

	public Cls(String[] parts) {
		int i = 1;
		zCoilPowerSetpoint = Integer.parseInt(parts[i++]);
		zCoilCurrent = Integer.parseInt(parts[i++]);
		zCoilCurrentSensorTemp = Integer.parseInt(parts[i++]);
		yCoilPowerSetpoint = Integer.parseInt(parts[i++]);
		yCoilCurrent = Integer.parseInt(parts[i++]);
		yCoilCurrentSensorTemp = Integer.parseInt(parts[i++]);
		xCoilPowerSetpoint = Integer.parseInt(parts[i++]);
		xCoilCurrent = Integer.parseInt(parts[i++]);
		xCoilCurrentSensorTemp = Integer.parseInt(parts[i++]);
	}

	public int getZCoilPowerSetpoint() {
		return zCoilPowerSetpoint;
	}

	public void setZCoilPowerSetpoint(int zCoilPowerSetpoint) {
		this.zCoilPowerSetpoint = zCoilPowerSetpoint;
	}

	public int getZCoilCurrent() {
		return zCoilCurrent;
	}

	public void setZCoilCurrent(int zCoilCurrent) {
		this.zCoilCurrent = zCoilCurrent;
	}

	public int getZCoilCurrentSensorTemp() {
		return zCoilCurrentSensorTemp;
	}

	public void setZCoilCurrentSensorTemp(int zCoilCurrentSensorTemp) {
		this.zCoilCurrentSensorTemp = zCoilCurrentSensorTemp;
	}

	public int getYCoilPowerSetpoint() {
		return yCoilPowerSetpoint;
	}

	public void setYCoilPowerSetpoint(int yCoilPowerSetpoint) {
		this.yCoilPowerSetpoint = yCoilPowerSetpoint;
	}

	public int getYCoilCurrent() {
		return yCoilCurrent;
	}

	public void setYCoilCurrent(int yCoilCurrent) {
		this.yCoilCurrent = yCoilCurrent;
	}

	public int getYCoilCurrentSensorTemp() {
		return yCoilCurrentSensorTemp;
	}

	public void setYCoilCurrentSensorTemp(int yCoilCurrentSensorTemp) {
		this.yCoilCurrentSensorTemp = yCoilCurrentSensorTemp;
	}

	public int getXCoilPowerSetpoint() {
		return xCoilPowerSetpoint;
	}

	public void setXCoilPowerSetpoint(int xCoilPowerSetpoint) {
		this.xCoilPowerSetpoint = xCoilPowerSetpoint;
	}

	public int getXCoilCurrent() {
		return xCoilCurrent;
	}

	public void setXCoilCurrent(int xCoilCurrent) {
		this.xCoilCurrent = xCoilCurrent;
	}

	public int getXCoilCurrentSensorTemp() {
		return xCoilCurrentSensorTemp;
	}

	public void setXCoilCurrentSensorTemp(int xCoilCurrentSensorTemp) {
		this.xCoilCurrentSensorTemp = xCoilCurrentSensorTemp;
	}

}
