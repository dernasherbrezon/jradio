package ru.r2cloud.jradio.foresail1p;

import java.io.DataInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

public class SkylinkHeader {

	private int protocolVersion;
	private String identity;
	private int vc;
	private boolean arqOn;
	private boolean authenticated;
	private boolean crc;
	private int sequenceControl;
	private int sequenceNumber;
	private byte[] extensions;

	public SkylinkHeader() {
		// do nothing
	}

	public SkylinkHeader(DataInputStream dis) throws IOException {
		int raw = dis.readUnsignedByte();
		protocolVersion = (raw >> 3);
		int identityLength = raw & 0b111;
		byte[] identityBytes = new byte[identityLength];
		dis.readFully(identityBytes);
		identity = new String(identityBytes, StandardCharsets.US_ASCII);
		raw = dis.readUnsignedByte();
		vc = raw & 0b11;
		arqOn = ((raw >> 2) & 0b1) > 0;
		authenticated = ((raw >> 3) & 0b1) > 0;
		crc = ((raw >> 4) & 0b1) > 0;
		sequenceControl = (raw >> 5) & 0b11;
		sequenceNumber = dis.readUnsignedShort();
		int extensionsLength = dis.readUnsignedByte();
		if (extensionsLength > 0) {
			// do not parse for now
			extensions = new byte[extensionsLength];
			dis.readFully(extensions);
		}
	}

	public int getProtocolVersion() {
		return protocolVersion;
	}

	public void setProtocolVersion(int protocolVersion) {
		this.protocolVersion = protocolVersion;
	}

	public String getIdentity() {
		return identity;
	}

	public void setIdentity(String identity) {
		this.identity = identity;
	}

	public int getVc() {
		return vc;
	}

	public void setVc(int vc) {
		this.vc = vc;
	}

	public boolean isArqOn() {
		return arqOn;
	}

	public void setArqOn(boolean arqOn) {
		this.arqOn = arqOn;
	}

	public boolean isAuthenticated() {
		return authenticated;
	}

	public void setAuthenticated(boolean authenticated) {
		this.authenticated = authenticated;
	}

	public boolean isCrc() {
		return crc;
	}

	public void setCrc(boolean crc) {
		this.crc = crc;
	}

	public int getSequenceControl() {
		return sequenceControl;
	}

	public void setSequenceControl(int sequenceControl) {
		this.sequenceControl = sequenceControl;
	}

	public int getSequenceNumber() {
		return sequenceNumber;
	}

	public void setSequenceNumber(int sequenceNumber) {
		this.sequenceNumber = sequenceNumber;
	}

	public byte[] getExtensions() {
		return extensions;
	}

	public void setExtensions(byte[] extensions) {
		this.extensions = extensions;
	}

}
