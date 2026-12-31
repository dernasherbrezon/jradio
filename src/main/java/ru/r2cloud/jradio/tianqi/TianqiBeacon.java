package ru.r2cloud.jradio.tianqi;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.IOException;

import ru.r2cloud.jradio.Beacon;
import ru.r2cloud.jradio.fec.ccsds.UncorrectableException;

/**
 * Tianqi beacon received via LoRa. The format is not published and was reverse-engineered from received frames, hence some of the fields are unknown.
 */
public class TianqiBeacon extends Beacon {

	private int frameType;
	private int counter;
	private long timestamp;
	private int satelliteId;
	private long orbitTimestamp;
	private TianqiOrbit orbit;

	public static final int TYPE_ORBIT = 0xEB;
	// 2018-01-01T00:00:00Z
	private static final long EPOCH_MILLIS = 1514764800000L;

	private byte[] payload;

	@Override
	public void readBeacon(byte[] data) throws IOException, UncorrectableException {
		try {
			readBeaconInternal(data);
		} catch (IOException e) {
			// in case of completely unknown beacon
			payload = new byte[data.length];
			System.arraycopy(data, 0, payload, 0, data.length);
		}
	}

	private void readBeaconInternal(byte[] data) throws IOException {
		DataInputStream dis = new DataInputStream(new ByteArrayInputStream(data));
		frameType = dis.readUnsignedByte();
		if (frameType == TYPE_ORBIT && data.length > 1 && (data[1] & 0xF0) == 0xF0) {
			// the lower 6 bits are always 0
			counter = (dis.readUnsignedShort() & 0x0FFF) >> 6;
			timestamp = readDate(dis);
			satelliteId = dis.readUnsignedByte();
			dis.skipBytes(2);
			orbitTimestamp = readDate(dis);
			dis.skipBytes(2);
			orbit = new TianqiOrbit(dis);
		}
	}

	private static long readDate(DataInputStream dis) throws IOException {
		return EPOCH_MILLIS + (dis.readInt() & 0xFFFFFFFFL) * 1000;
	}

	public int getFrameType() {
		return frameType;
	}

	public void setFrameType(int frameType) {
		this.frameType = frameType;
	}

	public int getCounter() {
		return counter;
	}

	public void setCounter(int counter) {
		this.counter = counter;
	}

	public long getTimestamp() {
		return timestamp;
	}

	public void setTimestamp(long timestamp) {
		this.timestamp = timestamp;
	}

	public int getSatelliteId() {
		return satelliteId;
	}

	public void setSatelliteId(int satelliteId) {
		this.satelliteId = satelliteId;
	}

	public long getOrbitTimestamp() {
		return orbitTimestamp;
	}

	public void setOrbitTimestamp(long orbitTimestamp) {
		this.orbitTimestamp = orbitTimestamp;
	}

	public TianqiOrbit getOrbit() {
		return orbit;
	}

	public void setOrbit(TianqiOrbit orbit) {
		this.orbit = orbit;
	}

	public byte[] getPayload() {
		return payload;
	}

	public void setPayload(byte[] payload) {
		this.payload = payload;
	}

}
