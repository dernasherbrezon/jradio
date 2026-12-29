package ru.r2cloud.jradio.rs18s;

import java.io.IOException;
import ru.r2cloud.jradio.util.LittleEndianDataInputStream;

public class MainSupervisorBeacon {

	private SupervisorHeader head;
	private float adcsRateX;
	private float adcsRateY;
	private float adcsRateZ;
	private float adcsMagX;
	private float adcsMagY;
	private float adcsMagZ;
	private int adcsFlags;
	private long adcsLastBdot;
	private boolean adcsOn;
	private boolean adcsValid;
	private boolean adcsBdot;

	public MainSupervisorBeacon() {
		// do nothing
	}

	public MainSupervisorBeacon(LittleEndianDataInputStream dis) throws IOException {
		head = new SupervisorHeader(dis);
		adcsRateX = dis.readFloat();
		adcsRateY = dis.readFloat();
		adcsRateZ = dis.readFloat();
		adcsMagX = dis.readFloat();
		adcsMagY = dis.readFloat();
		adcsMagZ = dis.readFloat();
		adcsFlags = dis.readUnsignedByte();
		adcsLastBdot = dis.readUnsignedInt();
		adcsOn = (adcsFlags & 0x01) != 0;
		adcsValid = (adcsFlags & 0x02) != 0;
		adcsBdot = (adcsFlags & 0x04) != 0;
	}

	public SupervisorHeader getHead() {
		return head;
	}

	public void setHead(SupervisorHeader head) {
		this.head = head;
	}

	public float getAdcsRateX() {
		return adcsRateX;
	}

	public void setAdcsRateX(float adcsRateX) {
		this.adcsRateX = adcsRateX;
	}

	public float getAdcsRateY() {
		return adcsRateY;
	}

	public void setAdcsRateY(float adcsRateY) {
		this.adcsRateY = adcsRateY;
	}

	public float getAdcsRateZ() {
		return adcsRateZ;
	}

	public void setAdcsRateZ(float adcsRateZ) {
		this.adcsRateZ = adcsRateZ;
	}

	public float getAdcsMagX() {
		return adcsMagX;
	}

	public void setAdcsMagX(float adcsMagX) {
		this.adcsMagX = adcsMagX;
	}

	public float getAdcsMagY() {
		return adcsMagY;
	}

	public void setAdcsMagY(float adcsMagY) {
		this.adcsMagY = adcsMagY;
	}

	public float getAdcsMagZ() {
		return adcsMagZ;
	}

	public void setAdcsMagZ(float adcsMagZ) {
		this.adcsMagZ = adcsMagZ;
	}

	public int getAdcsFlags() {
		return adcsFlags;
	}

	public void setAdcsFlags(int adcsFlags) {
		this.adcsFlags = adcsFlags;
	}

	public long getAdcsLastBdot() {
		return adcsLastBdot;
	}

	public void setAdcsLastBdot(long adcsLastBdot) {
		this.adcsLastBdot = adcsLastBdot;
	}

	public boolean isAdcsOn() {
		return adcsOn;
	}

	public void setAdcsOn(boolean adcsOn) {
		this.adcsOn = adcsOn;
	}

	public boolean isAdcsValid() {
		return adcsValid;
	}

	public void setAdcsValid(boolean adcsValid) {
		this.adcsValid = adcsValid;
	}

	public boolean isAdcsBdot() {
		return adcsBdot;
	}

	public void setAdcsBdot(boolean adcsBdot) {
		this.adcsBdot = adcsBdot;
	}

}
