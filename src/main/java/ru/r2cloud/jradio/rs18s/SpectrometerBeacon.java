package ru.r2cloud.jradio.rs18s;

import java.io.IOException;
import ru.r2cloud.jradio.util.LittleEndianDataInputStream;

public class SpectrometerBeacon {

	private int flags;
	private long intervalMs;
	private int counts;
	private int triggers;
	private int numberOfBands;
	private int[] bands;
	private float hvTemperature;
	private float amplifierTemperature;
	private float sipmTemperature;
	private float mcuTemperature;
	private int vbias;
	private int potHv;
	private int potAmplifier;
	private int potDetector;
	private float restMv;
	private float restNoiseMv;
	private int baselineCps;
	private int productId;
	private int productLength;
	private long productAgeMs;
	private int lightXn;
	private int lightXp;
	private int lightYn;
	private int lightYp;
	private int lightZn;
	private int lightZp;
	private int belowThreshold;
	private int pileup;
	private long liveMs;
	private long statTriggers;
	private long statAccepted;
	private long statBelowThreshold;
	private long statPileup;
	private long statBusy;
	private long statLiveMs;
	private long[] statEdgeDelay;
	private long uptime;
	private int telemetryFlags;
	private long totalCounts;
	private boolean sensing;
	private boolean event;
	private boolean productReady;
	private boolean saturated;
	private boolean driftStep;
	private boolean diagMode;
	private boolean frozen;
	private boolean hvTrip;
	private boolean telemetrySensing;
	private boolean telemetryEvent;
	private boolean telemetryProductReady;
	private boolean telemetryDriftCompensation;
	private boolean telemetryDiagMode;
	private boolean telemetryFrozen;
	private boolean telemetryHvTrip;

	public SpectrometerBeacon() {
		// do nothing
	}

	public SpectrometerBeacon(LittleEndianDataInputStream dis) throws IOException {
		flags = dis.readUnsignedByte();
		intervalMs = dis.readUnsignedInt();
		counts = dis.readUnsigned3Bytes();
		triggers = dis.readUnsigned3Bytes();
		numberOfBands = dis.readUnsignedByte();
		bands = new int[8];
		for (int i = 0; i < bands.length; i++) {
			bands[i] = dis.readUnsigned3Bytes();
		}
		hvTemperature = dis.readShort() / 10.0f;
		amplifierTemperature = dis.readShort() / 10.0f;
		sipmTemperature = dis.readShort() / 10.0f;
		mcuTemperature = dis.readShort() / 10.0f;
		vbias = dis.readUnsignedShort();
		potHv = dis.readUnsignedByte();
		potAmplifier = dis.readUnsignedByte();
		potDetector = dis.readUnsignedByte();
		restMv = dis.readUnsignedShort() / 10.0f;
		restNoiseMv = dis.readUnsignedByte() / 10.0f;
		baselineCps = dis.readUnsignedShort();
		productId = dis.readUnsignedShort();
		productLength = dis.readUnsignedShort();
		productAgeMs = dis.readUnsignedInt();
		lightXn = dis.readUnsignedShort();
		lightXp = dis.readUnsignedShort();
		lightYn = dis.readUnsignedShort();
		lightYp = dis.readUnsignedShort();
		lightZn = dis.readUnsignedShort();
		lightZp = dis.readUnsignedShort();
		belowThreshold = dis.readUnsigned3Bytes();
		pileup = dis.readUnsigned3Bytes();
		liveMs = dis.readUnsignedInt();
		statTriggers = dis.readUnsignedInt();
		statAccepted = dis.readUnsignedInt();
		statBelowThreshold = dis.readUnsignedInt();
		statPileup = dis.readUnsignedInt();
		statBusy = dis.readUnsignedInt();
		statLiveMs = dis.readUnsignedInt();
		statEdgeDelay = new long[8];
		for (int i = 0; i < statEdgeDelay.length; i++) {
			statEdgeDelay[i] = dis.readUnsignedInt();
		}
		uptime = dis.readUnsignedInt();
		telemetryFlags = dis.readUnsignedByte();
		totalCounts = dis.readUnsignedInt();
		sensing = (flags & 0x01) != 0;
		event = (flags & 0x02) != 0;
		productReady = (flags & 0x04) != 0;
		saturated = (flags & 0x08) != 0;
		driftStep = (flags & 0x10) != 0;
		diagMode = (flags & 0x20) != 0;
		frozen = (flags & 0x40) != 0;
		hvTrip = (flags & 0x80) != 0;
		telemetrySensing = (telemetryFlags & 0x01) != 0;
		telemetryEvent = (telemetryFlags & 0x02) != 0;
		telemetryProductReady = (telemetryFlags & 0x04) != 0;
		telemetryDriftCompensation = (telemetryFlags & 0x08) != 0;
		telemetryDiagMode = (telemetryFlags & 0x10) != 0;
		telemetryFrozen = (telemetryFlags & 0x20) != 0;
		telemetryHvTrip = (telemetryFlags & 0x40) != 0;
	}

