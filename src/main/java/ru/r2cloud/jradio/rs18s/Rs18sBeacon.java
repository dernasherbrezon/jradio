package ru.r2cloud.jradio.rs18s;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.IOException;

import ru.r2cloud.jradio.fec.ccsds.UncorrectableException;
import ru.r2cloud.jradio.usp.UspBeacon;
import ru.r2cloud.jradio.util.LittleEndianDataInputStream;

public class Rs18sBeacon extends UspBeacon {

	private static final int PACKET_HEADER_LENGTH = 8;

	private GeneralTelemetry generalTelemetry;
	private UhfBeacon uhfBeacon;
	private UhfTelemetry uhfTelemetry;
	private PowerTelemetry powerTelemetry;
	private ExtendedPowerTelemetry extendedPowerTelemetry;
	private PowerTelemetry5ch powerTelemetry5ch;
	private PowerTelemetry6u powerTelemetry6u;
	private MainSupervisorBeacon mainSupervisorBeacon;
	private AltSupervisorBeacon altSupervisorBeacon;
	private SpectrometerBeacon spectrometerBeacon;
	private Attitude attitude;
	private DigitalMessage digitalMessage;
	private Echo echo;
	private ChatStored chatStored;
	private ChatReplayEnd chatReplayEnd;

	@Override
	public void readBeacon(DataInputStream dis) throws IOException, UncorrectableException {
		LittleEndianDataInputStream ldis = new LittleEndianDataInputStream(dis);
		while (ldis.available() >= PACKET_HEADER_LENGTH) {
			PacketHeader header = new PacketHeader(ldis);
			// zero padding or truncated message
			if ((header.getType() == 0 && header.getSender() == 0) || header.getLength() > ldis.available()) {
				break;
			}
			byte[] body = new byte[header.getLength()];
			ldis.readFully(body);
			try {
				readPacket(header, body);
			} catch (EOFException e) {
				setUnknown(body);
			}
		}
	}

	private void readPacket(PacketHeader header, byte[] body) throws IOException {
		LittleEndianDataInputStream dis = new LittleEndianDataInputStream(new DataInputStream(new ByteArrayInputStream(body)));
		switch ((header.getSender() << 16) | header.getType()) {
		case 0x024216:
			if (generalTelemetry == null) {
				generalTelemetry = new GeneralTelemetry(dis);
			}
			break;
		case 0x024246:
		case 0x1F4246:
			if (uhfBeacon == null) {
				uhfBeacon = new UhfBeacon(dis);
			}
			break;
		case 0x04DE21:
			if (powerTelemetry == null) {
				powerTelemetry = new PowerTelemetry(dis, true);
			}
			break;
		case 0x04ED21:
			if (powerTelemetry5ch == null) {
				powerTelemetry5ch = new PowerTelemetry5ch(dis);
			}
			break;
		case 0x04DF25:
			if (powerTelemetry6u == null) {
				powerTelemetry6u = new PowerTelemetry6u(dis);
			}
			break;
		case 0x1C1C1C:
		case 0x1D1C1C:
			if (mainSupervisorBeacon == null) {
				mainSupervisorBeacon = new MainSupervisorBeacon(dis);
			}
			break;
		case 0x1C1C1D:
		case 0x1D1C1D:
			if (altSupervisorBeacon == null) {
				altSupervisorBeacon = new AltSupervisorBeacon(dis);
			}
			break;
		case 0x1C1033:
			if (spectrometerBeacon == null) {
				spectrometerBeacon = new SpectrometerBeacon(dis);
			}
			break;
		case 0x1C0876:
			if (attitude == null) {
				attitude = new Attitude(dis);
			}
			break;
		case 0x1D0847:
			if (digitalMessage == null) {
				digitalMessage = new DigitalMessage(dis);
			}
			break;
		case 0x1D0881:
			if (echo == null) {
				echo = new Echo(dis);
			}
			break;
		case 0x1D0849:
			if (chatStored == null) {
				chatStored = new ChatStored(dis);
			}
			break;
		case 0x1D084A:
			if (chatReplayEnd == null) {
				chatReplayEnd = new ChatReplayEnd(dis);
			}
			break;
		case 0x024223:
		case 0x1F4223:
			if (uhfTelemetry == null) {
				uhfTelemetry = new UhfTelemetry(dis);
			}
			break;
		case 0x04DE22:
			if (extendedPowerTelemetry == null) {
				extendedPowerTelemetry = new ExtendedPowerTelemetry(dis);
			}
			break;
		default:
			setUnknown(body);
			break;
		}
	}

