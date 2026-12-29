package ru.r2cloud.jradio.rs18s;

import java.io.IOException;
import ru.r2cloud.jradio.util.LittleEndianDataInputStream;

public class PacketHeader {

	private int type;
	private int sender;
	private int receiver;
	private int length;

	public PacketHeader() {
		// do nothing
	}

	public PacketHeader(LittleEndianDataInputStream dis) throws IOException {
		type = dis.readUnsignedShort();
		sender = dis.readUnsignedShort();
		receiver = dis.readUnsignedShort();
		length = dis.readUnsignedShort();
	}

	public int getType() {
		return type;
	}

	public void setType(int type) {
		this.type = type;
	}

	public int getSender() {
		return sender;
	}

	public void setSender(int sender) {
		this.sender = sender;
	}

	public int getReceiver() {
		return receiver;
	}

	public void setReceiver(int receiver) {
		this.receiver = receiver;
	}

	public int getLength() {
		return length;
	}

	public void setLength(int length) {
		this.length = length;
	}

}
