package ru.r2cloud.jradio.suchai4;

import java.io.DataInputStream;
import java.io.IOException;

import ru.r2cloud.jradio.util.StreamUtils;

public class AdsData {

	private long index;
	private long timestamp;
	private float accX;
	private float accY;
	private float accZ;
	private float magX;
	private float magY;
	private float magZ;

	public AdsData() {
		// do nothing
	}

	public AdsData(DataInputStream dis) throws IOException {
		index = StreamUtils.readUnsignedInt(dis);
		timestamp = StreamUtils.readUnsignedInt(dis);
		accX = dis.readFloat();
		accY = dis.readFloat();
		accZ = dis.readFloat();
		magX = dis.readFloat();
		magY = dis.readFloat();
		magZ = dis.readFloat();
	}

	public long getIndex() {
		return index;
	}

	public void setIndex(long index) {
		this.index = index;
	}

	public long getTimestamp() {
		return timestamp;
	}

	public void setTimestamp(long timestamp) {
		this.timestamp = timestamp;
	}

	public float getAccX() {
		return accX;
	}

	public void setAccX(float accX) {
		this.accX = accX;
	}

	public float getAccY() {
		return accY;
	}

	public void setAccY(float accY) {
		this.accY = accY;
	}

	public float getAccZ() {
		return accZ;
	}

	public void setAccZ(float accZ) {
		this.accZ = accZ;
	}

	public float getMagX() {
		return magX;
	}

	public void setMagX(float magX) {
		this.magX = magX;
	}

	public float getMagY() {
		return magY;
	}

	public void setMagY(float magY) {
		this.magY = magY;
	}

	public float getMagZ() {
		return magZ;
	}

	public void setMagZ(float magZ) {
		this.magZ = magZ;
	}

}
