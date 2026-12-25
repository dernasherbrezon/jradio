package ru.r2cloud.jradio.marina;

import java.io.DataInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.regex.Pattern;

import ru.r2cloud.jradio.ax25.AddressSubfield;
import ru.r2cloud.jradio.ax25.Ax25Beacon;
import ru.r2cloud.jradio.bdsat.Radio;
import ru.r2cloud.jradio.fec.ccsds.UncorrectableException;

public class MarinaBeacon extends Ax25Beacon {

	private static final Pattern COMMA = Pattern.compile(",");
	private static final String DIGIPEATER_PREFIX = "OM9M";

	private Radio uhf;
	private Radio vhf;
	private Obc obc;
	private Psu psu;
	private Mgs mgs;
	private Sol sol;
	private Cls cls;
	private Lod lod;
	private Img img;
	private String digiMessage;
	private String message;

	@Override
	public void readBeacon(DataInputStream dis) throws IOException, UncorrectableException {
		byte[] payload = new byte[dis.available()];
		dis.readFully(payload);
		String text = new String(payload, StandardCharsets.US_ASCII).trim();
//		System.out.println(text);
		AddressSubfield repeater = getHeader().getRepeaterAddress();
		// digipeated frames contain user's text, not telemetry
		if (repeater != null && repeater.getCallsign().startsWith(DIGIPEATER_PREFIX)) {
			digiMessage = text;
			return;
		}
		String[] parts = COMMA.split(text);
		if (parts.length == 0) {
			setPayload(payload);
			return;
		}
		if (parts[0].equalsIgnoreCase("U")) {
			uhf = new Radio(parts);
		} else if (parts[0].equalsIgnoreCase("V")) {
			vhf = new Radio(parts);
		} else if (parts[0].equalsIgnoreCase("OBC")) {
			obc = new Obc(parts);
		} else if (parts[0].equalsIgnoreCase("PSU")) {
			psu = new Psu(parts);
		} else if (parts[0].equalsIgnoreCase("MGS")) {
			mgs = new Mgs(parts);
		} else if (parts[0].equalsIgnoreCase("SOL")) {
			sol = new Sol(parts);
		} else if (parts[0].equalsIgnoreCase("CLS")) {
			cls = new Cls(parts);
		} else if (parts[0].equalsIgnoreCase("LOD")) {
			lod = new Lod(parts);
		} else if (parts[0].equalsIgnoreCase("IMG")) {
			img = new Img(parts);
		} else {
			message = text;
		}
	}

	public Radio getUhf() {
		return uhf;
	}

	public void setUhf(Radio uhf) {
		this.uhf = uhf;
	}

	public Radio getVhf() {
		return vhf;
	}

	public void setVhf(Radio vhf) {
		this.vhf = vhf;
	}

	public Obc getObc() {
		return obc;
	}

	public void setObc(Obc obc) {
		this.obc = obc;
	}

	public Psu getPsu() {
		return psu;
	}

	public void setPsu(Psu psu) {
		this.psu = psu;
	}

	public Mgs getMgs() {
		return mgs;
	}

	public void setMgs(Mgs mgs) {
		this.mgs = mgs;
	}

	public Sol getSol() {
		return sol;
	}

	public void setSol(Sol sol) {
		this.sol = sol;
	}

	public Cls getCls() {
		return cls;
	}

	public void setCls(Cls cls) {
		this.cls = cls;
	}

	public Lod getLod() {
		return lod;
	}

	public void setLod(Lod lod) {
		this.lod = lod;
	}

	public Img getImg() {
		return img;
	}

	public void setImg(Img img) {
		this.img = img;
	}

	public String getDigiMessage() {
		return digiMessage;
	}

	public void setDigiMessage(String digiMessage) {
		this.digiMessage = digiMessage;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

}
