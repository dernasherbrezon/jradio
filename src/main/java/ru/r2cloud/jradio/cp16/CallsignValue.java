package ru.r2cloud.jradio.cp16;

import java.io.DataInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

import ru.r2cloud.jradio.util.StreamUtils;

public class CallsignValue {

	private String callsign;
	private int ssidNum;
	private long lastRx;

	public CallsignValue() {
		// do nothing
	}

	public CallsignValue(DataInputStream dis) throws IOException {
		byte[] callsignBytes = new byte[6];
		dis.readFully(callsignBytes);
		callsign = new String(callsignBytes, StandardCharsets.US_ASCII).trim();
		int ssidCharRaw = dis.readUnsignedByte();
		// workaround for the bug in the on-board ax25 code
		if (ssidCharRaw == 0) {
			ssidNum = 0;
		} else if (ssidCharRaw >= 'A') {
			ssidNum = ssidCharRaw - 'A';
		} else {
			ssidNum = ssidCharRaw - '0';
		}
		dis.skipBytes(1);
		lastRx = StreamUtils.readUnsignedInt(dis);
	}

	public String getCallsign() {
		return callsign;
	}

	public void setCallsign(String callsign) {
		this.callsign = callsign;
	}

	public long getLastRx() {
		return lastRx;
	}

	public void setLastRx(long lastRx) {
		this.lastRx = lastRx;
	}

	public int getSsidNum() {
		return ssidNum;
	}

	public void setSsidNum(int ssidNum) {
		this.ssidNum = ssidNum;
	}

}
