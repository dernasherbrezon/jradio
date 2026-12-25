package ru.r2cloud.jradio.sprite;

import java.io.DataInputStream;
import java.io.IOException;

import ru.r2cloud.jradio.ax25.Ax25Beacon;
import ru.r2cloud.jradio.ccsds.PacketPrimaryHeader;
import ru.r2cloud.jradio.cute.SecondaryHeader;
import ru.r2cloud.jradio.fec.ccsds.UncorrectableException;
import ru.r2cloud.jradio.util.BitInputStream;

public class SpriteBeacon extends Ax25Beacon {

	private static final int APID_SW_STAT = 1;

	private PacketPrimaryHeader primary;
	private SecondaryHeader secondary;
	private SpriteSwStat swStat;
	private byte[] unknownPayload;

	@Override
	public void readBeacon(DataInputStream dis) throws IOException, UncorrectableException {
		BitInputStream bis = new BitInputStream(dis);
		primary = new PacketPrimaryHeader(bis);
		if (primary.isSecondaryHeader()) {
			secondary = new SecondaryHeader(dis);
		}
		if (primary.getApplicationProcessId() == APID_SW_STAT) {
			swStat = new SpriteSwStat(dis);
		} else {
			unknownPayload = new byte[dis.available()];
			dis.readFully(unknownPayload);
		}
	}

	public PacketPrimaryHeader getPrimary() {
		return primary;
	}
	
	public void setPrimary(PacketPrimaryHeader primary) {
		this.primary = primary;
	}

	public SecondaryHeader getSecondary() {
		return secondary;
	}

	public void setSecondary(SecondaryHeader secondary) {
		this.secondary = secondary;
	}

	public SpriteSwStat getSwStat() {
		return swStat;
	}

	public void setSwStat(SpriteSwStat swStat) {
		this.swStat = swStat;
	}

	public byte[] getUnknownPayload() {
		return unknownPayload;
	}

	public void setUnknownPayload(byte[] unknownPayload) {
		this.unknownPayload = unknownPayload;
	}
}
