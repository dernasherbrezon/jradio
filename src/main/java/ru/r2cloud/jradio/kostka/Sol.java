package ru.r2cloud.jradio.kostka;

import ru.r2cloud.jradio.fec.ccsds.UncorrectableException;

public class Sol {

	static final int LENGTH = 10;

	// degC
	private double tempXp;
	private double tempXn;
	private double tempYp;
	private double tempYn;
	private double tempZp;
	// V
	private double voltXp;
	private double voltXn;
	private double voltYp;
	private double voltYn;
	private double voltZp;

	public Sol() {
		// do nothing
	}

	// values without the "SOL" prefix
	Sol(String[] values) throws UncorrectableException {
		if (legacy(values)) {
			tempXp = Values.toFixedPoint(values[0]);
			tempXn = Values.toFixedPoint(values[1]);
			tempYp = Values.toFixedPoint(values[2]);
			tempYn = Values.toFixedPoint(values[3]);
			tempZp = Values.toFixedPoint(values[4]);
			voltXp = Values.toFixedPoint(values[5]);
			voltXn = Values.toFixedPoint(values[6]);
			voltYp = Values.toFixedPoint(values[7]);
			voltYn = Values.toFixedPoint(values[8]);
			voltZp = Values.toFixedPoint(values[9]);
		} else {
			tempXp = Values.toLong(values[0]) / 100.0;
			tempXn = Values.toLong(values[1]) / 100.0;
			tempYp = Values.toLong(values[2]) / 100.0;
			tempYn = Values.toLong(values[3]) / 100.0;
			tempZp = Values.toLong(values[4]) / 100.0;
			voltXp = Values.toLong(values[5]) / 100000.0;
			voltXn = Values.toLong(values[6]) / 100000.0;
			voltYp = Values.toLong(values[7]) / 100000.0;
			voltYn = Values.toLong(values[8]) / 100000.0;
			voltZp = Values.toLong(values[9]) / 100000.0;
		}
	}

	// legacy values are sent as "integer.fraction", new ones are scaled integers
	private static boolean legacy(String[] values) {
		return values[0].indexOf('.') != -1;
	}

	public double getTempXp() {
		return tempXp;
	}

	public void setTempXp(double tempXp) {
		this.tempXp = tempXp;
	}

	public double getTempXn() {
		return tempXn;
	}

	public void setTempXn(double tempXn) {
		this.tempXn = tempXn;
	}

	public double getTempYp() {
		return tempYp;
	}

	public void setTempYp(double tempYp) {
		this.tempYp = tempYp;
	}

	public double getTempYn() {
		return tempYn;
	}

	public void setTempYn(double tempYn) {
		this.tempYn = tempYn;
	}

	public double getTempZp() {
		return tempZp;
	}

	public void setTempZp(double tempZp) {
		this.tempZp = tempZp;
	}

	public double getVoltXp() {
		return voltXp;
	}

	public void setVoltXp(double voltXp) {
		this.voltXp = voltXp;
	}

	public double getVoltXn() {
		return voltXn;
	}

	public void setVoltXn(double voltXn) {
		this.voltXn = voltXn;
	}

	public double getVoltYp() {
		return voltYp;
	}

	public void setVoltYp(double voltYp) {
		this.voltYp = voltYp;
	}

	public double getVoltYn() {
		return voltYn;
	}

	public void setVoltYn(double voltYn) {
		this.voltYn = voltYn;
	}

	public double getVoltZp() {
		return voltZp;
	}

	public void setVoltZp(double voltZp) {
		this.voltZp = voltZp;
	}

}
