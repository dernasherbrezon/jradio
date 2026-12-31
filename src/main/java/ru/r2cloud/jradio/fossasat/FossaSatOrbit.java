package ru.r2cloud.jradio.fossasat;

import java.io.IOException;

import ru.r2cloud.jradio.util.LittleEndianDataInputStream;

public class FossaSatOrbit {

	private byte[] unknown1;
	private int epochYear;
	private byte[] unknown2;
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
		unknown1 = new byte[3];
		dis.readFully(unknown1);
		epochYear = 2000 + dis.readUnsignedByte();
		unknown2 = new byte[8];
		dis.readFully(unknown2);
		inclination = dis.readUnsignedShort() / 100.0;
		raan = dis.readUnsignedShort() / 100.0;
		eccentricity = dis.readUnsignedInt() / 1e7;
		argumentOfPerigee = dis.readUnsignedShort() / 100.0;
		meanAnomaly = dis.readUnsignedShort() / 100.0;
		meanMotion = dis.readFloat();
	}

	public byte[] getUnknown1() {
		return unknown1;
	}

	public void setUnknown1(byte[] unknown1) {
		this.unknown1 = unknown1;
	}

	public int getEpochYear() {
		return epochYear;
	}

	public void setEpochYear(int epochYear) {
		this.epochYear = epochYear;
	}

	public byte[] getUnknown2() {
		return unknown2;
	}

	public void setUnknown2(byte[] unknown2) {
		this.unknown2 = unknown2;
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
