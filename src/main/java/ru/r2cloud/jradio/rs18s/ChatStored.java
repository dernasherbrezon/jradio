package ru.r2cloud.jradio.rs18s;

import java.io.IOException;
import ru.r2cloud.jradio.util.LittleEndianDataInputStream;

public class ChatStored {

	private ChatKey key;
	private long storedTime;
	private int magic;
	private ChatMessage chat;

	public ChatStored() {
		// do nothing
	}

	public ChatStored(LittleEndianDataInputStream dis) throws IOException {
		key = new ChatKey(dis);
		storedTime = dis.readUnsignedInt();
		magic = dis.readUnsignedByte();
		if (magic == 0xc2) {
			chat = new ChatMessage(dis);
		}
	}

	public ChatKey getKey() {
		return key;
	}

	public void setKey(ChatKey key) {
		this.key = key;
	}

	public long getStoredTime() {
		return storedTime;
	}

	public void setStoredTime(long storedTime) {
		this.storedTime = storedTime;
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

}
