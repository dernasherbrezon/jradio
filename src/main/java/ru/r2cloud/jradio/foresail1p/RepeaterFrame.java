package ru.r2cloud.jradio.foresail1p;

import java.io.DataInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

import ru.r2cloud.jradio.ax25.Header;
import ru.r2cloud.jradio.ax25.UFrameControlType;
import ru.r2cloud.jradio.fec.ccsds.UncorrectableException;

public class RepeaterFrame {

	private Header header;
	private String payload;
	private int fcs;

	public RepeaterFrame() {
		// do nothing
	}

	public RepeaterFrame(DataInputStream dis) throws IOException, UncorrectableException {
		header = new Header(dis);
		if (!UFrameControlType.UI.equals(header.getuControlType()) || header.getPid() != 0xF0) {
			throw new UncorrectableException("unsupported repeater frame");
		}
		if (dis.available() < 2) {
			throw new EOFException();
		}
		byte[] payloadBytes = new byte[dis.available() - 2];
		dis.readFully(payloadBytes);
		payload = new String(payloadBytes, StandardCharsets.US_ASCII);
		// only the second byte is correct due to an onboard bug. use skylink frame CRC to validate the frame
		fcs = dis.readUnsignedShort();
	}

	public Header getHeader() {
		return header;
	}

	public void setHeader(Header header) {
		this.header = header;
	}

	public String getPayload() {
		return payload;
	}

	public void setPayload(String payload) {
		this.payload = payload;
	}

	public int getFcs() {
		return fcs;
	}

	public void setFcs(int fcs) {
		this.fcs = fcs;
	}

}
