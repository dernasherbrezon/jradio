package ru.r2cloud.jradio.spirone;

import java.io.DataInputStream;
import java.io.IOException;

import ru.r2cloud.jradio.util.StreamUtils;

public class FullBeacon extends SimpleBeacon {

	private int batteryCurrent;
	private boolean powerSwitchRp;
	private boolean powerSwitchCameras;
	private boolean powerSwitchLeoNav;
	private boolean powerSwitchSBand;
	private boolean powerSwitchGpsReceiver;
	private boolean powerSwitchUhfTransceiver;
	private int powerSwitchCurrentUhfTransceiver;
	private int powerSwitchCurrentGpsReceiver;
	private int powerSwitchCurrentSBand;
	private int powerSwitchCurrentLeoNav;
	private int powerSwitchCurrentCameras;
	private int powerSwitchCurrentRp;
	private int solarCellInputVoltageX;
	private int solarCellInputVoltageY;
	private int solarCellInputVoltageZ;
	private int solarCellInputCurrentX;
	private int solarCellInputCurrentY;
	private int solarCellInputCurrentZ;
	private Float estimatedAttitudeQ0;
	private Float estimatedAttitudeQ1;
	private Float estimatedAttitudeQ2;
	private Float estimatedAttitudeQ3;
	private Float estimatedGyroBiasRoll;
	private Float estimatedGyroBiasPitch;
	private Float estimatedGyroBiasYaw;
	private Float estimatedAngularRateRoll;
	private Float estimatedAngularRatePitch;
	private Float estimatedAngularRateYaw;
	private Float measuredAngularRateRoll;
	private Float measuredAngularRatePitch;
	private Float measuredAngularRateYaw;
	private boolean sunEclipse;
	private int currentOperationMode;
	private long elapsedTime;
	private int temperatureObc1;
	private int temperatureObc2;
	private int temperatureEpsP31u1;
	private int temperatureEpsP31u2;
	private int temperatureEpsP31u3;
	private int temperatureEpsP31u4;
	private int temperatureEpsBp41;
	private int temperatureEpsBp42;
	private int temperatureUhfAx100Brd;
	private int temperatureUhfAx100Pa;
	private boolean deployStatusSBandAntenna;
	private boolean deployStatusUhfAntenna;
	private int deployAttemptsUhf;
	private int deployAttemptsSBand;
	private long totalTxDataVolume;
	private long totalRxDataVolume;

	public FullBeacon() {
		// do nothing
	}

