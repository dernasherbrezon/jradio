package ru.r2cloud.jradio.suchai4;

import java.io.DataInputStream;
import java.io.IOException;

import ru.r2cloud.jradio.util.StreamUtils;

public class StatusData {

	private long index;
	private long timestamp;
	private long rtcDateTime;
	private long obcLastReset;
	private long obcHrsAlive;
	private long obcHrsWoReset;
	private long obcResetCounter;
	private long obcExecutedCmds;
	private long obcFailedCmds;
	private long comCountTm;
	private long comCountTc;
	private int comLastTc;
	private int fplLast;
	private long fplQueue;
	private long fplTable;
	private long comFreq;
	private long comTxPwr;
	private long comBaud;
	private long comBcnPeriod;
	private int epsVbatt;
	private long epsCurSun;
	private long epsCurSys;
	private int obcTemp1;
	private int epsTempBat0;
	private long samMachAction;
	private long samMachState;
	private long samMachLeft;
	private long samMachStep;
	private long samMachPayloads;
	private long mmMode;
	private long mmSciencemode;
	private long mmVbattLimit;
	private long mmLastTcLimit;
	private long splTable0;
	private long splCurrent0;
	private long splExec0;
	private long splRecovery;
	private long adsTleEpoch;
	private long adsTleLast;

	public StatusData() {
		// do nothing
	}

	public StatusData(DataInputStream dis) throws IOException {
		index = StreamUtils.readUnsignedInt(dis);
		timestamp = StreamUtils.readUnsignedInt(dis);
		rtcDateTime = StreamUtils.readUnsignedInt(dis);
		obcLastReset = StreamUtils.readUnsignedInt(dis);
		obcHrsAlive = StreamUtils.readUnsignedInt(dis);
		obcHrsWoReset = StreamUtils.readUnsignedInt(dis);
		obcResetCounter = StreamUtils.readUnsignedInt(dis);
		obcExecutedCmds = StreamUtils.readUnsignedInt(dis);
		obcFailedCmds = StreamUtils.readUnsignedInt(dis);
		comCountTm = StreamUtils.readUnsignedInt(dis);
		comCountTc = StreamUtils.readUnsignedInt(dis);
		comLastTc = dis.readInt();
		fplLast = dis.readInt();
		fplQueue = StreamUtils.readUnsignedInt(dis);
		fplTable = StreamUtils.readUnsignedInt(dis);
		comFreq = StreamUtils.readUnsignedInt(dis);
		comTxPwr = StreamUtils.readUnsignedInt(dis);
		comBaud = StreamUtils.readUnsignedInt(dis);
		comBcnPeriod = StreamUtils.readUnsignedInt(dis);
		epsVbatt = dis.readInt();
		epsCurSun = StreamUtils.readUnsignedInt(dis);
		epsCurSys = StreamUtils.readUnsignedInt(dis);
		obcTemp1 = dis.readInt();
		epsTempBat0 = dis.readInt();
		samMachAction = StreamUtils.readUnsignedInt(dis);
		samMachState = StreamUtils.readUnsignedInt(dis);
		samMachLeft = StreamUtils.readUnsignedInt(dis);
		samMachStep = StreamUtils.readUnsignedInt(dis);
		samMachPayloads = StreamUtils.readUnsignedInt(dis);
		mmMode = StreamUtils.readUnsignedInt(dis);
		mmSciencemode = StreamUtils.readUnsignedInt(dis);
		mmVbattLimit = StreamUtils.readUnsignedInt(dis);
		mmLastTcLimit = StreamUtils.readUnsignedInt(dis);
		splTable0 = StreamUtils.readUnsignedInt(dis);
		splCurrent0 = StreamUtils.readUnsignedInt(dis);
		splExec0 = StreamUtils.readUnsignedInt(dis);
		splRecovery = StreamUtils.readUnsignedInt(dis);
		adsTleEpoch = StreamUtils.readUnsignedInt(dis);
		adsTleLast = StreamUtils.readUnsignedInt(dis);
	}

	public long getIndex() {
		return index;
	}

	public void setIndex(long index) {
		this.index = index;
	}

	public long getTimestamp() {
		return timestamp;
	}

	public void setTimestamp(long timestamp) {
		this.timestamp = timestamp;
	}

	public long getRtcDateTime() {
		return rtcDateTime;
	}

	public void setRtcDateTime(long rtcDateTime) {
		this.rtcDateTime = rtcDateTime;
	}

	public long getObcLastReset() {
		return obcLastReset;
	}

	public void setObcLastReset(long obcLastReset) {
		this.obcLastReset = obcLastReset;
	}

	public long getObcHrsAlive() {
		return obcHrsAlive;
	}

	public void setObcHrsAlive(long obcHrsAlive) {
		this.obcHrsAlive = obcHrsAlive;
	}

	public long getObcHrsWoReset() {
		return obcHrsWoReset;
	}

	public void setObcHrsWoReset(long obcHrsWoReset) {
		this.obcHrsWoReset = obcHrsWoReset;
	}

	public long getObcResetCounter() {
		return obcResetCounter;
	}

	public void setObcResetCounter(long obcResetCounter) {
		this.obcResetCounter = obcResetCounter;
	}

	public long getObcExecutedCmds() {
		return obcExecutedCmds;
	}

