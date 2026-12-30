package ru.r2cloud.jradio.spirone;

import java.io.DataInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

import ru.r2cloud.jradio.ax25.Ax25Beacon;
import ru.r2cloud.jradio.csp.Header;
import ru.r2cloud.jradio.fec.ccsds.UncorrectableException;

public class SpironeBeacon extends Ax25Beacon {

	private static final String START_ID = "SPI>";
	private static final String END_ID = "<RONE";
	// offsets are relative to the end of AX.25 header
	private static final int SIMPLE_END_ID_OFFSET = 43;
	private static final int SIMPLE_LENGTH = SIMPLE_END_ID_OFFSET + 5;
	private static final int FULL_LENGTH = 159;

	private Header cspHeader;
	private SimpleBeacon simpleBeacon;
	private FullBeacon fullBeacon;

	@Override
	public void readBeacon(DataInputStream dis) throws IOException, UncorrectableException {
		boolean simple = isSimple(dis);
		int expectedLength = simple ? SIMPLE_LENGTH : FULL_LENGTH;
		if (dis.available() < expectedLength) {
			throw new UncorrectableException("not enough data. expected: " + expectedLength + " got: " + dis.available());
		}
		cspHeader = new Header(dis);
		assertId(dis, START_ID);
		if (simple) {
			simpleBeacon = new SimpleBeacon(dis);
		} else {
			fullBeacon = new FullBeacon(dis);
		}
		assertId(dis, END_ID);
	}

	private static boolean isSimple(DataInputStream dis) throws IOException {
		if (dis.available() < SIMPLE_LENGTH) {
			return false;
		}
		dis.mark(SIMPLE_LENGTH);
		dis.skipBytes(SIMPLE_END_ID_OFFSET);
		byte[] id = new byte[END_ID.length()];
		dis.readFully(id);
		dis.reset();
		return END_ID.equals(new String(id, StandardCharsets.US_ASCII));
	}

	private static void assertId(DataInputStream dis, String expected) throws IOException, UncorrectableException {
		byte[] id = new byte[expected.length()];
		dis.readFully(id);
		String actual = new String(id, StandardCharsets.US_ASCII);
		if (!expected.equals(actual)) {
			throw new UncorrectableException("invalid id. expected: " + expected + " got: " + actual);
		}
	}

	public Header getCspHeader() {
		return cspHeader;
	}

	public void setCspHeader(Header cspHeader) {
		this.cspHeader = cspHeader;
	}

	public SimpleBeacon getSimpleBeacon() {
		return simpleBeacon;
	}

	public void setSimpleBeacon(SimpleBeacon simpleBeacon) {
		this.simpleBeacon = simpleBeacon;
	}

	public FullBeacon getFullBeacon() {
		return fullBeacon;
	}

	public void setFullBeacon(FullBeacon fullBeacon) {
		this.fullBeacon = fullBeacon;
	}
}