	public FullBeacon(DataInputStream dis) throws IOException {
		super(dis);
		batteryCurrent = dis.readUnsignedShort();
		// 2 most significant bits are not used
		int powerSwitches = dis.readUnsignedByte();
		powerSwitchRp = (powerSwitches & 0x20) > 0;
		powerSwitchCameras = (powerSwitches & 0x10) > 0;
		powerSwitchLeoNav = (powerSwitches & 0x08) > 0;
		powerSwitchSBand = (powerSwitches & 0x04) > 0;
		powerSwitchGpsReceiver = (powerSwitches & 0x02) > 0;
		powerSwitchUhfTransceiver = (powerSwitches & 0x01) > 0;
		powerSwitchCurrentUhfTransceiver = dis.readUnsignedShort();
		powerSwitchCurrentGpsReceiver = dis.readUnsignedShort();
		powerSwitchCurrentSBand = dis.readUnsignedShort();
		powerSwitchCurrentLeoNav = dis.readUnsignedShort();
		powerSwitchCurrentCameras = dis.readUnsignedShort();
		powerSwitchCurrentRp = dis.readUnsignedShort();
		solarCellInputVoltageX = dis.readUnsignedShort();
		solarCellInputVoltageY = dis.readUnsignedShort();
		solarCellInputVoltageZ = dis.readUnsignedShort();
		solarCellInputCurrentX = dis.readUnsignedShort();
		solarCellInputCurrentY = dis.readUnsignedShort();
		solarCellInputCurrentZ = dis.readUnsignedShort();
		estimatedAttitudeQ0 = readFloat(dis);
		estimatedAttitudeQ1 = readFloat(dis);
		estimatedAttitudeQ2 = readFloat(dis);
		estimatedAttitudeQ3 = readFloat(dis);
		estimatedGyroBiasRoll = readFloat(dis);
		estimatedGyroBiasPitch = readFloat(dis);
		estimatedGyroBiasYaw = readFloat(dis);
		estimatedAngularRateRoll = readFloat(dis);
		estimatedAngularRatePitch = readFloat(dis);
		estimatedAngularRateYaw = readFloat(dis);
		measuredAngularRateRoll = readFloat(dis);
		measuredAngularRatePitch = readFloat(dis);
		measuredAngularRateYaw = readFloat(dis);
		sunEclipse = (dis.readUnsignedByte() & 0x1) > 0;
		currentOperationMode = dis.readUnsignedByte();
		elapsedTime = StreamUtils.readUnsignedInt(dis);
		// not used
		dis.readFully(new byte[5]);
		temperatureObc1 = dis.readByte();
		temperatureObc2 = dis.readByte();
		temperatureEpsP31u1 = dis.readByte();
		temperatureEpsP31u2 = dis.readByte();
		temperatureEpsP31u3 = dis.readByte();
		temperatureEpsP31u4 = dis.readByte();
		temperatureEpsBp41 = dis.readByte();
		temperatureEpsBp42 = dis.readByte();
		temperatureUhfAx100Brd = dis.readByte();
		temperatureUhfAx100Pa = dis.readByte();
		// 6 most significant bits are not used
		int deployStatus = dis.readUnsignedByte();
		deployStatusSBandAntenna = (deployStatus & 0x02) > 0;
		deployStatusUhfAntenna = (deployStatus & 0x01) > 0;
		deployAttemptsUhf = dis.readUnsignedByte();
		deployAttemptsSBand = dis.readUnsignedByte();
		totalTxDataVolume = StreamUtils.readUnsignedInt(dis);
		totalRxDataVolume = StreamUtils.readUnsignedInt(dis);
	}

	// NaN means the value is not available
	private static Float readFloat(DataInputStream dis) throws IOException {
		float result = dis.readFloat();
		if (Float.isNaN(result)) {
			return null;
		}
		return result;
	}

	public int getBatteryCurrent() {
		return batteryCurrent;
	}

	public void setBatteryCurrent(int batteryCurrent) {
		this.batteryCurrent = batteryCurrent;
	}

	public boolean isPowerSwitchRp() {
		return powerSwitchRp;
	}

	public void setPowerSwitchRp(boolean powerSwitchRp) {
		this.powerSwitchRp = powerSwitchRp;
	}

	public boolean isPowerSwitchCameras() {
		return powerSwitchCameras;
	}

	public void setPowerSwitchCameras(boolean powerSwitchCameras) {
		this.powerSwitchCameras = powerSwitchCameras;
	}

	public boolean isPowerSwitchLeoNav() {
		return powerSwitchLeoNav;
	}

	public void setPowerSwitchLeoNav(boolean powerSwitchLeoNav) {
		this.powerSwitchLeoNav = powerSwitchLeoNav;
	}

	public boolean isPowerSwitchSBand() {
		return powerSwitchSBand;
	}

	public void setPowerSwitchSBand(boolean powerSwitchSBand) {
		this.powerSwitchSBand = powerSwitchSBand;
	}

	public boolean isPowerSwitchGpsReceiver() {
		return powerSwitchGpsReceiver;
	}

	public void setPowerSwitchGpsReceiver(boolean powerSwitchGpsReceiver) {
		this.powerSwitchGpsReceiver = powerSwitchGpsReceiver;
	}

	public boolean isPowerSwitchUhfTransceiver() {
		return powerSwitchUhfTransceiver;
	}

