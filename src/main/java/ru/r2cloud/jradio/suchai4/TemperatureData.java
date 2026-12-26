package ru.r2cloud.jradio.suchai4;

import java.io.DataInputStream;
import java.io.IOException;

import ru.r2cloud.jradio.util.StreamUtils;

public class TemperatureData {

	private long index;
	private long timestamp;
	private short obcTemp1;
	private short obcTemp2;
	private short obcTemp3;
	private short epsTemp1;
	private short epsTemp2;
	private short epsTemp3;
	private short epsTemp4;
	private short batTemp1;
	private short batTemp2;
	private short padding;

	public TemperatureData() {
		// do nothing
	}

	public TemperatureData(DataInputStream dis) throws IOException {
		index = StreamUtils.readUnsignedInt(dis);
		timestamp = StreamUtils.readUnsignedInt(dis);
		obcTemp1 = dis.readShort();
		obcTemp2 = dis.readShort();
		obcTemp3 = dis.readShort();
		epsTemp1 = dis.readShort();
		epsTemp2 = dis.readShort();
		epsTemp3 = dis.readShort();
		epsTemp4 = dis.readShort();
		batTemp1 = dis.readShort();
		batTemp2 = dis.readShort();
		padding = dis.readShort();
	}

	public long getIndex() {
		return index;
	}

	public void setIndex(long index) {
		this.index = index;
	}

	public long getTimestamp() {
		return timestamp;
	}

	public void setTimestamp(long timestamp) {
		this.timestamp = timestamp;
	}

	public short getObcTemp1() {
		return obcTemp1;
	}

	public void setObcTemp1(short obcTemp1) {
		this.obcTemp1 = obcTemp1;
	}

	public short getObcTemp2() {
		return obcTemp2;
	}

	public void setObcTemp2(short obcTemp2) {
		this.obcTemp2 = obcTemp2;
	}

	public short getObcTemp3() {
		return obcTemp3;
	}

	public void setObcTemp3(short obcTemp3) {
		this.obcTemp3 = obcTemp3;
	}

	public short getEpsTemp1() {
		return epsTemp1;
	}

	public void setEpsTemp1(short epsTemp1) {
		this.epsTemp1 = epsTemp1;
	}

	public short getEpsTemp2() {
		return epsTemp2;
	}

	public void setEpsTemp2(short epsTemp2) {
		this.epsTemp2 = epsTemp2;
	}

	public short getEpsTemp3() {
		return epsTemp3;
	}

	public void setEpsTemp3(short epsTemp3) {
		this.epsTemp3 = epsTemp3;
	}

	public short getEpsTemp4() {
		return epsTemp4;
	}

	public void setEpsTemp4(short epsTemp4) {
		this.epsTemp4 = epsTemp4;
	}

	public short getBatTemp1() {
		return batTemp1;
	}

	public void setBatTemp1(short batTemp1) {
		this.batTemp1 = batTemp1;
	}

	public short getBatTemp2() {
		return batTemp2;
	}

	public void setBatTemp2(short batTemp2) {
		this.batTemp2 = batTemp2;
	}

	public short getPadding() {
		return padding;
	}

	public void setPadding(short padding) {
		this.padding = padding;
	}

}
