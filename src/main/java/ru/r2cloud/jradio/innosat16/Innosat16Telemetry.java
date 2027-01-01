package ru.r2cloud.jradio.innosat16;

import java.io.IOException;

import ru.r2cloud.jradio.util.LittleEndianDataInputStream;

public class Innosat16Telemetry {

	private int beaconId;
	private Innosat16Eps eps1;
	private Innosat16Eps eps2;
	private Innosat16Adcs adcs;
	private Innosat16Comm comm;

	public Innosat16Telemetry() {
		// do nothing
	}

	public Innosat16Telemetry(LittleEndianDataInputStream dis) throws IOException {
		beaconId = dis.readUnsignedByte();
		eps1 = new Innosat16Eps(dis);
		eps2 = new Innosat16Eps(dis);
		adcs = new Innosat16Adcs(dis);
		comm = new Innosat16Comm(dis);
	}

	public int getBeaconId() {
		return beaconId;
	}

	public void setBeaconId(int beaconId) {
		this.beaconId = beaconId;
	}

	public Innosat16Eps getEps1() {
		return eps1;
	}

	public void setEps1(Innosat16Eps eps1) {
		this.eps1 = eps1;
	}

	public Innosat16Eps getEps2() {
		return eps2;
	}

	public void setEps2(Innosat16Eps eps2) {
		this.eps2 = eps2;
	}

	public Innosat16Adcs getAdcs() {
		return adcs;
	}

	public void setAdcs(Innosat16Adcs adcs) {
		this.adcs = adcs;
	}

	public Innosat16Comm getComm() {
		return comm;
	}

	public void setComm(Innosat16Comm comm) {
		this.comm = comm;
	}

}
