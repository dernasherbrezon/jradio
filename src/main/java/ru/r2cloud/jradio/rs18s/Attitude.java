package ru.r2cloud.jradio.rs18s;

import java.io.IOException;
import ru.r2cloud.jradio.util.LittleEndianDataInputStream;

public class Attitude {

	private long time;
	private int flags;
	private int frame;
	private int pointStatus;
	private int setId;
	private float rx;
	private float ry;
	private float rz;
	private float vx;
	private float vy;
	private float vz;
	private float qw;
	private float qx;
	private float qy;
	private float qz;
	private float sunX;
	private float sunY;
	private float sunZ;
	private float magX;
	private float magY;
	private float magZ;
	private float rateX;
	private float rateY;
	private float rateZ;
	private float fieldRef;
	private float fieldCheck;
	private int fieldSunAngle;
	private int nadirAngle;
	private boolean orbit;
	private boolean mag;
	private boolean light;
	private boolean sunValid;
	private boolean triad;
	private boolean eclipse;
	private boolean angle;
	private boolean rateHigh;
	private boolean bdot;
	private boolean pointSample;
	private boolean eop;
	private boolean run;
	private boolean now;
	private boolean albedo;

	public Attitude() {
		// do nothing
	}

	public Attitude(LittleEndianDataInputStream dis) throws IOException {
		time = dis.readUnsignedInt();
		flags = dis.readUnsignedShort();
		frame = dis.readUnsignedByte();
		pointStatus = dis.readUnsignedByte();
		setId = dis.readUnsignedShort();
		rx = dis.readFloat();
		ry = dis.readFloat();
		rz = dis.readFloat();
		vx = dis.readFloat();
		vy = dis.readFloat();
		vz = dis.readFloat();
		qw = dis.readFloat();
		qx = dis.readFloat();
		qy = dis.readFloat();
		qz = dis.readFloat();
		sunX = dis.readShort() / 10000.0f;
		sunY = dis.readShort() / 10000.0f;
		sunZ = dis.readShort() / 10000.0f;
		magX = dis.readShort() / 100.0f;
		magY = dis.readShort() / 100.0f;
		magZ = dis.readShort() / 100.0f;
		rateX = dis.readShort() / 1000.0f;
		rateY = dis.readShort() / 1000.0f;
		rateZ = dis.readShort() / 1000.0f;
		fieldRef = dis.readUnsignedShort() / 100.0f;
		fieldCheck = dis.readShort() / 100.0f;
		fieldSunAngle = dis.readUnsignedByte();
		nadirAngle = dis.readUnsignedByte();
		orbit = (flags & 0x01) != 0;
		mag = (flags & 0x02) != 0;
		light = (flags & 0x04) != 0;
		sunValid = (flags & 0x08) != 0;
		triad = (flags & 0x10) != 0;
		eclipse = (flags & 0x20) != 0;
		angle = (flags & 0x40) != 0;
		rateHigh = (flags & 0x80) != 0;
		bdot = (flags & 0x100) != 0;
		pointSample = (flags & 0x200) != 0;
		eop = (flags & 0x400) != 0;
		run = (flags & 0x800) != 0;
		now = (flags & 0x1000) != 0;
		albedo = (flags & 0x2000) != 0;
	}

	public long getTime() {
		return time;
	}

	public void setTime(long time) {
		this.time = time;
	}

	public int getFlags() {
		return flags;
	}

	public void setFlags(int flags) {
		this.flags = flags;
	}

	public int getFrame() {
		return frame;
	}

	public void setFrame(int frame) {
		this.frame = frame;
	}

	public int getPointStatus() {
		return pointStatus;
	}

	public void setPointStatus(int pointStatus) {
		this.pointStatus = pointStatus;
	}

	public int getSetId() {
		return setId;
	}

	public void setSetId(int setId) {
		this.setId = setId;
	}

	public float getRx() {
		return rx;
	}

	public void setRx(float rx) {
		this.rx = rx;
	}

	public float getRy() {
		return ry;
	}

	public void setRy(float ry) {
		this.ry = ry;
	}

	public float getRz() {
		return rz;
	}

	public void setRz(float rz) {
		this.rz = rz;
	}

	public float getVx() {
		return vx;
	}

	public void setVx(float vx) {
		this.vx = vx;
	}

	public float getVy() {
		return vy;
	}