	public int getFlags() {
		return flags;
	}

	public void setFlags(int flags) {
		this.flags = flags;
	}

	public long getIntervalMs() {
		return intervalMs;
	}

	public void setIntervalMs(long intervalMs) {
		this.intervalMs = intervalMs;
	}

	public int getCounts() {
		return counts;
	}

	public void setCounts(int counts) {
		this.counts = counts;
	}

	public int getTriggers() {
		return triggers;
	}

	public void setTriggers(int triggers) {
		this.triggers = triggers;
	}

	public int getNumberOfBands() {
		return numberOfBands;
	}

	public void setNumberOfBands(int numberOfBands) {
		this.numberOfBands = numberOfBands;
	}

	public int[] getBands() {
		return bands;
	}

	public void setBands(int[] bands) {
		this.bands = bands;
	}

	public float getHvTemperature() {
		return hvTemperature;
	}

	public void setHvTemperature(float hvTemperature) {
		this.hvTemperature = hvTemperature;
	}

	public float getAmplifierTemperature() {
		return amplifierTemperature;
	}

	public void setAmplifierTemperature(float amplifierTemperature) {
		this.amplifierTemperature = amplifierTemperature;
	}

	public float getSipmTemperature() {
		return sipmTemperature;
	}

	public void setSipmTemperature(float sipmTemperature) {
		this.sipmTemperature = sipmTemperature;
	}

	public float getMcuTemperature() {
		return mcuTemperature;
	}

	public void setMcuTemperature(float mcuTemperature) {
		this.mcuTemperature = mcuTemperature;
	}

	public int getVbias() {
		return vbias;
	}

	public void setVbias(int vbias) {
		this.vbias = vbias;
	}

	public int getPotHv() {
		return potHv;
	}

	public void setPotHv(int potHv) {
		this.potHv = potHv;
	}

	public int getPotAmplifier() {
		return potAmplifier;
	}

	public void setPotAmplifier(int potAmplifier) {
		this.potAmplifier = potAmplifier;
	}

	public int getPotDetector() {
		return potDetector;
	}

	public void setPotDetector(int potDetector) {
		this.potDetector = potDetector;
	}

	public float getRestMv() {
		return restMv;
	}

	public void setRestMv(float restMv) {
		this.restMv = restMv;
	}

	public float getRestNoiseMv() {
		return restNoiseMv;
	}

	public void setRestNoiseMv(float restNoiseMv) {
		this.restNoiseMv = restNoiseMv;
	}

	public int getBaselineCps() {
		return baselineCps;
	}

	public void setBaselineCps(int baselineCps) {
		this.baselineCps = baselineCps;
	}

	public int getProductId() {
		return productId;
	}

	public void setProductId(int productId) {
		this.productId = productId;
	}

	public int getProductLength() {
		return productLength;
	}

	public void setProductLength(int productLength) {
		this.productLength = productLength;
	}

	public long getProductAgeMs() {
		return productAgeMs;
	}

	public void setProductAgeMs(long productAgeMs) {
		this.productAgeMs = productAgeMs;
	}

	public int getLightXn() {
		return lightXn;
	}

	public void setLightXn(int lightXn) {
		this.lightXn = lightXn;
	}

	public int getLightXp() {
		return lightXp;
	}

	public void setLightXp(int lightXp) {
		this.lightXp = lightXp;
	}

	public int getLightYn() {
		return lightYn;
	}

	public void setLightYn(int lightYn) {
		this.lightYn = lightYn;
	}

	public int getLightYp() {
		return lightYp;
	}

	public void setLightYp(int lightYp) {
		this.lightYp = lightYp;
	}

	public int getLightZn() {
		return lightZn;
	}

	public void setLightZn(int lightZn) {
		this.lightZn = lightZn;
	}

	public int getLightZp() {
		return lightZp;
	}

	public void setLightZp(int lightZp) {
		this.lightZp = lightZp;
	}

	public int getBelowThreshold() {
		return belowThreshold;
	}

	public void setBelowThreshold(int belowThreshold) {
		this.belowThreshold = belowThreshold;
	}

	public int getPileup() {
		return pileup;
	}

