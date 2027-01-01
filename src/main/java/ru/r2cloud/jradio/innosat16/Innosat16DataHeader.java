package ru.r2cloud.jradio.innosat16;

import java.io.IOException;

import ru.r2cloud.jradio.util.LittleEndianDataInputStream;

public class Innosat16DataHeader {

	private int packetId;
	private int packetSize;
	private int packetInfo;
	private int cmd;

	public Innosat16DataHeader() {
		// do nothing
	}

	public Innosat16DataHeader(LittleEndianDataInputStream dis) throws IOException {
		packetId = dis.readUnsignedShort();
		packetSize = dis.readUnsignedByte();
		packetInfo = dis.readUnsignedByte();
		cmd = dis.readUnsignedShort();
	}

	public int getPacketId() {
		return packetId;
	}

	public void setPacketId(int packetId) {
		this.packetId = packetId;
	}

	public int getPacketSize() {
		return packetSize;
	}

	public void setPacketSize(int packetSize) {
		this.packetSize = packetSize;
	}

	public int getPacketInfo() {
		return packetInfo;
	}

	public void setPacketInfo(int packetInfo) {
		this.packetInfo = packetInfo;
	}

	public int getCmd() {
		return cmd;
	}

	public void setCmd(int cmd) {
		this.cmd = cmd;
	}

}
