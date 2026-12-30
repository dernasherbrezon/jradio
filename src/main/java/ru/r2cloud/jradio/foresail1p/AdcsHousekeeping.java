package ru.r2cloud.jradio.foresail1p;

import java.io.DataInputStream;
import java.io.IOException;

import ru.r2cloud.jradio.util.LittleEndianDataInputStream;
import ru.r2cloud.jradio.util.StreamUtils;

public class AdcsHousekeeping {

	private long timestamp;
	private int determinationMode;
	private int controlMode;
	private float mjd;
	private float positionX;
	private float positionY;
	private float positionZ;
	private float velocityX;
	private float velocityY;
	private float velocityZ;
	private CompressedQuaternion estimatedAttitudeCompressedQuaternion;
	private float estimatedAngularRateX;
	private float estimatedAngularRateY;
	private float estimatedAngularRateZ;
	private float estimatedMagnetometerBiasX;
	private float estimatedMagnetometerBiasY;
	private float estimatedMagnetometerBiasZ;
	private float estimatedGyroBiasX;
	private float estimatedGyroBiasY;
	private float estimatedGyroBiasZ;
	private float attitudeVariance;
	private float angularVelocityVariance;
	private float magBiasVariance;
	private float gyroBiasVariance;
	private float magnetometerMeasurementX;
	private float magnetometerMeasurementY;
	private float magnetometerMeasurementZ;
	private float gyroscopeMeasurementX;
	private float gyroscopeMeasurementY;
	private float gyroscopeMeasurementZ;
	private float sunVectorMeasurementX;
	private float sunVectorMeasurementY;
	private float sunVectorMeasurementZ;

	public AdcsHousekeeping() {
		// do nothing
	}

	public AdcsHousekeeping(DataInputStream dis) throws IOException {
		// timestamp is big endian, everything else is little endian
		timestamp = StreamUtils.readUnsignedInt(dis);
		LittleEndianDataInputStream ldis = new LittleEndianDataInputStream(dis);
		determinationMode = ldis.readUnsignedByte();
		controlMode = ldis.readUnsignedByte();
		mjd = ldis.readFloat();
		positionX = ldis.readFloat();
		positionY = ldis.readFloat();
		positionZ = ldis.readFloat();
		velocityX = ldis.readFloat();
		velocityY = ldis.readFloat();
		velocityZ = ldis.readFloat();
		estimatedAttitudeCompressedQuaternion = new CompressedQuaternion(ldis);
		estimatedAngularRateX = ldis.readUnsignedShort() / 1000.0f;
		estimatedAngularRateY = ldis.readUnsignedShort() / 1000.0f;
		estimatedAngularRateZ = ldis.readUnsignedShort() / 1000.0f;
		estimatedMagnetometerBiasX = ldis.readUnsignedShort();
		estimatedMagnetometerBiasY = ldis.readUnsignedShort();
		estimatedMagnetometerBiasZ = ldis.readUnsignedShort();
		estimatedGyroBiasX = ldis.readUnsignedShort() / 1000.0f;
		estimatedGyroBiasY = ldis.readUnsignedShort() / 1000.0f;
		estimatedGyroBiasZ = ldis.readUnsignedShort() / 1000.0f;
		attitudeVariance = ldis.readUnsignedShort() / 1000.0f;
		angularVelocityVariance = ldis.readUnsignedShort() / 1000.0f;
		magBiasVariance = ldis.readUnsignedShort() / 1000.0f;
		gyroBiasVariance = ldis.readUnsignedShort() / 1000.0f;
		magnetometerMeasurementX = ldis.readShort();
		magnetometerMeasurementY = ldis.readShort();
		magnetometerMeasurementZ = ldis.readShort();
		gyroscopeMeasurementX = ldis.readShort() / 1000.0f;
		gyroscopeMeasurementY = ldis.readShort() / 1000.0f;
		gyroscopeMeasurementZ = ldis.readShort() / 1000.0f;
		sunVectorMeasurementX = ldis.readShort() / 100.0f;
		sunVectorMeasurementY = ldis.readShort() / 100.0f;
		sunVectorMeasurementZ = ldis.readShort() / 100.0f;
	}

	public long getTimestamp() {
		return timestamp;
	}

	public void setTimestamp(long timestamp) {
		this.timestamp = timestamp;
	}

	public int getDeterminationMode() {
		return determinationMode;
	}

	public void setDeterminationMode(int determinationMode) {
		this.determinationMode = determinationMode;
	}

	public int getControlMode() {
		return controlMode;
	}

	public void setControlMode(int controlMode) {
		this.controlMode = controlMode;
	}

	public float getMjd() {
		return mjd;
	}

	public void setMjd(float mjd) {
		this.mjd = mjd;
	}

	public float getPositionX() {
		return positionX;
	}

	public void setPositionX(float positionX) {
		this.positionX = positionX;
	}

	public float getPositionY() {
		return positionY;
	}

	public void setPositionY(float positionY) {
		this.positionY = positionY;
	}

	public float getPositionZ() {
		return positionZ;
	}

	public void setPositionZ(float positionZ) {
		this.positionZ = positionZ;
	}

	public float getVelocityX() {
		return velocityX;
	}

	public void setVelocityX(float velocityX) {
		this.velocityX = velocityX;
	}

	public float getVelocityY() {
		return velocityY;
	}

	public void setVelocityY(float velocityY) {
		this.velocityY = velocityY;
	}

	public float getVelocityZ() {
		return velocityZ;
	}

	public void setVelocityZ(float velocityZ) {
		this.velocityZ = velocityZ;
	}

	public CompressedQuaternion getEstimatedAttitudeCompressedQuaternion() {
		return estimatedAttitudeCompressedQuaternion;
	}