	public void setPowerSwitchUhfTransceiver(boolean powerSwitchUhfTransceiver) {
		this.powerSwitchUhfTransceiver = powerSwitchUhfTransceiver;
	}

	public int getPowerSwitchCurrentUhfTransceiver() {
		return powerSwitchCurrentUhfTransceiver;
	}

	public void setPowerSwitchCurrentUhfTransceiver(int powerSwitchCurrentUhfTransceiver) {
		this.powerSwitchCurrentUhfTransceiver = powerSwitchCurrentUhfTransceiver;
	}

	public int getPowerSwitchCurrentGpsReceiver() {
		return powerSwitchCurrentGpsReceiver;
	}

	public void setPowerSwitchCurrentGpsReceiver(int powerSwitchCurrentGpsReceiver) {
		this.powerSwitchCurrentGpsReceiver = powerSwitchCurrentGpsReceiver;
	}

	public int getPowerSwitchCurrentSBand() {
		return powerSwitchCurrentSBand;
	}

	public void setPowerSwitchCurrentSBand(int powerSwitchCurrentSBand) {
		this.powerSwitchCurrentSBand = powerSwitchCurrentSBand;
	}

	public int getPowerSwitchCurrentLeoNav() {
		return powerSwitchCurrentLeoNav;
	}

	public void setPowerSwitchCurrentLeoNav(int powerSwitchCurrentLeoNav) {
		this.powerSwitchCurrentLeoNav = powerSwitchCurrentLeoNav;
	}

	public int getPowerSwitchCurrentCameras() {
		return powerSwitchCurrentCameras;
	}

	public void setPowerSwitchCurrentCameras(int powerSwitchCurrentCameras) {
		this.powerSwitchCurrentCameras = powerSwitchCurrentCameras;
	}

	public int getPowerSwitchCurrentRp() {
		return powerSwitchCurrentRp;
	}

	public void setPowerSwitchCurrentRp(int powerSwitchCurrentRp) {
		this.powerSwitchCurrentRp = powerSwitchCurrentRp;
	}

	public int getSolarCellInputVoltageX() {
		return solarCellInputVoltageX;
	}

	public void setSolarCellInputVoltageX(int solarCellInputVoltageX) {
		this.solarCellInputVoltageX = solarCellInputVoltageX;
	}

	public int getSolarCellInputVoltageY() {
		return solarCellInputVoltageY;
	}

	public void setSolarCellInputVoltageY(int solarCellInputVoltageY) {
		this.solarCellInputVoltageY = solarCellInputVoltageY;
	}

	public int getSolarCellInputVoltageZ() {
		return solarCellInputVoltageZ;
	}

	public void setSolarCellInputVoltageZ(int solarCellInputVoltageZ) {
		this.solarCellInputVoltageZ = solarCellInputVoltageZ;
	}

	public int getSolarCellInputCurrentX() {
		return solarCellInputCurrentX;
	}

	public void setSolarCellInputCurrentX(int solarCellInputCurrentX) {
		this.solarCellInputCurrentX = solarCellInputCurrentX;
	}

	public int getSolarCellInputCurrentY() {
		return solarCellInputCurrentY;
	}

	public void setSolarCellInputCurrentY(int solarCellInputCurrentY) {
		this.solarCellInputCurrentY = solarCellInputCurrentY;
	}

	public int getSolarCellInputCurrentZ() {
		return solarCellInputCurrentZ;
	}

	public void setSolarCellInputCurrentZ(int solarCellInputCurrentZ) {
		this.solarCellInputCurrentZ = solarCellInputCurrentZ;
	}

	public Float getEstimatedAttitudeQ0() {
		return estimatedAttitudeQ0;
	}

	public void setEstimatedAttitudeQ0(Float estimatedAttitudeQ0) {
		this.estimatedAttitudeQ0 = estimatedAttitudeQ0;
	}

