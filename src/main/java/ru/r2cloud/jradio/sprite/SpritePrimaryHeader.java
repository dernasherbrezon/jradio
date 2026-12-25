package ru.r2cloud.jradio.sprite;

import java.io.DataInputStream;
import java.io.IOException;

import ru.r2cloud.jradio.util.BitInputStream;

// CCSDS primary header where the APID is split into "stored data" flag and 10-bit id
public class SpritePrimaryHeader {

	private int ccsdsVersion;
	private int packetType;
	private boolean secondaryHeader;
	private boolean storedData;
	private int applicationProcessId;
	private int groupingFlag;
	private int sequenceCount;
	private int packetLength;

	public SpritePrimaryHeader() {
		// do nothing
	}

	public SpritePrimaryHeader(DataInputStream dis) throws IOException {
		BitInputStream bis = new BitInputStream(dis);
		ccsdsVersion = bis.readUnsignedInt(3);
		packetType = bis.readUnsignedInt(1);
		secondaryHeader = bis.readBoolean();
		storedData = bis.readBoolean();
		applicationProcessId = bis.readUnsignedInt(10);
		groupingFlag = bis.readUnsignedInt(2);
		sequenceCount = bis.readUnsignedInt(14);
		packetLength = bis.readUnsignedInt(16);
	}

	public int getCcsdsVersion() {
		return ccsdsVersion;
	}

	public void setCcsdsVersion(int ccsdsVersion) {
		this.ccsdsVersion = ccsdsVersion;
	}

	public int getPacketType() {
		return packetType;
	}

	public void setPacketType(int packetType) {
		this.packetType = packetType;
	}

	public boolean isSecondaryHeader() {
		return secondaryHeader;
	}

	public void setSecondaryHeader(boolean secondaryHeader) {
		this.secondaryHeader = secondaryHeader;
	}

	public boolean isStoredData() {
		return storedData;
	}

	public void setStoredData(boolean storedData) {
		this.storedData = storedData;
	}

	public int getApplicationProcessId() {
		return applicationProcessId;
	}

	public void setApplicationProcessId(int applicationProcessId) {
		this.applicationProcessId = applicationProcessId;
	}

	public int getGroupingFlag() {
		return groupingFlag;
	}

	public void setGroupingFlag(int groupingFlag) {
		this.groupingFlag = groupingFlag;
	}

	public int getSequenceCount() {
		return sequenceCount;
	}

	public void setSequenceCount(int sequenceCount) {
		this.sequenceCount = sequenceCount;
	}

	public int getPacketLength() {
		return packetLength;
	}

	public void setPacketLength(int packetLength) {
		this.packetLength = packetLength;
	}
}
