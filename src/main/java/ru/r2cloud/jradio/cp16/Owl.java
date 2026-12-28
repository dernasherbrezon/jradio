package ru.r2cloud.jradio.cp16;

import java.io.DataInputStream;
import java.io.IOException;

public class Owl {

	private int owlLatestRadioCfg;
	private int owlLastRxActionCmd;
	private int owlRssiLatest;
	private int owlSnrLatest;
	private int owlVarByte1;
	private int owlVarByte2;
	private int owlVarByte3;
	private int owlVarByte4;

	public Owl() {
		// do nothing
	}

	public Owl(DataInputStream dis) throws IOException {
		owlLatestRadioCfg = dis.readUnsignedByte();
		owlLastRxActionCmd = dis.readUnsignedByte();
		owlRssiLatest = dis.readUnsignedByte();
		owlSnrLatest = dis.readByte();
		owlVarByte1 = dis.readUnsignedByte();
		owlVarByte2 = dis.readUnsignedByte();
		owlVarByte3 = dis.readUnsignedByte();
		owlVarByte4 = dis.readUnsignedByte();
	}

	public int getOwlLatestRadioCfg() {
		return owlLatestRadioCfg;
	}

	public void setOwlLatestRadioCfg(int owlLatestRadioCfg) {
		this.owlLatestRadioCfg = owlLatestRadioCfg;
	}

	public int getOwlLastRxActionCmd() {
		return owlLastRxActionCmd;
	}

	public void setOwlLastRxActionCmd(int owlLastRxActionCmd) {
		this.owlLastRxActionCmd = owlLastRxActionCmd;
	}

	public int getOwlRssiLatest() {
		return owlRssiLatest;
	}

	public void setOwlRssiLatest(int owlRssiLatest) {
		this.owlRssiLatest = owlRssiLatest;
	}

	public int getOwlSnrLatest() {
		return owlSnrLatest;
	}

	public void setOwlSnrLatest(int owlSnrLatest) {
		this.owlSnrLatest = owlSnrLatest;
	}

	public int getOwlVarByte1() {
		return owlVarByte1;
	}

	public void setOwlVarByte1(int owlVarByte1) {
		this.owlVarByte1 = owlVarByte1;
	}

	public int getOwlVarByte2() {
		return owlVarByte2;
	}

	public void setOwlVarByte2(int owlVarByte2) {
		this.owlVarByte2 = owlVarByte2;
	}

	public int getOwlVarByte3() {
		return owlVarByte3;
	}

	public void setOwlVarByte3(int owlVarByte3) {
		this.owlVarByte3 = owlVarByte3;
	}

	public int getOwlVarByte4() {
		return owlVarByte4;
	}

	public void setOwlVarByte4(int owlVarByte4) {
		this.owlVarByte4 = owlVarByte4;
	}

}
