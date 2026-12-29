package ru.r2cloud.jradio.rs18s;

import java.io.IOException;

import ru.r2cloud.jradio.util.LittleEndianDataInputStream;

public class UhfTelemetry {

	private long clearTimer;
	private long rfAx25RxPackets;
	private long rfUspRxPackets;
	private int ax25Overflow;
	private int rfRxPackets;
	private int canRxPackets;
	private int rfTxPackets;
	private int can1TxPackets;
	private int dropPackets;
	private int rxHangups;
	private int txHangups;
	private int rxFifoOverflows;
	private int txFifoUnderflows;
	private int txLoad;
	private long totalViterbiBits;
	private long viterbiBitErrors;
	private float viterbiBer;
	private long rsByteErrors;
	private long invalidPls;
	private long failedRsDecoding;
	private long falsePreSyncs;
	private long i2cResets;
	private long debugCounter;
	private int can2TxPackets;

	public UhfTelemetry() {
		// do nothing
	}

	public UhfTelemetry(LittleEndianDataInputStream dis) throws IOException {
		clearTimer = dis.readLong();
		rfAx25RxPackets = dis.readUnsignedInt();
		rfUspRxPackets = dis.readUnsignedInt();
		ax25Overflow = dis.readInt();
		rfRxPackets = dis.readInt();
		canRxPackets = dis.readInt();
		rfTxPackets = dis.readInt();
		can1TxPackets = dis.readInt();
		dropPackets = dis.readInt();
		rxHangups = dis.readInt();
		txHangups = dis.readInt();
		rxFifoOverflows = dis.readInt();
		txFifoUnderflows = dis.readInt();
		txLoad = dis.readInt();
		totalViterbiBits = dis.readUnsignedInt();
		viterbiBitErrors = dis.readUnsignedInt();
		viterbiBer = dis.readFloat();
		rsByteErrors = dis.readUnsignedInt();
		invalidPls = dis.readUnsignedInt();
		failedRsDecoding = dis.readUnsignedInt();
		falsePreSyncs = dis.readUnsignedInt();
		i2cResets = dis.readUnsignedInt();
		debugCounter = dis.readUnsignedInt();
		can2TxPackets = dis.readInt();
	}

	public long getClearTimer() {
		return clearTimer;
	}

	public void setClearTimer(long clearTimer) {
		this.clearTimer = clearTimer;
	}

	public long getRfAx25RxPackets() {
		return rfAx25RxPackets;
	}

	public void setRfAx25RxPackets(long rfAx25RxPackets) {
		this.rfAx25RxPackets = rfAx25RxPackets;
	}

	public long getRfUspRxPackets() {
		return rfUspRxPackets;
	}

	public void setRfUspRxPackets(long rfUspRxPackets) {
		this.rfUspRxPackets = rfUspRxPackets;
	}

	public int getAx25Overflow() {
		return ax25Overflow;
	}

	public void setAx25Overflow(int ax25Overflow) {
		this.ax25Overflow = ax25Overflow;
	}

	public int getRfRxPackets() {
		return rfRxPackets;
	}

	public void setRfRxPackets(int rfRxPackets) {
		this.rfRxPackets = rfRxPackets;
	}

	public int getCanRxPackets() {
		return canRxPackets;
	}

	public void setCanRxPackets(int canRxPackets) {
		this.canRxPackets = canRxPackets;
	}

	public int getRfTxPackets() {
		return rfTxPackets;
	}

	public void setRfTxPackets(int rfTxPackets) {
		this.rfTxPackets = rfTxPackets;
	}

	public int getCan1TxPackets() {
		return can1TxPackets;
	}

	public void setCan1TxPackets(int can1TxPackets) {
		this.can1TxPackets = can1TxPackets;
	}

	public int getDropPackets() {
		return dropPackets;
	}

	public void setDropPackets(int dropPackets) {
		this.dropPackets = dropPackets;
	}

	public int getRxHangups() {
		return rxHangups;
	}

	public void setRxHangups(int rxHangups) {
		this.rxHangups = rxHangups;
	}

	public int getTxHangups() {
		return txHangups;
	}

	public void setTxHangups(int txHangups) {
		this.txHangups = txHangups;
	}

	public int getRxFifoOverflows() {
		return rxFifoOverflows;
	}

	public void setRxFifoOverflows(int rxFifoOverflows) {
		this.rxFifoOverflows = rxFifoOverflows;
	}

	public int getTxFifoUnderflows() {
		return txFifoUnderflows;
	}

	public void setTxFifoUnderflows(int txFifoUnderflows) {
		this.txFifoUnderflows = txFifoUnderflows;
	}

	public int getTxLoad() {
		return txLoad;
	}

	public void setTxLoad(int txLoad) {
		this.txLoad = txLoad;
	}

	public long getTotalViterbiBits() {
		return totalViterbiBits;
	}

	public void setTotalViterbiBits(long totalViterbiBits) {
		this.totalViterbiBits = totalViterbiBits;
	}

	public long getViterbiBitErrors() {
		return viterbiBitErrors;
	}

	public void setViterbiBitErrors(long viterbiBitErrors) {
		this.viterbiBitErrors = viterbiBitErrors;
	}

	public float getViterbiBer() {
		return viterbiBer;
	}

	public void setViterbiBer(float viterbiBer) {
		this.viterbiBer = viterbiBer;
	}

	public long getRsByteErrors() {
		return rsByteErrors;
	}

	public void setRsByteErrors(long rsByteErrors) {
		this.rsByteErrors = rsByteErrors;
	}

	public long getInvalidPls() {
		return invalidPls;
	}

	public void setInvalidPls(long invalidPls) {
		this.invalidPls = invalidPls;
	}

	public long getFailedRsDecoding() {
		return failedRsDecoding;
	}

	public void setFailedRsDecoding(long failedRsDecoding) {
		this.failedRsDecoding = failedRsDecoding;
	}

	public long getFalsePreSyncs() {
		return falsePreSyncs;
	}

	public void setFalsePreSyncs(long falsePreSyncs) {
		this.falsePreSyncs = falsePreSyncs;
	}

	public long getI2cResets() {
		return i2cResets;
	}

	public void setI2cResets(long i2cResets) {
		this.i2cResets = i2cResets;
	}

	public long getDebugCounter() {
		return debugCounter;
	}

	public void setDebugCounter(long debugCounter) {
		this.debugCounter = debugCounter;
	}

	public int getCan2TxPackets() {
		return can2TxPackets;
	}

	public void setCan2TxPackets(int can2TxPackets) {
		this.can2TxPackets = can2TxPackets;
	}

}