	public void setPileup(int pileup) {
		this.pileup = pileup;
	}

	public long getLiveMs() {
		return liveMs;
	}

	public void setLiveMs(long liveMs) {
		this.liveMs = liveMs;
	}

	public long getStatTriggers() {
		return statTriggers;
	}

	public void setStatTriggers(long statTriggers) {
		this.statTriggers = statTriggers;
	}

	public long getStatAccepted() {
		return statAccepted;
	}

	public void setStatAccepted(long statAccepted) {
		this.statAccepted = statAccepted;
	}

	public long getStatBelowThreshold() {
		return statBelowThreshold;
	}

	public void setStatBelowThreshold(long statBelowThreshold) {
		this.statBelowThreshold = statBelowThreshold;
	}

	public long getStatPileup() {
		return statPileup;
	}

	public void setStatPileup(long statPileup) {
		this.statPileup = statPileup;
	}

	public long getStatBusy() {
		return statBusy;
	}

	public void setStatBusy(long statBusy) {
		this.statBusy = statBusy;
	}

	public long getStatLiveMs() {
		return statLiveMs;
	}

	public void setStatLiveMs(long statLiveMs) {
		this.statLiveMs = statLiveMs;
	}

	public long[] getStatEdgeDelay() {
		return statEdgeDelay;
	}

	public void setStatEdgeDelay(long[] statEdgeDelay) {
		this.statEdgeDelay = statEdgeDelay;
	}

	public long getUptime() {
		return uptime;
	}

	public void setUptime(long uptime) {
		this.uptime = uptime;
	}

	public int getTelemetryFlags() {
		return telemetryFlags;
	}

	public void setTelemetryFlags(int telemetryFlags) {
		this.telemetryFlags = telemetryFlags;
	}

	public long getTotalCounts() {
		return totalCounts;
	}

	public void setTotalCounts(long totalCounts) {
		this.totalCounts = totalCounts;
	}

	public boolean isSensing() {
		return sensing;
	}

	public void setSensing(boolean sensing) {
		this.sensing = sensing;
	}

	public boolean isEvent() {
		return event;
	}

	public void setEvent(boolean event) {
		this.event = event;
	}

	public boolean isProductReady() {
		return productReady;
	}

	public void setProductReady(boolean productReady) {
		this.productReady = productReady;
	}

	public boolean isSaturated() {
		return saturated;
	}

	public void setSaturated(boolean saturated) {
		this.saturated = saturated;
	}

	public boolean isDriftStep() {
		return driftStep;
	}

	public void setDriftStep(boolean driftStep) {
		this.driftStep = driftStep;
	}

	public boolean isDiagMode() {
		return diagMode;
	}

	public void setDiagMode(boolean diagMode) {
		this.diagMode = diagMode;
	}

	public boolean isFrozen() {
		return frozen;
	}

	public void setFrozen(boolean frozen) {
		this.frozen = frozen;
	}

	public boolean isHvTrip() {
		return hvTrip;
	}

	public void setHvTrip(boolean hvTrip) {
		this.hvTrip = hvTrip;
	}

	public boolean isTelemetrySensing() {
		return telemetrySensing;
	}

	public void setTelemetrySensing(boolean telemetrySensing) {
		this.telemetrySensing = telemetrySensing;
	}

	public boolean isTelemetryEvent() {
		return telemetryEvent;
	}

	public void setTelemetryEvent(boolean telemetryEvent) {
		this.telemetryEvent = telemetryEvent;
	}

	public boolean isTelemetryProductReady() {
		return telemetryProductReady;
	}

	public void setTelemetryProductReady(boolean telemetryProductReady) {
		this.telemetryProductReady = telemetryProductReady;
	}

	public boolean isTelemetryDriftCompensation() {
		return telemetryDriftCompensation;
	}

	public void setTelemetryDriftCompensation(boolean telemetryDriftCompensation) {
		this.telemetryDriftCompensation = telemetryDriftCompensation;
	}

	public boolean isTelemetryDiagMode() {
		return telemetryDiagMode;
	}

	public void setTelemetryDiagMode(boolean telemetryDiagMode) {
		this.telemetryDiagMode = telemetryDiagMode;
	}

	public boolean isTelemetryFrozen() {
		return telemetryFrozen;
	}

	public void setTelemetryFrozen(boolean telemetryFrozen) {
		this.telemetryFrozen = telemetryFrozen;
	}

	public boolean isTelemetryHvTrip() {
		return telemetryHvTrip;
	}

	public void setTelemetryHvTrip(boolean telemetryHvTrip) {
		this.telemetryHvTrip = telemetryHvTrip;
	}

}
