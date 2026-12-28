package ru.r2cloud.jradio.cosmo;

import java.io.DataInputStream;
import java.io.IOException;

import ru.r2cloud.jradio.ax25.Ax25Beacon;
import ru.r2cloud.jradio.ccsds.PacketPrimaryHeader;
import ru.r2cloud.jradio.cute.SecondaryHeader;
import ru.r2cloud.jradio.fec.ccsds.UncorrectableException;
import ru.r2cloud.jradio.util.BitInputStream;

public class CosmoBeacon extends Ax25Beacon {

	private static final int APID_BEACON = 0x1C;

	private PacketPrimaryHeader primaryHeader;
	private SecondaryHeader secondaryHeader;
	private CosmoTelemetry telemetry;

	@Override
	public void readBeacon(DataInputStream dis) throws IOException, UncorrectableException {
		primaryHeader = new PacketPrimaryHeader(new BitInputStream(dis));
		if (primaryHeader.isSecondaryHeader()) {
			secondaryHeader = new SecondaryHeader(dis);
		}
		if (primaryHeader.getApplicationProcessId() == APID_BEACON) {
			telemetry = new CosmoTelemetry(dis);
		} else {
			// this will setup unknown payload
			super.readBeacon(dis);
		}
	}

	public PacketPrimaryHeader getPrimaryHeader() {
		return primaryHeader;
	}

	public void setPrimaryHeader(PacketPrimaryHeader primaryHeader) {
		this.primaryHeader = primaryHeader;
	}

	public SecondaryHeader getSecondaryHeader() {
		return secondaryHeader;
	}

	public void setSecondaryHeader(SecondaryHeader secondaryHeader) {
		this.secondaryHeader = secondaryHeader;
	}

	public CosmoTelemetry getTelemetry() {
		return telemetry;
	}

	public void setTelemetry(CosmoTelemetry telemetry) {
		this.telemetry = telemetry;
	}

}