	private void setUnknown(byte[] body) {
		if (getPayload() == null) {
			setPayload(body);
		}
	}

	public GeneralTelemetry getGeneralTelemetry() {
		return generalTelemetry;
	}

	public void setGeneralTelemetry(GeneralTelemetry generalTelemetry) {
		this.generalTelemetry = generalTelemetry;
	}

	public UhfTelemetry getUhfTelemetry() {
		return uhfTelemetry;
	}

	public void setUhfTelemetry(UhfTelemetry uhfTelemetry) {
		this.uhfTelemetry = uhfTelemetry;
	}

	public UhfBeacon getUhfBeacon() {
		return uhfBeacon;
	}

	public void setUhfBeacon(UhfBeacon uhfBeacon) {
		this.uhfBeacon = uhfBeacon;
	}

	public ExtendedPowerTelemetry getExtendedPowerTelemetry() {
		return extendedPowerTelemetry;
	}

	public void setExtendedPowerTelemetry(ExtendedPowerTelemetry extendedPowerTelemetry) {
		this.extendedPowerTelemetry = extendedPowerTelemetry;
	}

	public PowerTelemetry getPowerTelemetry() {
		return powerTelemetry;
	}

	public void setPowerTelemetry(PowerTelemetry powerTelemetry) {
		this.powerTelemetry = powerTelemetry;
	}

	public PowerTelemetry5ch getPowerTelemetry5ch() {
		return powerTelemetry5ch;
	}

	public void setPowerTelemetry5ch(PowerTelemetry5ch powerTelemetry5ch) {
		this.powerTelemetry5ch = powerTelemetry5ch;
	}

	public PowerTelemetry6u getPowerTelemetry6u() {
		return powerTelemetry6u;
	}

	public void setPowerTelemetry6u(PowerTelemetry6u powerTelemetry6u) {
		this.powerTelemetry6u = powerTelemetry6u;
	}

	public MainSupervisorBeacon getMainSupervisorBeacon() {
		return mainSupervisorBeacon;
	}

	public void setMainSupervisorBeacon(MainSupervisorBeacon mainSupervisorBeacon) {
		this.mainSupervisorBeacon = mainSupervisorBeacon;
	}

	public AltSupervisorBeacon getAltSupervisorBeacon() {
		return altSupervisorBeacon;
	}

	public void setAltSupervisorBeacon(AltSupervisorBeacon altSupervisorBeacon) {
		this.altSupervisorBeacon = altSupervisorBeacon;
	}

	public SpectrometerBeacon getSpectrometerBeacon() {
		return spectrometerBeacon;
	}

	public void setSpectrometerBeacon(SpectrometerBeacon spectrometerBeacon) {
		this.spectrometerBeacon = spectrometerBeacon;
	}

	public Attitude getAttitude() {
		return attitude;
	}

	public void setAttitude(Attitude attitude) {
		this.attitude = attitude;
	}

	public DigitalMessage getDigitalMessage() {
		return digitalMessage;
	}

	public void setDigitalMessage(DigitalMessage digitalMessage) {
		this.digitalMessage = digitalMessage;
	}

	public Echo getEcho() {
		return echo;
	}

	public void setEcho(Echo echo) {
		this.echo = echo;
	}

	public ChatStored getChatStored() {
		return chatStored;
	}

	public void setChatStored(ChatStored chatStored) {
		this.chatStored = chatStored;
	}

	public ChatReplayEnd getChatReplayEnd() {
		return chatReplayEnd;
	}

	public void setChatReplayEnd(ChatReplayEnd chatReplayEnd) {
		this.chatReplayEnd = chatReplayEnd;
	}

}
