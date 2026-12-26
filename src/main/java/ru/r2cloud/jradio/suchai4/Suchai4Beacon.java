package ru.r2cloud.jradio.suchai4;

import java.io.DataInputStream;
import java.io.IOException;

import ru.r2cloud.jradio.csp.CspBeacon;
import ru.r2cloud.jradio.fec.ccsds.UncorrectableException;
import ru.r2cloud.jradio.util.StreamUtils;

public class Suchai4Beacon extends CspBeacon {

	private int nframe;
	private int type;
	private int node;
	private long ndata;

	private TemperatureData temperature;
	private AdsData ads;
	private EpsData eps;
	private StatusData status;
	private StringData string;
	private OpModeLog opModeLog;

	@Override
	public void readBeacon(DataInputStream dis) throws IOException, UncorrectableException {
		nframe = dis.readUnsignedShort();
		type = dis.readUnsignedByte();
		node = dis.readUnsignedByte();
		ndata = StreamUtils.readUnsignedInt(dis);
		switch (type) {
		case 10:
			temperature = new TemperatureData(dis);
			break;
		case 11:
			ads = new AdsData(dis);
			break;
		case 12:
			eps = new EpsData(dis);
			break;
		case 105:
			status = new StatusData(dis);
			break;
		case 14:
			string = new StringData(dis);
			break;
		case 15:
			opModeLog = new OpModeLog(dis);
			break;
		default:
			super.readBeacon(dis);
			break;
		}
	}

	public int getNframe() {
		return nframe;
	}

	public void setNframe(int nframe) {
		this.nframe = nframe;
	}

	public int getType() {
		return type;
	}

	public void setType(int type) {
		this.type = type;
	}

	public int getNode() {
		return node;
	}

	public void setNode(int node) {
		this.node = node;
	}

	public long getNdata() {
		return ndata;
	}

	public void setNdata(long ndata) {
		this.ndata = ndata;
	}

	public TemperatureData getTemperature() {
		return temperature;
	}

	public void setTemperature(TemperatureData temperature) {
		this.temperature = temperature;
	}

	public AdsData getAds() {
		return ads;
	}

	public void setAds(AdsData ads) {
		this.ads = ads;
	}

	public EpsData getEps() {
		return eps;
	}

	public void setEps(EpsData eps) {
		this.eps = eps;
	}

	public StatusData getStatus() {
		return status;
	}

	public void setStatus(StatusData status) {
		this.status = status;
	}

	public StringData getString() {
		return string;
	}

	public void setString(StringData string) {
		this.string = string;
	}

	public OpModeLog getOpModeLog() {
		return opModeLog;
	}

	public void setOpModeLog(OpModeLog opModeLog) {
		this.opModeLog = opModeLog;
	}

}
