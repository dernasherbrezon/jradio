package ru.r2cloud.jradio.kostka;

import java.io.DataInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

import ru.r2cloud.jradio.ax25.AddressSubfield;
import ru.r2cloud.jradio.ax25.Ax25Beacon;
import ru.r2cloud.jradio.ax25.FrameType;
import ru.r2cloud.jradio.ax25.Header;
import ru.r2cloud.jradio.ax25.UFrameControlType;
import ru.r2cloud.jradio.fec.ccsds.UncorrectableException;

public class KostkaBeacon extends Ax25Beacon {

	private static final String DIGI_CALLSIGN_PREFIX = "OK0K";

	private String digiMessage;

	private Obc obc;
	private Mrg mrg;
	private Sol sol;
	private Eps eps;
	private Atr atr;
	private Imu imu;
	private String message;

	@Override
	public void readBeacon(DataInputStream dis) throws IOException, UncorrectableException {
		Header header = getHeader();
		byte[] payloadBytes = new byte[dis.available()];
		dis.readFully(payloadBytes);
		String payload = new String(payloadBytes, StandardCharsets.UTF_8);
		AddressSubfield repeater = header.getRepeaterAddress();
		if (repeater != null && repeater.getCallsign().startsWith(DIGI_CALLSIGN_PREFIX)) {
			digiMessage = payload;
			return;
		}
		if (header.getFrameType() == FrameType.I || header.getuControlType() == UFrameControlType.UI) {
			readTelemetry(payload);
		} else {
			readBeacon(dis);
		}
	}

	private void readTelemetry(String info) throws UncorrectableException {
		int end = info.indexOf(0);
		String text = end == -1 ? info : info.substring(0, end);
		String[] fields = text.split(",", -1);
		// the trailing comma doesn't start a new field
		int length = fields.length;
		if (fields[length - 1].isEmpty()) {
			length--;
		}
		String prefix = length > 0 ? fields[0] : "";
		fields = Arrays.copyOf(fields, length);
		String[] values = Arrays.copyOfRange(fields, Math.min(1, length), length);
		// new beacon format starts with a prefix, legacy format is recognized by the number of fields
		switch (prefix) {
		case "OBC":
			obc = new Obc(require(values, Obc.LENGTH));
			break;
		case "MRG":
			mrg = new Mrg(require(values, Mrg.LENGTH));
			break;
		case "SOL":
			sol = new Sol(require(values, Sol.LENGTH));
			break;
		case "EPS":
			eps = new Eps(require(values, Eps.LENGTH));
			break;
		case "ATR":
			atr = new Atr(require(values, Atr.LENGTH));
			break;
		case "IMU":
			imu = new Imu(require(values, Imu.LENGTH));
			break;
		default:
			readLegacyTelemetry(fields, text);
			break;
		}
	}

	private void readLegacyTelemetry(String[] fields, String text) throws UncorrectableException {
		switch (fields.length) {
		case Obc.LEGACY_LENGTH:
			obc = new Obc(require(fields, Obc.LEGACY_LENGTH));
			break;
		case Mrg.LENGTH + 1:
			// the first field is the "U" prefix
			mrg = new Mrg(require(Arrays.copyOfRange(fields, 1, fields.length), Mrg.LENGTH));
			break;
		case Sol.LENGTH:
			sol = new Sol(require(fields, Sol.LENGTH));
			break;
		case Eps.LEGACY_LENGTH:
			eps = new Eps(require(fields, Eps.LEGACY_LENGTH));
			break;
		default:
			message = text;
			break;
		}
	}

	private static String[] require(String[] values, int length) throws UncorrectableException {
		if (values.length != length) {
			throw new UncorrectableException("invalid number of fields: " + values.length + " expected: " + length);
		}
		return values;
	}

	public String getDigiMessage() {
		return digiMessage;
	}

	public void setDigiMessage(String digiMessage) {
		this.digiMessage = digiMessage;
	}

	public Obc getObc() {
		return obc;
	}

	public void setObc(Obc obc) {
		this.obc = obc;
	}

	public Mrg getMrg() {
		return mrg;
	}

	public void setMrg(Mrg mrg) {
		this.mrg = mrg;
	}

	public Sol getSol() {
		return sol;
	}

	public void setSol(Sol sol) {
		this.sol = sol;
	}

	public Eps getEps() {
		return eps;
	}

	public void setEps(Eps eps) {
		this.eps = eps;
	}

	public Atr getAtr() {
		return atr;
	}

	public void setAtr(Atr atr) {
		this.atr = atr;
	}

	public Imu getImu() {
		return imu;
	}

	public void setImu(Imu imu) {
		this.imu = imu;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

}
