package ru.r2cloud.jradio.fossasat;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import ru.r2cloud.jradio.Beacon;
import ru.r2cloud.jradio.fec.ccsds.UncorrectableException;
import ru.r2cloud.jradio.util.LittleEndianDataInputStream;

public class FossaSatBeacon extends Beacon {

	private String callsign;
	private int frameType;
	private long timestamp;
	private FossaSatTelemetry telemetry;
	private List<FossaSatOrbit> orbits;

	public static final int TYPE_TELEMETRY = 0x01;
	public static final int TYPE_ORBITS = 0x03;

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
		LittleEndianDataInputStream dis = new LittleEndianDataInputStream(new DataInputStream(new ByteArrayInputStream(data)));
		callsign = dis.readString(5);
		frameType = dis.readUnsignedByte();
		timestamp = dis.readUnsignedInt();
		if (frameType == TYPE_TELEMETRY) {
			switch (callsign) {
			case "FO019":
			case "FO027":
				telemetry = FossaSatTelemetry.read2e27(dis);
				break;
			case "FO018":
			case "FO020":
			case "FO021":
			case "FO022":
			case "FO023":
			case "FO025":
			case "FO026":
				telemetry = FossaSatTelemetry.read2e21(dis);
				break;
			default:
				payload = data.clone();
				break;
			}
		} else if (frameType == TYPE_ORBITS) {
			int count = dis.readUnsignedByte();
			orbits = new ArrayList<>(count);
			for (int i = 0; i < count; i++) {
				orbits.add(new FossaSatOrbit(dis));
			}
		}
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

	public FossaSatTelemetry getTelemetry() {
		return telemetry;
	}

	public void setTelemetry(FossaSatTelemetry telemetry) {
		this.telemetry = telemetry;
	}

	public List<FossaSatOrbit> getOrbits() {
		return orbits;
	}

	public void setOrbits(List<FossaSatOrbit> orbits) {
		this.orbits = orbits;
	}

	public byte[] getPayload() {
		return payload;
	}

	public void setPayload(byte[] payload) {
		this.payload = payload;
	}

}
