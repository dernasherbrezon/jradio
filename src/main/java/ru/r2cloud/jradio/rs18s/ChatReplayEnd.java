package ru.r2cloud.jradio.rs18s;

import java.io.IOException;
import ru.r2cloud.jradio.util.LittleEndianDataInputStream;

public class ChatReplayEnd {

	private int count;
	private int more;
	private ChatKey last;

	public ChatReplayEnd() {
		// do nothing
	}

	public ChatReplayEnd(LittleEndianDataInputStream dis) throws IOException {
		count = dis.readUnsignedByte();
		more = dis.readUnsignedByte();
		last = new ChatKey(dis);
	}

	public int getCount() {
		return count;
	}

	public void setCount(int count) {
		this.count = count;
	}

	public int getMore() {
		return more;
	}

	public void setMore(int more) {
		this.more = more;
	}

	public ChatKey getLast() {
		return last;
	}

	public void setLast(ChatKey last) {
		this.last = last;
	}

}