	public Float getEstimatedAttitudeQ1() {
		return estimatedAttitudeQ1;
	}

	public void setEstimatedAttitudeQ1(Float estimatedAttitudeQ1) {
		this.estimatedAttitudeQ1 = estimatedAttitudeQ1;
	}

	public Float getEstimatedAttitudeQ2() {
		return estimatedAttitudeQ2;
	}

	public void setEstimatedAttitudeQ2(Float estimatedAttitudeQ2) {
		this.estimatedAttitudeQ2 = estimatedAttitudeQ2;
	}

	public Float getEstimatedAttitudeQ3() {
		return estimatedAttitudeQ3;
	}

	public void setEstimatedAttitudeQ3(Float estimatedAttitudeQ3) {
		this.estimatedAttitudeQ3 = estimatedAttitudeQ3;
	}

	public Float getEstimatedGyroBiasRoll() {
		return estimatedGyroBiasRoll;
	}

	public void setEstimatedGyroBiasRoll(Float estimatedGyroBiasRoll) {
		this.estimatedGyroBiasRoll = estimatedGyroBiasRoll;
	}

	public Float getEstimatedGyroBiasPitch() {
		return estimatedGyroBiasPitch;
	}

	public void setEstimatedGyroBiasPitch(Float estimatedGyroBiasPitch) {
		this.estimatedGyroBiasPitch = estimatedGyroBiasPitch;
	}

	public Float getEstimatedGyroBiasYaw() {
		return estimatedGyroBiasYaw;
	}

	public void setEstimatedGyroBiasYaw(Float estimatedGyroBiasYaw) {
		this.estimatedGyroBiasYaw = estimatedGyroBiasYaw;
	}

	public Float getEstimatedAngularRateRoll() {
		return estimatedAngularRateRoll;
	}

	public void setEstimatedAngularRateRoll(Float estimatedAngularRateRoll) {
		this.estimatedAngularRateRoll = estimatedAngularRateRoll;
	}

	public Float getEstimatedAngularRatePitch() {
		return estimatedAngularRatePitch;
	}

	public void setEstimatedAngularRatePitch(Float estimatedAngularRatePitch) {
		this.estimatedAngularRatePitch = estimatedAngularRatePitch;
	}

	public Float getEstimatedAngularRateYaw() {
		return estimatedAngularRateYaw;
	}

	public void setEstimatedAngularRateYaw(Float estimatedAngularRateYaw) {
		this.estimatedAngularRateYaw = estimatedAngularRateYaw;
	}

	public Float getMeasuredAngularRateRoll() {
		return measuredAngularRateRoll;
	}

	public void setMeasuredAngularRateRoll(Float measuredAngularRateRoll) {
		this.measuredAngularRateRoll = measuredAngularRateRoll;
	}

	public Float getMeasuredAngularRatePitch() {
		return measuredAngularRatePitch;
	}

	public void setMeasuredAngularRatePitch(Float measuredAngularRatePitch) {
		this.measuredAngularRatePitch = measuredAngularRatePitch;
	}

	public Float getMeasuredAngularRateYaw() {
		return measuredAngularRateYaw;
	}

	public void setMeasuredAngularRateYaw(Float measuredAngularRateYaw) {
		this.measuredAngularRateYaw = measuredAngularRateYaw;
	}

	public boolean isSunEclipse() {
		return sunEclipse;
	}

	public void setSunEclipse(boolean sunEclipse) {
		this.sunEclipse = sunEclipse;
	}

	public int getCurrentOperationMode() {
		return currentOperationMode;
	}

	public void setCurrentOperationMode(int currentOperationMode) {
		this.currentOperationMode = currentOperationMode;
	}

	public long getElapsedTime() {
		return elapsedTime;
	}

	public void setElapsedTime(long elapsedTime) {
		this.elapsedTime = elapsedTime;
	}

