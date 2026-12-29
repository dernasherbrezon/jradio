package ru.r2cloud.jradio.rs18s;

import java.io.IOException;
import ru.r2cloud.jradio.util.LittleEndianDataInputStream;

public class DigitalMessage {

	private int id;
	private String text;

	public DigitalMessage() {
		// do nothing
	}

	public DigitalMessage(LittleEndianDataInputStream dis) throws IOException {
		id = dis.readUnsignedShort();
		StringBuilder buffer = new StringBuilder();
		int current;
		while (dis.available() > 0 && (current = dis.readUnsignedByte()) != 0) {
			buffer.append((char) current);
		}
		text = buffer.toString();
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getText() {
		return text;
	}

	public void setText(String text) {
		this.text = text;
	}

}
