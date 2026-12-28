package ru.r2cloud.jradio.cp16;

import java.io.DataInputStream;
import java.io.IOException;

import ru.r2cloud.jradio.ax25.Ax25Beacon;
import ru.r2cloud.jradio.ax25.Header;
import ru.r2cloud.jradio.ax25.UFrameControlType;
import ru.r2cloud.jradio.fec.ccsds.UncorrectableException;

public class Cp16Beacon extends Ax25Beacon {

	private static final int PID_IP = 0xCC;

	private Temperature temparature;
	private Power power;
	private SidePanel negX;
	private SidePanel posX;
	private SidePanel negY;
	private SidePanel posY;
	private int negZTemp;
	private FlightSoftwareTelemetry flightSoftwareTelem;
	private CommsParameters commsParameters;
	private Carp carp;
	private Owl owl;
	private ImuData imuData;
	private Camera camera;

	@Override
	public void readBeacon(DataInputStream dis) throws IOException, UncorrectableException {
		Header header = getHeader();
		if (!UFrameControlType.UI.equals(header.getuControlType()) || header.getPid() != PID_IP) {
			// keep other frames as raw payload
			super.readBeacon(dis);
			return;
		}
		// skip ipv4 and udp header
		dis.skipBytes(29);
		temparature = new Temperature(dis);
		power = new Power(dis);
		negX = new SidePanel(dis);
		posX = new SidePanel(dis);
		negY = new SidePanel(dis);
		posY = new SidePanel(dis);
		negZTemp = dis.readUnsignedByte();
		flightSoftwareTelem = new FlightSoftwareTelemetry(dis);
		commsParameters = new CommsParameters(dis);
		carp = new Carp(dis);
		owl = new Owl(dis);
		imuData = new ImuData(dis);
		camera = new Camera(dis);
	}

	public Temperature getTemparature() {
		return temparature;
	}

	public void setTemparature(Temperature temparature) {
		this.temparature = temparature;
	}

	public Power getPower() {
		return power;
	}

	public void setPower(Power power) {
		this.power = power;
	}

	public SidePanel getNegX() {
		return negX;
	}

	public void setNegX(SidePanel negX) {
		this.negX = negX;
	}

	public SidePanel getPosX() {
		return posX;
	}

	public void setPosX(SidePanel posX) {
		this.posX = posX;
	}

	public SidePanel getNegY() {
		return negY;
	}

	public void setNegY(SidePanel negY) {
		this.negY = negY;
	}

	public SidePanel getPosY() {
		return posY;
	}

	public void setPosY(SidePanel posY) {
		this.posY = posY;
	}

	public int getNegZTemp() {
		return negZTemp;
	}

	public void setNegZTemp(int negZTemp) {
		this.negZTemp = negZTemp;
	}

	public FlightSoftwareTelemetry getFlightSoftwareTelem() {
		return flightSoftwareTelem;
	}

	public void setFlightSoftwareTelem(FlightSoftwareTelemetry flightSoftwareTelem) {
		this.flightSoftwareTelem = flightSoftwareTelem;
	}

	public CommsParameters getCommsParameters() {
		return commsParameters;
	}

	public void setCommsParameters(CommsParameters commsParameters) {
		this.commsParameters = commsParameters;
	}

	public Carp getCarp() {
		return carp;
	}

	public void setCarp(Carp carp) {
		this.carp = carp;
	}

	public Owl getOwl() {
		return owl;
	}

	public void setOwl(Owl owl) {
		this.owl = owl;
	}

	public ImuData getImuData() {
		return imuData;
	}

	public void setImuData(ImuData imuData) {
		this.imuData = imuData;
	}

	public Camera getCamera() {
		return camera;
	}

	public void setCamera(Camera camera) {
		this.camera = camera;
	}

}