	public void setObcExecutedCmds(long obcExecutedCmds) {
		this.obcExecutedCmds = obcExecutedCmds;
	}

	public long getObcFailedCmds() {
		return obcFailedCmds;
	}

	public void setObcFailedCmds(long obcFailedCmds) {
		this.obcFailedCmds = obcFailedCmds;
	}

	public long getComCountTm() {
		return comCountTm;
	}

	public void setComCountTm(long comCountTm) {
		this.comCountTm = comCountTm;
	}

	public long getComCountTc() {
		return comCountTc;
	}

	public void setComCountTc(long comCountTc) {
		this.comCountTc = comCountTc;
	}

	public int getComLastTc() {
		return comLastTc;
	}

	public void setComLastTc(int comLastTc) {
		this.comLastTc = comLastTc;
	}

	public int getFplLast() {
		return fplLast;
	}

	public void setFplLast(int fplLast) {
		this.fplLast = fplLast;
	}

	public long getFplQueue() {
		return fplQueue;
	}

	public void setFplQueue(long fplQueue) {
		this.fplQueue = fplQueue;
	}

	public long getFplTable() {
		return fplTable;
	}

	public void setFplTable(long fplTable) {
		this.fplTable = fplTable;
	}

	public long getComFreq() {
		return comFreq;
	}

	public void setComFreq(long comFreq) {
		this.comFreq = comFreq;
	}

	public long getComTxPwr() {
		return comTxPwr;
	}

	public void setComTxPwr(long comTxPwr) {
		this.comTxPwr = comTxPwr;
	}

	public long getComBaud() {
		return comBaud;
	}

	public void setComBaud(long comBaud) {
		this.comBaud = comBaud;
	}

	public long getComBcnPeriod() {
		return comBcnPeriod;
	}

	public void setComBcnPeriod(long comBcnPeriod) {
		this.comBcnPeriod = comBcnPeriod;
	}

	public int getEpsVbatt() {
		return epsVbatt;
	}

	public void setEpsVbatt(int epsVbatt) {
		this.epsVbatt = epsVbatt;
	}

	public long getEpsCurSun() {
		return epsCurSun;
	}

	public void setEpsCurSun(long epsCurSun) {
		this.epsCurSun = epsCurSun;
	}

	public long getEpsCurSys() {
		return epsCurSys;
	}

	public void setEpsCurSys(long epsCurSys) {
		this.epsCurSys = epsCurSys;
	}

	public int getObcTemp1() {
		return obcTemp1;
	}

	public void setObcTemp1(int obcTemp1) {
		this.obcTemp1 = obcTemp1;
	}

	public int getEpsTempBat0() {
		return epsTempBat0;
	}

	public void setEpsTempBat0(int epsTempBat0) {
		this.epsTempBat0 = epsTempBat0;
	}

	public long getSamMachAction() {
		return samMachAction;
	}

	public void setSamMachAction(long samMachAction) {
		this.samMachAction = samMachAction;
	}

	public long getSamMachState() {
		return samMachState;
	}

	public void setSamMachState(long samMachState) {
		this.samMachState = samMachState;
	}

	public long getSamMachLeft() {
		return samMachLeft;
	}

	public void setSamMachLeft(long samMachLeft) {
		this.samMachLeft = samMachLeft;
	}

	public long getSamMachStep() {
		return samMachStep;
	}

	public void setSamMachStep(long samMachStep) {
		this.samMachStep = samMachStep;
	}

	public long getSamMachPayloads() {
		return samMachPayloads;
	}

	public void setSamMachPayloads(long samMachPayloads) {
		this.samMachPayloads = samMachPayloads;
	}

	public long getMmMode() {
		return mmMode;
	}

	public void setMmMode(long mmMode) {
		this.mmMode = mmMode;
	}

	public long getMmSciencemode() {
		return mmSciencemode;
	}

	public void setMmSciencemode(long mmSciencemode) {
		this.mmSciencemode = mmSciencemode;
	}

	public long getMmVbattLimit() {
		return mmVbattLimit;
	}

	public void setMmVbattLimit(long mmVbattLimit) {
		this.mmVbattLimit = mmVbattLimit;
	}

	public long getMmLastTcLimit() {
		return mmLastTcLimit;
	}

	public void setMmLastTcLimit(long mmLastTcLimit) {
		this.mmLastTcLimit = mmLastTcLimit;
	}

	public long getSplTable0() {
		return splTable0;
	}

	public void setSplTable0(long splTable0) {
		this.splTable0 = splTable0;
	}

	public long getSplCurrent0() {
		return splCurrent0;
	}

	public void setSplCurrent0(long splCurrent0) {
		this.splCurrent0 = splCurrent0;
	}

	public long getSplExec0() {
		return splExec0;
	}

	public void setSplExec0(long splExec0) {
		this.splExec0 = splExec0;
	}

	public long getSplRecovery() {
		return splRecovery;
	}

	public void setSplRecovery(long splRecovery) {
		this.splRecovery = splRecovery;
	}

	public long getAdsTleEpoch() {
		return adsTleEpoch;
	}

	public void setAdsTleEpoch(long adsTleEpoch) {
		this.adsTleEpoch = adsTleEpoch;
	}

	public long getAdsTleLast() {
		return adsTleLast;
	}

	public void setAdsTleLast(long adsTleLast) {
		this.adsTleLast = adsTleLast;
	}

}
