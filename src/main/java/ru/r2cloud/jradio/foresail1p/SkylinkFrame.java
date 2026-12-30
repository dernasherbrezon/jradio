package ru.r2cloud.jradio.foresail1p;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.IOException;

import ru.r2cloud.jradio.Beacon;
import ru.r2cloud.jradio.fec.ccsds.UncorrectableException;

public class SkylinkFrame extends Beacon {

	private SkylinkHeader header;
	private byte[] payload;

	@Override
	public void readBeacon(byte[] data) throws IOException, UncorrectableException {
		DataInputStream dis = new DataInputStream(new ByteArrayInputStream(data));
		header = new SkylinkHeader(dis);
		try {
			readBeacon(dis);
		} catch (EOFException e) {
			// in case children implement readBeacon incorrectly
			payload = new byte[dis.available()];
			dis.readFully(payload);
		}
	}

	@SuppressWarnings("unused")
	public void readBeacon(DataInputStream dis) throws IOException, UncorrectableException {
		payload = new byte[dis.available()];
		dis.readFully(payload);
	}

	public SkylinkHeader getHeader() {
		return header;
	}

	public void setHeader(SkylinkHeader header) {
		this.header = header;
	}

	public byte[] getPayload() {
		return payload;
	}

	public void setPayload(byte[] payload) {
		this.payload = payload;
	}
}