	public int getTemperatureObc1() {
		return temperatureObc1;
	}

	public void setTemperatureObc1(int temperatureObc1) {
		this.temperatureObc1 = temperatureObc1;
	}

	public int getTemperatureObc2() {
		return temperatureObc2;
	}

	public void setTemperatureObc2(int temperatureObc2) {
		this.temperatureObc2 = temperatureObc2;
	}

	public int getTemperatureEpsP31u1() {
		return temperatureEpsP31u1;
	}

	public void setTemperatureEpsP31u1(int temperatureEpsP31u1) {
		this.temperatureEpsP31u1 = temperatureEpsP31u1;
	}

	public int getTemperatureEpsP31u2() {
		return temperatureEpsP31u2;
	}

	public void setTemperatureEpsP31u2(int temperatureEpsP31u2) {
		this.temperatureEpsP31u2 = temperatureEpsP31u2;
	}

	public int getTemperatureEpsP31u3() {
		return temperatureEpsP31u3;
	}

	public void setTemperatureEpsP31u3(int temperatureEpsP31u3) {
		this.temperatureEpsP31u3 = temperatureEpsP31u3;
	}

	public int getTemperatureEpsP31u4() {
		return temperatureEpsP31u4;
	}

	public void setTemperatureEpsP31u4(int temperatureEpsP31u4) {
		this.temperatureEpsP31u4 = temperatureEpsP31u4;
	}

	public int getTemperatureEpsBp41() {
		return temperatureEpsBp41;
	}

	public void setTemperatureEpsBp41(int temperatureEpsBp41) {
		this.temperatureEpsBp41 = temperatureEpsBp41;
	}

	public int getTemperatureEpsBp42() {
		return temperatureEpsBp42;
	}

	public void setTemperatureEpsBp42(int temperatureEpsBp42) {
		this.temperatureEpsBp42 = temperatureEpsBp42;
	}

	public int getTemperatureUhfAx100Brd() {
		return temperatureUhfAx100Brd;
	}

	public void setTemperatureUhfAx100Brd(int temperatureUhfAx100Brd) {
		this.temperatureUhfAx100Brd = temperatureUhfAx100Brd;
	}

	public int getTemperatureUhfAx100Pa() {
		return temperatureUhfAx100Pa;
	}

	public void setTemperatureUhfAx100Pa(int temperatureUhfAx100Pa) {
		this.temperatureUhfAx100Pa = temperatureUhfAx100Pa;
	}

	public boolean isDeployStatusSBandAntenna() {
		return deployStatusSBandAntenna;
	}

	public void setDeployStatusSBandAntenna(boolean deployStatusSBandAntenna) {
		this.deployStatusSBandAntenna = deployStatusSBandAntenna;
	}

	public boolean isDeployStatusUhfAntenna() {
		return deployStatusUhfAntenna;
	}

	public void setDeployStatusUhfAntenna(boolean deployStatusUhfAntenna) {
		this.deployStatusUhfAntenna = deployStatusUhfAntenna;
	}

	public int getDeployAttemptsUhf() {
		return deployAttemptsUhf;
	}

	public void setDeployAttemptsUhf(int deployAttemptsUhf) {
		this.deployAttemptsUhf = deployAttemptsUhf;
	}

	public int getDeployAttemptsSBand() {
		return deployAttemptsSBand;
	}

	public void setDeployAttemptsSBand(int deployAttemptsSBand) {
		this.deployAttemptsSBand = deployAttemptsSBand;
	}

	public long getTotalTxDataVolume() {
		return totalTxDataVolume;
	}

	public void setTotalTxDataVolume(long totalTxDataVolume) {
		this.totalTxDataVolume = totalTxDataVolume;
	}

	public long getTotalRxDataVolume() {
		return totalRxDataVolume;
	}

	public void setTotalRxDataVolume(long totalRxDataVolume) {
		this.totalRxDataVolume = totalRxDataVolume;
	}
}
