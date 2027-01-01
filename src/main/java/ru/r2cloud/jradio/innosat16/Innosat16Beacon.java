package ru.r2cloud.jradio.innosat16;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.IOException;

import ru.r2cloud.jradio.fec.ccsds.UncorrectableException;
import ru.r2cloud.jradio.usp.UspBeacon;
import ru.r2cloud.jradio.util.LittleEndianDataInputStream;

public class Innosat16Beacon extends UspBeacon {

	// first 2 bytes of the AX.25 destination callsign "BEACON"
	private static final int AX25_MARKER = 0x848A;
	// external USP beacon fields, discarded by UspBeacon
	private static final int USP_MARKER = 0x08FF;

	private static final int CMD_GNSS_1 = 0x42BD;
	private static final int CMD_GNSS_2 = 0x43BD;

	private Innosat16Telemetry telemetry;
	private Innosat16DataHeader dataHeader;
	private Innosat16Gnss1 gnss1;
	private Innosat16Gnss2 gnss2;

	@Override
	public void readBeacon(byte[] data) throws IOException, UncorrectableException {
		int marker = ((data[0] & 0xFF) << 8) | (data[1] & 0xFF);
		if (marker == AX25_MARKER || marker == USP_MARKER) {
			super.readBeacon(data);
		} else {
			readDataFrame(data);
		}
	}

	@Override
	public void readBeacon(DataInputStream dis) throws IOException, UncorrectableException {
		telemetry = new Innosat16Telemetry(new LittleEndianDataInputStream(dis));
	}

	private void readDataFrame(byte[] data) throws IOException {
		LittleEndianDataInputStream dis = new LittleEndianDataInputStream(new DataInputStream(new ByteArrayInputStream(data)));
		try {
			dataHeader = new Innosat16DataHeader(dis);
			switch (dataHeader.getCmd()) {
			case CMD_GNSS_1:
				gnss1 = new Innosat16Gnss1(dis);
				break;
			case CMD_GNSS_2:
				gnss2 = new Innosat16Gnss2(dis);
				break;
			default:
				byte[] payload = new byte[dis.available()];
				dis.readFully(payload);
				setPayload(payload);
			}
		} catch (EOFException e) {
			// truncated frame. keep it as is
			setPayload(data);
		}
	}

	public Innosat16Telemetry getTelemetry() {
		return telemetry;
	}

	public void setTelemetry(Innosat16Telemetry telemetry) {
		this.telemetry = telemetry;
	}

	public Innosat16DataHeader getDataHeader() {
		return dataHeader;
	}

	public void setDataHeader(Innosat16DataHeader dataHeader) {
		this.dataHeader = dataHeader;
	}

	public Innosat16Gnss1 getGnss1() {
		return gnss1;
	}

	public void setGnss1(Innosat16Gnss1 gnss1) {
		this.gnss1 = gnss1;
	}

	public Innosat16Gnss2 getGnss2() {
		return gnss2;
	}

	public void setGnss2(Innosat16Gnss2 gnss2) {
		this.gnss2 = gnss2;
	}

}
