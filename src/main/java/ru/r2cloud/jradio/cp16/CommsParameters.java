package ru.r2cloud.jradio.cp16;

import java.io.DataInputStream;
import java.io.IOException;

public class CommsParameters {

	private long rxPackets;
	private long txPackets;
	private long rxBytes;
	private long txBytes;
	private CallsignValue callsign0;
	private CallsignValue callsign1;
	private CallsignValue callsign2;

	public CommsParameters() {
		// do nothing
	}

	public CommsParameters(DataInputStream dis) throws IOException {
		// raw counters are incorrectly populated on-board. The values below are lossy reconstruction
		rxPackets = (long) dis.readUnsignedShort() << 16;
		txPackets = (long) dis.readUnsignedShort() << 16;
		rxBytes = (long) dis.readUnsignedShort() << 16;
		txBytes = (long) dis.readUnsignedShort() << 16;
		callsign0 = new CallsignValue(dis);
		callsign1 = new CallsignValue(dis);
		callsign2 = new CallsignValue(dis);
	}

	public long getRxPackets() {
		return rxPackets;
	}

	public void setRxPackets(long rxPackets) {
		this.rxPackets = rxPackets;
	}

	public long getTxPackets() {
		return txPackets;
	}

	public void setTxPackets(long txPackets) {
		this.txPackets = txPackets;
	}

	public long getRxBytes() {
		return rxBytes;
	}

	public void setRxBytes(long rxBytes) {
		this.rxBytes = rxBytes;
	}

	public long getTxBytes() {
		return txBytes;
	}

	public void setTxBytes(long txBytes) {
		this.txBytes = txBytes;
	}

	public CallsignValue getCallsign0() {
		return callsign0;
	}

	public void setCallsign0(CallsignValue callsign0) {
		this.callsign0 = callsign0;
	}

	public CallsignValue getCallsign1() {
		return callsign1;
	}

	public void setCallsign1(CallsignValue callsign1) {
		this.callsign1 = callsign1;
	}

	public CallsignValue getCallsign2() {
		return callsign2;
	}

	public void setCallsign2(CallsignValue callsign2) {
		this.callsign2 = callsign2;
	}

}
