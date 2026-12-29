package ru.r2cloud.jradio.rs18s;

import java.io.IOException;
import ru.r2cloud.jradio.util.LittleEndianDataInputStream;

public class Echo {

	private int magic;
	private ChatMessage chat;
	private byte[] data;

	public Echo() {
		// do nothing
	}

	public Echo(LittleEndianDataInputStream dis) throws IOException {
		magic = dis.readUnsignedByte();
		if (magic == 0xc2) {
			chat = new ChatMessage(dis);
		}
		if (magic != 0xc2) {
			data = new byte[dis.available()];
			dis.readFully(data);
		}
	}

	public int getMagic() {
		return magic;
	}

	public void setMagic(int magic) {
		this.magic = magic;
	}

	public ChatMessage getChat() {
		return chat;
	}

	public void setChat(ChatMessage chat) {
		this.chat = chat;
	}

	public byte[] getData() {
		return data;
	}

	public void setData(byte[] data) {
		this.data = data;
	}

}
