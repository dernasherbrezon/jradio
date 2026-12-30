package ru.r2cloud.jradio.foresail1p;

import java.io.DataInputStream;
import java.io.IOException;

import ru.r2cloud.jradio.util.StreamUtils;

public class Event {

	private long timestamp;
	private int rid;
	private byte[] info;

	public Event() {
		// do nothing
	}

	public Event(DataInputStream dis) throws IOException {
		timestamp = StreamUtils.readUnsignedInt(dis);
		rid = dis.readUnsignedShort();
		info = new byte[dis.available()];
		dis.readFully(info);
	}

	public long getTimestamp() {
		return timestamp;
	}

	public void setTimestamp(long timestamp) {
		this.timestamp = timestamp;
	}

	public int getRid() {
		return rid;
	}

	public void setRid(int rid) {
		this.rid = rid;
	}

	public byte[] getInfo() {
		return info;
	}

	public void setInfo(byte[] info) {
		this.info = info;
	}

}
