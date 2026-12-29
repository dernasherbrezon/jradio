package ru.r2cloud.jradio.rs18s;

import java.io.IOException;
import ru.r2cloud.jradio.util.LittleEndianDataInputStream;

/**
 * Ordering key of a chat message
 */
public class ChatKey {

	private long sequence;
	private int page;
	private int offset;

	public ChatKey() {
		// do nothing
	}

	public ChatKey(LittleEndianDataInputStream dis) throws IOException {
		sequence = dis.readUnsignedInt();
		page = dis.readUnsignedByte();
		offset = dis.readUnsignedByte();
	}

	public long getSequence() {
		return sequence;
	}

	public void setSequence(long sequence) {
		this.sequence = sequence;
	}

	public int getPage() {
		return page;
	}

	public void setPage(int page) {
		this.page = page;
	}

	public int getOffset() {
		return offset;
	}

	public void setOffset(int offset) {
		this.offset = offset;
	}

}
