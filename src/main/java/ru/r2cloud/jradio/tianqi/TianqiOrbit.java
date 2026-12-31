package ru.r2cloud.jradio.tianqi;

import java.io.DataInputStream;
import java.io.IOException;

/**
 * Orbital elements. Semi-major axis is in meters, angles are in degrees.
 */
public class TianqiOrbit {

	private float semiMajorAxis;
	private float eccentricity;
	private float inclination;
	private float raan;
	private float argumentOfPerigee;
	private float meanAnomaly;

	public TianqiOrbit() {
		// do nothing
	}

	public TianqiOrbit(DataInputStream dis) throws IOException {
		semiMajorAxis = dis.readFloat();
		eccentricity = dis.readFloat();
		inclination = dis.readFloat();
		raan = dis.readFloat();
		argumentOfPerigee = dis.readFloat();
		meanAnomaly = dis.readFloat();
	}

	public float getSemiMajorAxis() {
		return semiMajorAxis;
	}

	public void setSemiMajorAxis(float semiMajorAxis) {
		this.semiMajorAxis = semiMajorAxis;
	}

	public float getEccentricity() {
		return eccentricity;
	}

	public void setEccentricity(float eccentricity) {
		this.eccentricity = eccentricity;
	}

	public float getInclination() {
		return inclination;
	}

	public void setInclination(float inclination) {
		this.inclination = inclination;
	}

	public float getRaan() {
		return raan;
	}

	public void setRaan(float raan) {
		this.raan = raan;
	}

	public float getArgumentOfPerigee() {
		return argumentOfPerigee;
	}

	public void setArgumentOfPerigee(float argumentOfPerigee) {
		this.argumentOfPerigee = argumentOfPerigee;
	}

	public float getMeanAnomaly() {
		return meanAnomaly;
	}

	public void setMeanAnomaly(float meanAnomaly) {
		this.meanAnomaly = meanAnomaly;
	}

}