	public void setVy(float vy) {
		this.vy = vy;
	}

	public float getVz() {
		return vz;
	}

	public void setVz(float vz) {
		this.vz = vz;
	}

	public float getQw() {
		return qw;
	}

	public void setQw(float qw) {
		this.qw = qw;
	}

	public float getQx() {
		return qx;
	}

	public void setQx(float qx) {
		this.qx = qx;
	}

	public float getQy() {
		return qy;
	}

	public void setQy(float qy) {
		this.qy = qy;
	}

	public float getQz() {
		return qz;
	}

	public void setQz(float qz) {
		this.qz = qz;
	}

	public float getSunX() {
		return sunX;
	}

	public void setSunX(float sunX) {
		this.sunX = sunX;
	}

	public float getSunY() {
		return sunY;
	}

	public void setSunY(float sunY) {
		this.sunY = sunY;
	}

	public float getSunZ() {
		return sunZ;
	}

	public void setSunZ(float sunZ) {
		this.sunZ = sunZ;
	}

	public float getMagX() {
		return magX;
	}

	public void setMagX(float magX) {
		this.magX = magX;
	}

	public float getMagY() {
		return magY;
	}

	public void setMagY(float magY) {
		this.magY = magY;
	}

	public float getMagZ() {
		return magZ;
	}

	public void setMagZ(float magZ) {
		this.magZ = magZ;
	}

	public float getRateX() {
		return rateX;
	}

	public void setRateX(float rateX) {
		this.rateX = rateX;
	}

	public float getRateY() {
		return rateY;
	}

	public void setRateY(float rateY) {
		this.rateY = rateY;
	}

	public float getRateZ() {
		return rateZ;
	}

	public void setRateZ(float rateZ) {
		this.rateZ = rateZ;
	}

	public float getFieldRef() {
		return fieldRef;
	}

	public void setFieldRef(float fieldRef) {
		this.fieldRef = fieldRef;
	}

	public float getFieldCheck() {
		return fieldCheck;
	}

	public void setFieldCheck(float fieldCheck) {
		this.fieldCheck = fieldCheck;
	}

	public int getFieldSunAngle() {
		return fieldSunAngle;
	}

	public void setFieldSunAngle(int fieldSunAngle) {
		this.fieldSunAngle = fieldSunAngle;
	}

	public int getNadirAngle() {
		return nadirAngle;
	}

	public void setNadirAngle(int nadirAngle) {
		this.nadirAngle = nadirAngle;
	}

	public boolean isOrbit() {
		return orbit;
	}

	public void setOrbit(boolean orbit) {
		this.orbit = orbit;
	}

	public boolean isMag() {
		return mag;
	}

	public void setMag(boolean mag) {
		this.mag = mag;
	}

	public boolean isLight() {
		return light;
	}

	public void setLight(boolean light) {
		this.light = light;
	}

	public boolean isSunValid() {
		return sunValid;
	}

	public void setSunValid(boolean sunValid) {
		this.sunValid = sunValid;
	}

	public boolean isTriad() {
		return triad;
	}

	public void setTriad(boolean triad) {
		this.triad = triad;
	}

	public boolean isEclipse() {
		return eclipse;
	}

	public void setEclipse(boolean eclipse) {
		this.eclipse = eclipse;
	}

	public boolean isAngle() {
		return angle;
	}

	public void setAngle(boolean angle) {
		this.angle = angle;
	}

	public boolean isRateHigh() {
		return rateHigh;
	}

	public void setRateHigh(boolean rateHigh) {
		this.rateHigh = rateHigh;
	}

	public boolean isBdot() {
		return bdot;
	}

	public void setBdot(boolean bdot) {
		this.bdot = bdot;
	}

	public boolean isPointSample() {
		return pointSample;
	}

	public void setPointSample(boolean pointSample) {
		this.pointSample = pointSample;
	}

	public boolean isEop() {
		return eop;
	}

	public void setEop(boolean eop) {
		this.eop = eop;
	}

	public boolean isRun() {
		return run;
	}

	public void setRun(boolean run) {
		this.run = run;
	}

	public boolean isNow() {
		return now;
	}

	public void setNow(boolean now) {
		this.now = now;
	}

	public boolean isAlbedo() {
		return albedo;
	}

	public void setAlbedo(boolean albedo) {
		this.albedo = albedo;
	}

}
