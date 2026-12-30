package ru.r2cloud.jradio.foresail1p;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;

import ru.r2cloud.jradio.fec.ccsds.UncorrectableException;

public class Foresail1pBeacon extends SkylinkFrame {

	private static final int TRAILER_FIELD_LENGTH = 4;

	private PusHeader pusHeader;
	private ObcHousekeeping obcHousekeeping;
	private EpsHousekeeping epsHousekeeping;
	private UhfHousekeeping uhfHousekeeping;
	private AdcsHousekeeping adcsHousekeeping;
	private Event event;
	private RepeaterFrame repeater;
	private byte[] auth;
	private byte[] frameCrc;

	@Override
	public void readBeacon(DataInputStream dis) throws IOException, UncorrectableException {
		byte[] data = new byte[dis.available()];
		dis.readFully(data);

		int authLength = getHeader().isAuthenticated() ? TRAILER_FIELD_LENGTH : 0;
		int crcLength = getHeader().isCrc() ? TRAILER_FIELD_LENGTH : 0;
		int bodyLength = data.length - authLength - crcLength;
		if (bodyLength < 0) {
			throw new EOFException();
		}
		if (authLength > 0) {
			auth = Arrays.copyOfRange(data, bodyLength, bodyLength + authLength);
		}
		if (crcLength > 0) {
			frameCrc = Arrays.copyOfRange(data, bodyLength + authLength, data.length);
		}

		byte[] body = Arrays.copyOf(data, bodyLength);
		DataInputStream bodyStream = new DataInputStream(new ByteArrayInputStream(body));
		switch (getHeader().getVc()) {
		case 0:
		case 1:
			readPus(bodyStream);
			break;
		case 3:
			repeater = new RepeaterFrame(bodyStream);
			break;
		default:
			setPayload(body);
			break;
		}
	}

	private void readPus(DataInputStream dis) throws IOException {
		pusHeader = new PusHeader(dis);
		int subtype = pusHeader.getServiceSubtype();
		if (pusHeader.getServiceType() == 3) {
			switch (subtype) {
			case 2:
				obcHousekeeping = new ObcHousekeeping(dis);
				return;
			case 3:
				epsHousekeeping = new EpsHousekeeping(dis);
				return;
			case 4:
				uhfHousekeeping = new UhfHousekeeping(dis);
				return;
			case 5:
				adcsHousekeeping = new AdcsHousekeeping(dis);
				return;
			default:
				break;
			}
		} else if (pusHeader.getServiceType() == 4 && subtype >= 1 && subtype <= 4) {
			event = new Event(dis);
			return;
		}
		// unsupported service
		byte[] payload = new byte[dis.available()];
		dis.readFully(payload);
		setPayload(payload);
	}

	public PusHeader getPusHeader() {
		return pusHeader;
	}

	public void setPusHeader(PusHeader pusHeader) {
		this.pusHeader = pusHeader;
	}

	public ObcHousekeeping getObcHousekeeping() {
		return obcHousekeeping;
	}

	public void setObcHousekeeping(ObcHousekeeping obcHousekeeping) {
		this.obcHousekeeping = obcHousekeeping;
	}

	public EpsHousekeeping getEpsHousekeeping() {
		return epsHousekeeping;
	}

	public void setEpsHousekeeping(EpsHousekeeping epsHousekeeping) {
		this.epsHousekeeping = epsHousekeeping;
	}

	public UhfHousekeeping getUhfHousekeeping() {
		return uhfHousekeeping;
	}

	public void setUhfHousekeeping(UhfHousekeeping uhfHousekeeping) {
		this.uhfHousekeeping = uhfHousekeeping;
	}

	public AdcsHousekeeping getAdcsHousekeeping() {
		return adcsHousekeeping;
	}

	public void setAdcsHousekeeping(AdcsHousekeeping adcsHousekeeping) {
		this.adcsHousekeeping = adcsHousekeeping;
	}

	public Event getEvent() {
		return event;
	}

	public void setEvent(Event event) {
		this.event = event;
	}

	public RepeaterFrame getRepeater() {
		return repeater;
	}

	public void setRepeater(RepeaterFrame repeater) {
		this.repeater = repeater;
	}

	public byte[] getAuth() {
		return auth;
	}

	public void setAuth(byte[] auth) {
		this.auth = auth;
	}

	public byte[] getFrameCrc() {
		return frameCrc;
	}

	public void setFrameCrc(byte[] frameCrc) {
		this.frameCrc = frameCrc;
	}

}