	public void setEstimatedAttitudeCompressedQuaternion(CompressedQuaternion estimatedAttitudeCompressedQuaternion) {
		this.estimatedAttitudeCompressedQuaternion = estimatedAttitudeCompressedQuaternion;
	}

	public float getEstimatedAngularRateX() {
		return estimatedAngularRateX;
	}

	public void setEstimatedAngularRateX(float estimatedAngularRateX) {
		this.estimatedAngularRateX = estimatedAngularRateX;
	}

	public float getEstimatedAngularRateY() {
		return estimatedAngularRateY;
	}

	public void setEstimatedAngularRateY(float estimatedAngularRateY) {
		this.estimatedAngularRateY = estimatedAngularRateY;
	}

	public float getEstimatedAngularRateZ() {
		return estimatedAngularRateZ;
	}

	public void setEstimatedAngularRateZ(float estimatedAngularRateZ) {
		this.estimatedAngularRateZ = estimatedAngularRateZ;
	}

	public float getEstimatedMagnetometerBiasX() {
		return estimatedMagnetometerBiasX;
	}

	public void setEstimatedMagnetometerBiasX(float estimatedMagnetometerBiasX) {
		this.estimatedMagnetometerBiasX = estimatedMagnetometerBiasX;
	}

	public float getEstimatedMagnetometerBiasY() {
		return estimatedMagnetometerBiasY;
	}

	public void setEstimatedMagnetometerBiasY(float estimatedMagnetometerBiasY) {
		this.estimatedMagnetometerBiasY = estimatedMagnetometerBiasY;
	}

	public float getEstimatedMagnetometerBiasZ() {
		return estimatedMagnetometerBiasZ;
	}

	public void setEstimatedMagnetometerBiasZ(float estimatedMagnetometerBiasZ) {
		this.estimatedMagnetometerBiasZ = estimatedMagnetometerBiasZ;
	}

	public float getEstimatedGyroBiasX() {
		return estimatedGyroBiasX;
	}

	public void setEstimatedGyroBiasX(float estimatedGyroBiasX) {
		this.estimatedGyroBiasX = estimatedGyroBiasX;
	}

	public float getEstimatedGyroBiasY() {
		return estimatedGyroBiasY;
	}

	public void setEstimatedGyroBiasY(float estimatedGyroBiasY) {
		this.estimatedGyroBiasY = estimatedGyroBiasY;
	}

	public float getEstimatedGyroBiasZ() {
		return estimatedGyroBiasZ;
	}

	public void setEstimatedGyroBiasZ(float estimatedGyroBiasZ) {
		this.estimatedGyroBiasZ = estimatedGyroBiasZ;
	}

	public float getAttitudeVariance() {
		return attitudeVariance;
	}

	public void setAttitudeVariance(float attitudeVariance) {
		this.attitudeVariance = attitudeVariance;
	}

	public float getAngularVelocityVariance() {
		return angularVelocityVariance;
	}

	public void setAngularVelocityVariance(float angularVelocityVariance) {
		this.angularVelocityVariance = angularVelocityVariance;
	}

	public float getMagBiasVariance() {
		return magBiasVariance;
	}

	public void setMagBiasVariance(float magBiasVariance) {
		this.magBiasVariance = magBiasVariance;
	}

	public float getGyroBiasVariance() {
		return gyroBiasVariance;
	}

	public void setGyroBiasVariance(float gyroBiasVariance) {
		this.gyroBiasVariance = gyroBiasVariance;
	}

	public float getMagnetometerMeasurementX() {
		return magnetometerMeasurementX;
	}

	public void setMagnetometerMeasurementX(float magnetometerMeasurementX) {
		this.magnetometerMeasurementX = magnetometerMeasurementX;
	}

	public float getMagnetometerMeasurementY() {
		return magnetometerMeasurementY;
	}

	public void setMagnetometerMeasurementY(float magnetometerMeasurementY) {
		this.magnetometerMeasurementY = magnetometerMeasurementY;
	}

	public float getMagnetometerMeasurementZ() {
		return magnetometerMeasurementZ;
	}

	public void setMagnetometerMeasurementZ(float magnetometerMeasurementZ) {
		this.magnetometerMeasurementZ = magnetometerMeasurementZ;
	}

	public float getGyroscopeMeasurementX() {
		return gyroscopeMeasurementX;
	}

	public void setGyroscopeMeasurementX(float gyroscopeMeasurementX) {
		this.gyroscopeMeasurementX = gyroscopeMeasurementX;
	}

	public float getGyroscopeMeasurementY() {
		return gyroscopeMeasurementY;
	}

	public void setGyroscopeMeasurementY(float gyroscopeMeasurementY) {
		this.gyroscopeMeasurementY = gyroscopeMeasurementY;
	}

	public float getGyroscopeMeasurementZ() {
		return gyroscopeMeasurementZ;
	}

	public void setGyroscopeMeasurementZ(float gyroscopeMeasurementZ) {
		this.gyroscopeMeasurementZ = gyroscopeMeasurementZ;
	}

	public float getSunVectorMeasurementX() {
		return sunVectorMeasurementX;
	}

	public void setSunVectorMeasurementX(float sunVectorMeasurementX) {
		this.sunVectorMeasurementX = sunVectorMeasurementX;
	}

	public float getSunVectorMeasurementY() {
		return sunVectorMeasurementY;
	}

	public void setSunVectorMeasurementY(float sunVectorMeasurementY) {
		this.sunVectorMeasurementY = sunVectorMeasurementY;
	}

	public float getSunVectorMeasurementZ() {
		return sunVectorMeasurementZ;
	}

	public void setSunVectorMeasurementZ(float sunVectorMeasurementZ) {
		this.sunVectorMeasurementZ = sunVectorMeasurementZ;
	}

}
