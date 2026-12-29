package ru.r2cloud.jradio.rs18s;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import ru.r2cloud.jradio.util.LittleEndianDataInputStream;

/**
 * yksa-chat format 2 (chat_body)
 */
public class ChatMessage {

	private int sequence;
	private int fromLength;
	private int toLength;
	private String fromCall;
	private String toCall;
	private String text;

	public ChatMessage() {
		// do nothing
	}

	public ChatMessage(LittleEndianDataInputStream dis) throws IOException {
		sequence = dis.readUnsignedShort();
		fromLength = dis.readUnsignedByte();
		toLength = dis.readUnsignedByte();
		byte[] rawFromCall = new byte[fromLength];
		dis.readFully(rawFromCall);
		fromCall = new String(rawFromCall, StandardCharsets.UTF_8);
		byte[] rawToCall = new byte[toLength];
		dis.readFully(rawToCall);
		toCall = new String(rawToCall, StandardCharsets.UTF_8);
		byte[] rawText = new byte[dis.available()];
		dis.readFully(rawText);
		text = new String(rawText, StandardCharsets.UTF_8);
	}

	public int getSequence() {
		return sequence;
	}

	public void setSequence(int sequence) {
		this.sequence = sequence;
	}

	public int getFromLength() {
		return fromLength;
	}

	public void setFromLength(int fromLength) {
		this.fromLength = fromLength;
	}

	public int getToLength() {
		return toLength;
	}

	public void setToLength(int toLength) {
		this.toLength = toLength;
	}

	public String getFromCall() {
		return fromCall;
	}

	public void setFromCall(String fromCall) {
		this.fromCall = fromCall;
	}

	public String getToCall() {
		return toCall;
	}

	public void setToCall(String toCall) {
		this.toCall = toCall;
	}

	public String getText() {
		return text;
	}

	public void setText(String text) {
		this.text = text;
	}

}
