package ru.r2cloud.jradio.fossasat;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import ru.r2cloud.jradio.Beacon;
import ru.r2cloud.jradio.fec.ccsds.UncorrectableException;
import ru.r2cloud.jradio.util.LittleEndianDataInputStream;

/**
 * FOSSASat-2E beacon. The format is not published and was reverse-engineered
 * from received frames, hence some of the fields are unknown.
 */
public class FossaSat2e27Beacon extends Beacon {

	private String callsign;
	private int frameType;
	private long timestamp;
	private FossaSat2e27Telemetry telemetry;
	private List<FossaSatOrbit> orbits;
	private byte[] unknown;

	public static final int TYPE_TELEMETRY = 0x01;
	public static final int TYPE_ORBITS = 0x03;

	@Override
	public void readBeacon(byte[] data) throws IOException, UncorrectableException {
		LittleEndianDataInputStream dis = new LittleEndianDataInputStream(new DataInputStream(new ByteArrayInputStream(data)));
		callsign = dis.readString(5);
		frameType = dis.readUnsignedByte();
		timestamp = dis.readUnsignedInt();
		if (frameType == TYPE_TELEMETRY) {
			telemetry = new FossaSat2e27Telemetry(dis);
		} else if (frameType == TYPE_ORBITS) {
			int count = dis.readUnsignedByte();
			orbits = new ArrayList<>(count);
			for (int i = 0; i < count; i++) {
				orbits.add(new FossaSatOrbit(dis));
			}
		}
		unknown = new byte[dis.available()];
		dis.readFully(unknown);
	}

	public String getCallsign() {
		return callsign;
	}

	public void setCallsign(String callsign) {
		this.callsign = callsign;
	}

	public int getFrameType() {
		return frameType;
	}

	public void setFrameType(int frameType) {
		this.frameType = frameType;
	}

	public long getTimestamp() {
		return timestamp;
	}

	public void setTimestamp(long timestamp) {
		this.timestamp = timestamp;
	}

	public FossaSat2e27Telemetry getTelemetry() {
		return telemetry;
	}

	public void setTelemetry(FossaSat2e27Telemetry telemetry) {
		this.telemetry = telemetry;
	}

	public List<FossaSatOrbit> getOrbits() {
		return orbits;
	}

	public void setOrbits(List<FossaSatOrbit> orbits) {
		this.orbits = orbits;
	}

	public byte[] getUnknown() {
		return unknown;
	}

	public void setUnknown(byte[] unknown) {
		this.unknown = unknown;
	}

}
