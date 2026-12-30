package ru.r2cloud.jradio.foresail1p;

import java.io.DataInputStream;
import java.io.IOException;

public class PusHeader {

	private int packetId;
	private int sequence;
	private int length;
	private int secondaryHeader;
	private int serviceType;
	private int serviceSubtype;

	public PusHeader() {
		// do nothing
	}

	public PusHeader(DataInputStream dis) throws IOException {
		packetId = dis.readUnsignedShort();
		sequence = dis.readUnsignedShort();
		length = dis.readUnsignedShort();
		secondaryHeader = dis.readUnsignedByte();
		serviceType = dis.readUnsignedByte();
		serviceSubtype = dis.readUnsignedByte();
	}

	public int getPacketId() {
		return packetId;
	}

	public void setPacketId(int packetId) {
		this.packetId = packetId;
	}

	public int getSequence() {
		return sequence;
	}

	public void setSequence(int sequence) {
		this.sequence = sequence;
	}

	public int getLength() {
		return length;
	}

	public void setLength(int length) {
		this.length = length;
	}

	public int getSecondaryHeader() {
		return secondaryHeader;
	}

	public void setSecondaryHeader(int secondaryHeader) {
		this.secondaryHeader = secondaryHeader;
	}

	public int getServiceType() {
		return serviceType;
	}

	public void setServiceType(int serviceType) {
		this.serviceType = serviceType;
	}

	public int getServiceSubtype() {
		return serviceSubtype;
	}

	public void setServiceSubtype(int serviceSubtype) {
		this.serviceSubtype = serviceSubtype;
	}

}
