package ru.r2cloud.jradio.rs18s;

import java.io.IOException;
import ru.r2cloud.jradio.util.LittleEndianDataInputStream;

/**
 * Common header of the payload supervisor beacons (pl_beacon_head)
 */
public class SupervisorHeader {

	private long timestamp;
	private long lastGsContact;
	private int statusFlags;
	private int nodesPresent;
	private int muxpos;
	private int nodePowerStatus;
	private int nodeResetStatus;
	private long clusterTxBytes;
	private long clusterRxBytes;
	private long sbcLastReply;
	private long logSequence;
	private int activeSchedules;
	private int schedulerQueueLength;
	private int busCurrent;
	private int busCurrentMax;
	private boolean safeMode;
	private boolean lowPower;
	private boolean timeLock;
	private boolean overcurrent;
	private boolean orbitValid;
	private boolean sstvEvent;
	private boolean sstvHeld;
	private boolean speedStep;

	public SupervisorHeader() {
		// do nothing
	}

	public SupervisorHeader(LittleEndianDataInputStream dis) throws IOException {
		timestamp = dis.readUnsignedInt();
		lastGsContact = dis.readUnsignedInt();
		statusFlags = dis.readUnsignedByte();
		nodesPresent = dis.readUnsignedByte();
		muxpos = dis.readUnsignedByte();
		nodePowerStatus = dis.readUnsignedByte();
		nodeResetStatus = dis.readUnsignedByte();
		clusterTxBytes = dis.readUnsignedInt();
		clusterRxBytes = dis.readUnsignedInt();
		sbcLastReply = dis.readUnsignedInt();
		logSequence = dis.readUnsignedInt();
		activeSchedules = dis.readUnsignedByte();
		schedulerQueueLength = dis.readUnsignedByte();
		busCurrent = dis.readUnsignedShort();
		busCurrentMax = dis.readUnsignedShort();
		safeMode = (statusFlags & 0x01) != 0;
		lowPower = (statusFlags & 0x02) != 0;
		timeLock = (statusFlags & 0x04) != 0;
		overcurrent = (statusFlags & 0x08) != 0;
		orbitValid = (statusFlags & 0x10) != 0;
		sstvEvent = (statusFlags & 0x20) != 0;
		sstvHeld = (statusFlags & 0x40) != 0;
		speedStep = (statusFlags & 0x80) != 0;
	}

	public long getTimestamp() {
		return timestamp;
	}

	public void setTimestamp(long timestamp) {
		this.timestamp = timestamp;
	}

	public long getLastGsContact() {
		return lastGsContact;
	}

	public void setLastGsContact(long lastGsContact) {
		this.lastGsContact = lastGsContact;
	}

	public int getStatusFlags() {
		return statusFlags;
	}

	public void setStatusFlags(int statusFlags) {
		this.statusFlags = statusFlags;
	}

	public int getNodesPresent() {
		return nodesPresent;
	}

	public void setNodesPresent(int nodesPresent) {
		this.nodesPresent = nodesPresent;
	}

	public int getMuxpos() {
		return muxpos;
	}

	public void setMuxpos(int muxpos) {
		this.muxpos = muxpos;
	}

	public int getNodePowerStatus() {
		return nodePowerStatus;
	}

	public void setNodePowerStatus(int nodePowerStatus) {
		this.nodePowerStatus = nodePowerStatus;
	}

	public int getNodeResetStatus() {
		return nodeResetStatus;
	}

	public void setNodeResetStatus(int nodeResetStatus) {
		this.nodeResetStatus = nodeResetStatus;
	}

	public long getClusterTxBytes() {
		return clusterTxBytes;
	}

	public void setClusterTxBytes(long clusterTxBytes) {
		this.clusterTxBytes = clusterTxBytes;
	}

	public long getClusterRxBytes() {
		return clusterRxBytes;
	}

	public void setClusterRxBytes(long clusterRxBytes) {
		this.clusterRxBytes = clusterRxBytes;
	}

	public long getSbcLastReply() {
		return sbcLastReply;
	}

	public void setSbcLastReply(long sbcLastReply) {
		this.sbcLastReply = sbcLastReply;
	}

	public long getLogSequence() {
		return logSequence;
	}

	public void setLogSequence(long logSequence) {
		this.logSequence = logSequence;
	}

	public int getActiveSchedules() {
		return activeSchedules;
	}

	public void setActiveSchedules(int activeSchedules) {
		this.activeSchedules = activeSchedules;
	}

	public int getSchedulerQueueLength() {
		return schedulerQueueLength;
	}

	public void setSchedulerQueueLength(int schedulerQueueLength) {
		this.schedulerQueueLength = schedulerQueueLength;
	}

	public int getBusCurrent() {
		return busCurrent;
	}

	public void setBusCurrent(int busCurrent) {
		this.busCurrent = busCurrent;
	}

	public int getBusCurrentMax() {
		return busCurrentMax;
	}

	public void setBusCurrentMax(int busCurrentMax) {
		this.busCurrentMax = busCurrentMax;
	}

	public boolean isSafeMode() {
		return safeMode;
	}

	public void setSafeMode(boolean safeMode) {
		this.safeMode = safeMode;
	}

	public boolean isLowPower() {
		return lowPower;
	}

	public void setLowPower(boolean lowPower) {
		this.lowPower = lowPower;
	}

	public boolean isTimeLock() {
		return timeLock;
	}

	public void setTimeLock(boolean timeLock) {
		this.timeLock = timeLock;
	}

	public boolean isOvercurrent() {
		return overcurrent;
	}

	public void setOvercurrent(boolean overcurrent) {
		this.overcurrent = overcurrent;
	}

	public boolean isOrbitValid() {
		return orbitValid;
	}

	public void setOrbitValid(boolean orbitValid) {
		this.orbitValid = orbitValid;
	}

	public boolean isSstvEvent() {
		return sstvEvent;
	}

	public void setSstvEvent(boolean sstvEvent) {
		this.sstvEvent = sstvEvent;
	}

	public boolean isSstvHeld() {
		return sstvHeld;
	}

	public void setSstvHeld(boolean sstvHeld) {
		this.sstvHeld = sstvHeld;
	}

	public boolean isSpeedStep() {
		return speedStep;
	}

	public void setSpeedStep(boolean speedStep) {
		this.speedStep = speedStep;
	}

}
