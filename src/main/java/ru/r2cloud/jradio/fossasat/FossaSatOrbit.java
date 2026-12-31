package ru.r2cloud.jradio.fossasat;

import java.io.IOException;

import ru.r2cloud.jradio.util.LittleEndianDataInputStream;

public class FossaSatOrbit {

	private int epochYear;
	private double inclination;
	private double raan;
	private double eccentricity;
	private double argumentOfPerigee;
	private double meanAnomaly;
	private float meanMotion;

	public FossaSatOrbit() {
		// do nothing
	}

	public FossaSatOrbit(LittleEndianDataInputStream dis) throws IOException {
		dis.skipBytes(3);
		epochYear = 2000 + dis.readUnsignedByte();
		dis.skipBytes(8);
		inclination = dis.readUnsignedShort() / 100.0;
		raan = dis.readUnsignedShort() / 100.0;
		eccentricity = dis.readUnsignedInt() / 1e7;
		argumentOfPerigee = dis.readUnsignedShort() / 100.0;
		meanAnomaly = dis.readUnsignedShort() / 100.0;
		meanMotion = dis.readFloat();
	}

	public int getEpochYear() {
		return epochYear;
	}

	public void setEpochYear(int epochYear) {
		this.epochYear = epochYear;
	}

	public double getInclination() {
		return inclination;
	}

	public void setInclination(double inclination) {
		this.inclination = inclination;
	}

	public double getRaan() {
		return raan;
	}

	public void setRaan(double raan) {
		this.raan = raan;
	}

	public double getEccentricity() {
		return eccentricity;
	}

	public void setEccentricity(double eccentricity) {
		this.eccentricity = eccentricity;
	}

	public double getArgumentOfPerigee() {
		return argumentOfPerigee;
	}

	public void setArgumentOfPerigee(double argumentOfPerigee) {
		this.argumentOfPerigee = argumentOfPerigee;
	}

	public double getMeanAnomaly() {
		return meanAnomaly;
	}

	public void setMeanAnomaly(double meanAnomaly) {
		this.meanAnomaly = meanAnomaly;
	}

	public float getMeanMotion() {
		return meanMotion;
	}

	public void setMeanMotion(float meanMotion) {
		this.meanMotion = meanMotion;
	}

}
