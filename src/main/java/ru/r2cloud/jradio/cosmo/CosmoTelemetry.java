package ru.r2cloud.jradio.cosmo;

import java.io.DataInputStream;
import java.io.IOException;

import ru.r2cloud.jradio.util.BitInputStream;

public class CosmoTelemetry {

	private double bcnAdcsTaiSec;
	private long bcnTimeSinceBoot;
	private long bcnHrCycCtSafe;
	private long bcnSecInMode;
	private int bcnAdcsBodRt1;
	private int bcnAdcsBodRt2;
	private int bcnAdcsBodRt3;
	private int bcnAdcsAttResid1;
	private int bcnAdcsAttResid2;
	private int bcnAdcsAttResid3;
	private int bcnAdcsGpsPosEcef1;
	private int bcnAdcsGpsPosEcef2;
	private int bcnAdcsGpsPosEcef3;
	private int bcnCmdRxCt;
	private int bcnCmdRejCt;
	private int bcnCmdSuccCt;
	private int bcnPldPassCt;
	private int bcnPldPassErr;
	private int bcnPldPktCt;
	private int bcnPld5V0RegT;
	private int bcnPld3V3RegT;
	private int bcnPldSb1T;
	private int bcnPldSb2T;
	private int bcnPldVrumT1;
	private int bcnPldVrumT2;
	private int bcnPldPktRxCt;
	private int bcnPldPktAckCt;
	private int bcnPldPktNackCt;
	private int bcnPldErrReg00;
	private int bcnPldErrReg01;
	private int bcnPldErrReg10;
	private int bcnPldErrReg11;
	private int bcnSeqExecBufAuto;
	private int bcnSeqExecBufOp1;
	private int bcnSeqExecBufOp2;
	private int bcnSeqExecBufOp3;
	private int reusableSpare1;
	private long bcnStorePartWrLog;
	private long bcnStorePartRdLog;
	private long bcnStorePartWrAdcs;
	private long bcnStorePartRdAdcs;
	private long bcnStorePartWrHk;
	private long bcnStorePartRdHk;
	private long bcnStorePartWrSci;
	private long bcnStorePartRdSci;
	private int bcnFpRespCt;
	private int bcnBat1V;
	private int bcnBat2V;
	private int bcnBat1T;
	private int bcnBat2T;
	private int bcn3p3I;
	private int bcnCdhT;
	private int bcnSa1V;
	private int bcnSa1I;
	private int bcnSa2V;
	private int bcnSa2I;
	private int bcnEpsT;
	private int bcnEpsBusV;
	private int bcnEpsBusI;
	private int bcnXactV;
	private int bcnXactI;
	private int bcnUhfV;
	private int bcnUhfI;
	private int bcnSbdV;
	private int bcnSbdI;
	private int bcnVrumV;
	private int bcnVrumI;
	private int bcnGpsV;
	private int bcnGpsI;
	private int bcnBoomV;
	private int bcnBoomI;
	private int bcnIfbT1;
	private short bcnAdcsRw1T;
	private short bcnAdcsRwSp1;
	private short bcnAdcsRwSp2;
	private short bcnAdcsRwSp3;
	private int bcnSunPtErr;
	private short bcnMagVecBod1;
	private short bcnMagVecBod2;
	private short bcnMagVecBod3;
	private int bcnSbdPaI;
	private int bcnSbdPaT;
	private int bcnCmdFailCode;
	private int bcnVrumCmdRejRsn;
	private int bcnCltHrLeft;
	private int bcnCltCt;
	private int bcnSysMode;
	private int bcnUhfAlive;
	private int reusableSpare2;
	private boolean bcnPldPwrCycVrum;
	private boolean bcnPldPwrOffVrum;
	private boolean bcnPldStatStVrum;
	private boolean bcnPldTimeStVrum;
	private int bcnPldAliveStVrum;
	private int reusableSpare3;
	private boolean bcnPldPwrCycBoom;
	private boolean bcnPldPwrOffBoom;
	private boolean bcnPldStatStBoom;
	private boolean bcnPldTimeStBoom;
	private int bcnPldAliveStBoom;
	private byte bcnUhfT;
	private int bcnSeqStateAuto;
	private int bcnSeqStateOp1;
	private int bcnSeqStateOp2;
	private int bcnSeqStateOp3;
	private boolean reusableSpare4;
	private boolean reusableSpare5;
	private boolean reusableSpare6;
	private boolean reusableSpare7;
	private boolean reusableSpare8;
	private boolean reusableSpare9;
	private boolean bcnHtrPwrStateBat2;
	private boolean bcnHtrPwrStateBat1;
	private boolean reusableSpare10;
	private boolean bcnPwrStateBoom;
	private boolean bcnPwrStateGps;
	private boolean bcnPwrStateUnused;
	private boolean bcnPwrStateVrum;
	private boolean bcnPwrStateSbd;
	private boolean bcnPwrStateUhf;
	private boolean bcnPwrStateAdcs;
	private int bcnFpTaskState;
	private int bcnFpStateWp23;
	private int bcnFpStateWp22;
	private int bcnFpStateWp21;
	private int bcnFpStateWp20;
	private int bcnFpStateWp19;
	private int bcnFpStateWp18;
	private int bcnFpStateWp17;
	private int bcnFpStateWp16;
	private int bcnFpStateWp15;
	private int bcnFpStateWp14;
	private int bcnFpStateWp13;
	private int bcnFpStateWp12;
	private int bcnFpStateWp11;
	private int bcnFpStateWp10;
	private int bcnFpStateWp9;
	private int bcnFpStateWp8;
	private int bcnFpStateWp7;
	private int bcnFpStateWp6;
	private int bcnFpStateWp5;
	private int bcnFpStateWp4;
	private int bcnFpStateWp3;
	private int bcnFpStateWp2;
	private int bcnFpStateWp1;
	private int bcnFpStateWp0;
	private int bcnAdcsAlive;
	private boolean bcnAdcsAttVld;
	private boolean bcnAdcsRefVld;
	private boolean bcnAdcsTimeVld;
	private boolean bcnAdcsMode;
	private boolean bcnAdcsRecSunPt;
	private int bcnAdcsSunPtState;
	private int bcnAdcsCmdAcc;
	private int bcnAdcsCmdFail;
	private int bcnAdcsCmdStat;
	private int padding;
	private int padding2;
	private long checksum;

	public CosmoTelemetry() {
		// do nothing
	}

	public CosmoTelemetry(DataInputStream dis) throws IOException {
		bcnAdcsTaiSec = dis.readDouble();
		BitInputStream bis = new BitInputStream(dis);
		bcnTimeSinceBoot = bis.readUnsignedLong(32);
		bcnHrCycCtSafe = bis.readUnsignedLong(32);
		bcnSecInMode = bis.readUnsignedLong(32);
		bcnAdcsBodRt1 = bis.readInt();
		bcnAdcsBodRt2 = bis.readInt();
		bcnAdcsBodRt3 = bis.readInt();
		bcnAdcsAttResid1 = bis.readInt();
		bcnAdcsAttResid2 = bis.readInt();
		bcnAdcsAttResid3 = bis.readInt();
		bcnAdcsGpsPosEcef1 = bis.readInt();
		bcnAdcsGpsPosEcef2 = bis.readInt();
		bcnAdcsGpsPosEcef3 = bis.readInt();
		bcnCmdRxCt = bis.readUnsignedShort();
		bcnCmdRejCt = bis.readUnsignedShort();
		bcnCmdSuccCt = bis.readUnsignedShort();
		bcnPldPassCt = bis.readUnsignedShort();
		bcnPldPassErr = bis.readUnsignedShort();
		bcnPldPktCt = bis.readUnsignedShort();
		bcnPld5V0RegT = bis.readUnsignedShort();
		bcnPld3V3RegT = bis.readUnsignedShort();
		bcnPldSb1T = bis.readUnsignedShort();
		bcnPldSb2T = bis.readUnsignedShort();
		bcnPldVrumT1 = bis.readUnsignedShort();
		bcnPldVrumT2 = bis.readUnsignedShort();
		bcnPldPktRxCt = bis.readUnsignedShort();
		bcnPldPktAckCt = bis.readUnsignedShort();
		bcnPldPktNackCt = bis.readUnsignedShort();
		bcnPldErrReg00 = bis.readUnsignedShort();
		bcnPldErrReg01 = bis.readUnsignedShort();
		bcnPldErrReg10 = bis.readUnsignedShort();
		bcnPldErrReg11 = bis.readUnsignedShort();
		bcnSeqExecBufAuto = bis.readUnsignedShort();
		bcnSeqExecBufOp1 = bis.readUnsignedShort();
		bcnSeqExecBufOp2 = bis.readUnsignedShort();
		bcnSeqExecBufOp3 = bis.readUnsignedShort();
		reusableSpare1 = bis.readUnsignedShort();
		bcnStorePartWrLog = bis.readUnsignedLong(32);
		bcnStorePartRdLog = bis.readUnsignedLong(32);
		bcnStorePartWrAdcs = bis.readUnsignedLong(32);
		bcnStorePartRdAdcs = bis.readUnsignedLong(32);
		bcnStorePartWrHk = bis.readUnsignedLong(32);
		bcnStorePartRdHk = bis.readUnsignedLong(32);
		bcnStorePartWrSci = bis.readUnsignedLong(32);
		bcnStorePartRdSci = bis.readUnsignedLong(32);
		bcnFpRespCt = bis.readUnsignedShort();
		bcnBat1V = bis.readUnsignedShort();
		bcnBat2V = bis.readUnsignedShort();
		bcnBat1T = bis.readUnsignedShort();
		bcnBat2T = bis.readUnsignedShort();
		bcn3p3I = bis.readUnsignedShort();
		bcnCdhT = bis.readUnsignedShort();
		bcnSa1V = bis.readUnsignedShort();
		bcnSa1I = bis.readUnsignedShort();
		bcnSa2V = bis.readUnsignedShort();
		bcnSa2I = bis.readUnsignedShort();
		bcnEpsT = bis.readUnsignedShort();
		bcnEpsBusV = bis.readUnsignedShort();
		bcnEpsBusI = bis.readUnsignedShort();
		bcnXactV = bis.readUnsignedShort();
		bcnXactI = bis.readUnsignedShort();
		bcnUhfV = bis.readUnsignedShort();
		bcnUhfI = bis.readUnsignedShort();
		bcnSbdV = bis.readUnsignedShort();
		bcnSbdI = bis.readUnsignedShort();
		bcnVrumV = bis.readUnsignedShort();
		bcnVrumI = bis.readUnsignedShort();
		bcnGpsV = bis.readUnsignedShort();
		bcnGpsI = bis.readUnsignedShort();
		bcnBoomV = bis.readUnsignedShort();
		bcnBoomI = bis.readUnsignedShort();
		bcnIfbT1 = bis.readUnsignedShort();
		bcnAdcsRw1T = bis.readShort();
		bcnAdcsRwSp1 = bis.readShort();
		bcnAdcsRwSp2 = bis.readShort();
		bcnAdcsRwSp3 = bis.readShort();
		bcnSunPtErr = bis.readUnsignedShort();
		bcnMagVecBod1 = bis.readShort();
		bcnMagVecBod2 = bis.readShort();
		bcnMagVecBod3 = bis.readShort();
		bcnSbdPaI = bis.readUnsignedShort();
		bcnSbdPaT = bis.readUnsignedShort();
		bcnCmdFailCode = bis.readUnsignedByte();
		bcnVrumCmdRejRsn = bis.readUnsignedByte();
		bcnCltHrLeft = bis.readUnsignedByte();
		bcnCltCt = bis.readUnsignedByte();
		bcnSysMode = bis.readUnsignedByte();
		bcnUhfAlive = bis.readUnsignedByte();
		reusableSpare2 = bis.readUnsignedInt(2);
		bcnPldPwrCycVrum = bis.readBoolean();
		bcnPldPwrOffVrum = bis.readBoolean();
		bcnPldStatStVrum = bis.readBoolean();
		bcnPldTimeStVrum = bis.readBoolean();
		bcnPldAliveStVrum = bis.readUnsignedInt(2);
		reusableSpare3 = bis.readUnsignedInt(2);
		bcnPldPwrCycBoom = bis.readBoolean();
		bcnPldPwrOffBoom = bis.readBoolean();
		bcnPldStatStBoom = bis.readBoolean();
		bcnPldTimeStBoom = bis.readBoolean();
		bcnPldAliveStBoom = bis.readUnsignedInt(2);
		bcnUhfT = bis.readByte();
		bcnSeqStateAuto = bis.readUnsignedByte();
		bcnSeqStateOp1 = bis.readUnsignedByte();
		bcnSeqStateOp2 = bis.readUnsignedByte();
		bcnSeqStateOp3 = bis.readUnsignedByte();
		reusableSpare4 = bis.readBoolean();
		reusableSpare5 = bis.readBoolean();
		reusableSpare6 = bis.readBoolean();
		reusableSpare7 = bis.readBoolean();
		reusableSpare8 = bis.readBoolean();
		reusableSpare9 = bis.readBoolean();
		bcnHtrPwrStateBat2 = bis.readBoolean();
		bcnHtrPwrStateBat1 = bis.readBoolean();
		reusableSpare10 = bis.readBoolean();
		bcnPwrStateBoom = bis.readBoolean();
		bcnPwrStateGps = bis.readBoolean();
		bcnPwrStateUnused = bis.readBoolean();
		bcnPwrStateVrum = bis.readBoolean();
		bcnPwrStateSbd = bis.readBoolean();
		bcnPwrStateUhf = bis.readBoolean();
		bcnPwrStateAdcs = bis.readBoolean();
		bcnFpTaskState = bis.readUnsignedByte();
		bcnFpStateWp23 = bis.readUnsignedInt(2);
		bcnFpStateWp22 = bis.readUnsignedInt(2);
		bcnFpStateWp21 = bis.readUnsignedInt(2);
		bcnFpStateWp20 = bis.readUnsignedInt(2);
		bcnFpStateWp19 = bis.readUnsignedInt(2);
		bcnFpStateWp18 = bis.readUnsignedInt(2);
		bcnFpStateWp17 = bis.readUnsignedInt(2);
		bcnFpStateWp16 = bis.readUnsignedInt(2);
		bcnFpStateWp15 = bis.readUnsignedInt(2);
		bcnFpStateWp14 = bis.readUnsignedInt(2);
		bcnFpStateWp13 = bis.readUnsignedInt(2);
		bcnFpStateWp12 = bis.readUnsignedInt(2);
		bcnFpStateWp11 = bis.readUnsignedInt(2);
		bcnFpStateWp10 = bis.readUnsignedInt(2);
		bcnFpStateWp9 = bis.readUnsignedInt(2);
		bcnFpStateWp8 = bis.readUnsignedInt(2);
		bcnFpStateWp7 = bis.readUnsignedInt(2);
		bcnFpStateWp6 = bis.readUnsignedInt(2);
		bcnFpStateWp5 = bis.readUnsignedInt(2);
		bcnFpStateWp4 = bis.readUnsignedInt(2);
		bcnFpStateWp3 = bis.readUnsignedInt(2);
		bcnFpStateWp2 = bis.readUnsignedInt(2);
		bcnFpStateWp1 = bis.readUnsignedInt(2);
		bcnFpStateWp0 = bis.readUnsignedInt(2);
		bcnAdcsAlive = bis.readUnsignedByte();
		bcnAdcsAttVld = bis.readBoolean();
		bcnAdcsRefVld = bis.readBoolean();
		bcnAdcsTimeVld = bis.readBoolean();
		bcnAdcsMode = bis.readBoolean();
		bcnAdcsRecSunPt = bis.readBoolean();
		bcnAdcsSunPtState = bis.readUnsignedInt(3);
		bcnAdcsCmdAcc = bis.readUnsignedByte();
		bcnAdcsCmdFail = bis.readUnsignedByte();
		bcnAdcsCmdStat = bis.readUnsignedByte();
		padding = bis.readUnsignedShort();
		padding2 = bis.readUnsignedByte();
		checksum = bis.readUnsignedLong(32);
	}

	public double getBcnAdcsTaiSec() {
		return bcnAdcsTaiSec;
	}

	public void setBcnAdcsTaiSec(double bcnAdcsTaiSec) {
		this.bcnAdcsTaiSec = bcnAdcsTaiSec;
	}

	public long getBcnTimeSinceBoot() {
		return bcnTimeSinceBoot;
	}

	public void setBcnTimeSinceBoot(long bcnTimeSinceBoot) {
		this.bcnTimeSinceBoot = bcnTimeSinceBoot;
	}

	public long getBcnHrCycCtSafe() {
		return bcnHrCycCtSafe;
	}

	public void setBcnHrCycCtSafe(long bcnHrCycCtSafe) {
		this.bcnHrCycCtSafe = bcnHrCycCtSafe;
	}

	public long getBcnSecInMode() {
		return bcnSecInMode;
	}

	public void setBcnSecInMode(long bcnSecInMode) {
		this.bcnSecInMode = bcnSecInMode;
	}

	public int getBcnAdcsBodRt1() {
		return bcnAdcsBodRt1;
	}

	public void setBcnAdcsBodRt1(int bcnAdcsBodRt1) {
		this.bcnAdcsBodRt1 = bcnAdcsBodRt1;
	}

	public int getBcnAdcsBodRt2() {
		return bcnAdcsBodRt2;
	}

	public void setBcnAdcsBodRt2(int bcnAdcsBodRt2) {
		this.bcnAdcsBodRt2 = bcnAdcsBodRt2;
	}

	public int getBcnAdcsBodRt3() {
		return bcnAdcsBodRt3;
	}

	public void setBcnAdcsBodRt3(int bcnAdcsBodRt3) {
		this.bcnAdcsBodRt3 = bcnAdcsBodRt3;
	}

	public int getBcnAdcsAttResid1() {
		return bcnAdcsAttResid1;
	}

	public void setBcnAdcsAttResid1(int bcnAdcsAttResid1) {
		this.bcnAdcsAttResid1 = bcnAdcsAttResid1;
	}

	public int getBcnAdcsAttResid2() {
		return bcnAdcsAttResid2;
	}

	public void setBcnAdcsAttResid2(int bcnAdcsAttResid2) {
		this.bcnAdcsAttResid2 = bcnAdcsAttResid2;
	}

	public int getBcnAdcsAttResid3() {
		return bcnAdcsAttResid3;
	}

	public void setBcnAdcsAttResid3(int bcnAdcsAttResid3) {
		this.bcnAdcsAttResid3 = bcnAdcsAttResid3;
	}

	public int getBcnAdcsGpsPosEcef1() {
		return bcnAdcsGpsPosEcef1;
	}

	public void setBcnAdcsGpsPosEcef1(int bcnAdcsGpsPosEcef1) {
		this.bcnAdcsGpsPosEcef1 = bcnAdcsGpsPosEcef1;
	}

	public int getBcnAdcsGpsPosEcef2() {
		return bcnAdcsGpsPosEcef2;
	}

	public void setBcnAdcsGpsPosEcef2(int bcnAdcsGpsPosEcef2) {
		this.bcnAdcsGpsPosEcef2 = bcnAdcsGpsPosEcef2;
	}

	public int getBcnAdcsGpsPosEcef3() {
		return bcnAdcsGpsPosEcef3;
	}

	public void setBcnAdcsGpsPosEcef3(int bcnAdcsGpsPosEcef3) {
		this.bcnAdcsGpsPosEcef3 = bcnAdcsGpsPosEcef3;
	}

	public int getBcnCmdRxCt() {
		return bcnCmdRxCt;
	}

	public void setBcnCmdRxCt(int bcnCmdRxCt) {
		this.bcnCmdRxCt = bcnCmdRxCt;
	}

	public int getBcnCmdRejCt() {
		return bcnCmdRejCt;
	}

	public void setBcnCmdRejCt(int bcnCmdRejCt) {
		this.bcnCmdRejCt = bcnCmdRejCt;
	}

	public int getBcnCmdSuccCt() {
		return bcnCmdSuccCt;
	}

	public void setBcnCmdSuccCt(int bcnCmdSuccCt) {
		this.bcnCmdSuccCt = bcnCmdSuccCt;
	}

	public int getBcnPldPassCt() {
		return bcnPldPassCt;
	}

	public void setBcnPldPassCt(int bcnPldPassCt) {
		this.bcnPldPassCt = bcnPldPassCt;
	}

	public int getBcnPldPassErr() {
		return bcnPldPassErr;
	}

	public void setBcnPldPassErr(int bcnPldPassErr) {
		this.bcnPldPassErr = bcnPldPassErr;
	}

	public int getBcnPldPktCt() {
		return bcnPldPktCt;
	}

	public void setBcnPldPktCt(int bcnPldPktCt) {
		this.bcnPldPktCt = bcnPldPktCt;
	}

	public int getBcnPld5V0RegT() {
		return bcnPld5V0RegT;
	}

	public void setBcnPld5V0RegT(int bcnPld5V0RegT) {
		this.bcnPld5V0RegT = bcnPld5V0RegT;
	}

	public int getBcnPld3V3RegT() {
		return bcnPld3V3RegT;
	}

	public void setBcnPld3V3RegT(int bcnPld3V3RegT) {
		this.bcnPld3V3RegT = bcnPld3V3RegT;
	}

	public int getBcnPldSb1T() {
		return bcnPldSb1T;
	}

	public void setBcnPldSb1T(int bcnPldSb1T) {
		this.bcnPldSb1T = bcnPldSb1T;
	}

	public int getBcnPldSb2T() {
		return bcnPldSb2T;
	}

	public void setBcnPldSb2T(int bcnPldSb2T) {
		this.bcnPldSb2T = bcnPldSb2T;
	}

	public int getBcnPldVrumT1() {
		return bcnPldVrumT1;
	}

	public void setBcnPldVrumT1(int bcnPldVrumT1) {
		this.bcnPldVrumT1 = bcnPldVrumT1;
	}

	public int getBcnPldVrumT2() {
		return bcnPldVrumT2;
	}

	public void setBcnPldVrumT2(int bcnPldVrumT2) {
		this.bcnPldVrumT2 = bcnPldVrumT2;
	}

	public int getBcnPldPktRxCt() {
		return bcnPldPktRxCt;
	}

	public void setBcnPldPktRxCt(int bcnPldPktRxCt) {
		this.bcnPldPktRxCt = bcnPldPktRxCt;
	}

	public int getBcnPldPktAckCt() {
		return bcnPldPktAckCt;
	}

	public void setBcnPldPktAckCt(int bcnPldPktAckCt) {
		this.bcnPldPktAckCt = bcnPldPktAckCt;
	}

	public int getBcnPldPktNackCt() {
		return bcnPldPktNackCt;
	}

	public void setBcnPldPktNackCt(int bcnPldPktNackCt) {
		this.bcnPldPktNackCt = bcnPldPktNackCt;
	}

	public int getBcnPldErrReg00() {
		return bcnPldErrReg00;
	}

	public void setBcnPldErrReg00(int bcnPldErrReg00) {
		this.bcnPldErrReg00 = bcnPldErrReg00;
	}

	public int getBcnPldErrReg01() {
		return bcnPldErrReg01;
	}

	public void setBcnPldErrReg01(int bcnPldErrReg01) {
		this.bcnPldErrReg01 = bcnPldErrReg01;
	}

	public int getBcnPldErrReg10() {
		return bcnPldErrReg10;
	}

	public void setBcnPldErrReg10(int bcnPldErrReg10) {
		this.bcnPldErrReg10 = bcnPldErrReg10;
	}

	public int getBcnPldErrReg11() {
		return bcnPldErrReg11;
	}

	public void setBcnPldErrReg11(int bcnPldErrReg11) {
		this.bcnPldErrReg11 = bcnPldErrReg11;
	}

	public int getBcnSeqExecBufAuto() {
		return bcnSeqExecBufAuto;
	}

	public void setBcnSeqExecBufAuto(int bcnSeqExecBufAuto) {
		this.bcnSeqExecBufAuto = bcnSeqExecBufAuto;
	}

	public int getBcnSeqExecBufOp1() {
		return bcnSeqExecBufOp1;
	}

	public void setBcnSeqExecBufOp1(int bcnSeqExecBufOp1) {
		this.bcnSeqExecBufOp1 = bcnSeqExecBufOp1;
	}

	public int getBcnSeqExecBufOp2() {
		return bcnSeqExecBufOp2;
	}

	public void setBcnSeqExecBufOp2(int bcnSeqExecBufOp2) {
		this.bcnSeqExecBufOp2 = bcnSeqExecBufOp2;
	}

	public int getBcnSeqExecBufOp3() {
		return bcnSeqExecBufOp3;
	}

	public void setBcnSeqExecBufOp3(int bcnSeqExecBufOp3) {
		this.bcnSeqExecBufOp3 = bcnSeqExecBufOp3;
	}

	public int getReusableSpare1() {
		return reusableSpare1;
	}

	public void setReusableSpare1(int reusableSpare1) {
		this.reusableSpare1 = reusableSpare1;
	}

	public long getBcnStorePartWrLog() {
		return bcnStorePartWrLog;
	}

	public void setBcnStorePartWrLog(long bcnStorePartWrLog) {
		this.bcnStorePartWrLog = bcnStorePartWrLog;
	}

	public long getBcnStorePartRdLog() {
		return bcnStorePartRdLog;
	}

	public void setBcnStorePartRdLog(long bcnStorePartRdLog) {
		this.bcnStorePartRdLog = bcnStorePartRdLog;
	}

	public long getBcnStorePartWrAdcs() {
		return bcnStorePartWrAdcs;
	}

	public void setBcnStorePartWrAdcs(long bcnStorePartWrAdcs) {
		this.bcnStorePartWrAdcs = bcnStorePartWrAdcs;
	}

	public long getBcnStorePartRdAdcs() {
		return bcnStorePartRdAdcs;
	}

	public void setBcnStorePartRdAdcs(long bcnStorePartRdAdcs) {
		this.bcnStorePartRdAdcs = bcnStorePartRdAdcs;
	}

	public long getBcnStorePartWrHk() {
		return bcnStorePartWrHk;
	}

	public void setBcnStorePartWrHk(long bcnStorePartWrHk) {
		this.bcnStorePartWrHk = bcnStorePartWrHk;
	}

	public long getBcnStorePartRdHk() {
		return bcnStorePartRdHk;
	}

	public void setBcnStorePartRdHk(long bcnStorePartRdHk) {
		this.bcnStorePartRdHk = bcnStorePartRdHk;
	}

	public long getBcnStorePartWrSci() {
		return bcnStorePartWrSci;
	}

	public void setBcnStorePartWrSci(long bcnStorePartWrSci) {
		this.bcnStorePartWrSci = bcnStorePartWrSci;
	}

	public long getBcnStorePartRdSci() {
		return bcnStorePartRdSci;
	}

	public void setBcnStorePartRdSci(long bcnStorePartRdSci) {
		this.bcnStorePartRdSci = bcnStorePartRdSci;
	}

	public int getBcnFpRespCt() {
		return bcnFpRespCt;
	}

	public void setBcnFpRespCt(int bcnFpRespCt) {
		this.bcnFpRespCt = bcnFpRespCt;
	}

	public int getBcnBat1V() {
		return bcnBat1V;
	}

	public void setBcnBat1V(int bcnBat1V) {
		this.bcnBat1V = bcnBat1V;
	}

	public int getBcnBat2V() {
		return bcnBat2V;
	}

	public void setBcnBat2V(int bcnBat2V) {
		this.bcnBat2V = bcnBat2V;
	}

	public int getBcnBat1T() {
		return bcnBat1T;
	}

	public void setBcnBat1T(int bcnBat1T) {
		this.bcnBat1T = bcnBat1T;
	}

	public int getBcnBat2T() {
		return bcnBat2T;
	}

	public void setBcnBat2T(int bcnBat2T) {
		this.bcnBat2T = bcnBat2T;
	}

	public int getBcn3p3I() {
		return bcn3p3I;
	}

	public void setBcn3p3I(int bcn3p3I) {
		this.bcn3p3I = bcn3p3I;
	}

	public int getBcnCdhT() {
		return bcnCdhT;
	}

	public void setBcnCdhT(int bcnCdhT) {
		this.bcnCdhT = bcnCdhT;
	}

	public int getBcnSa1V() {
		return bcnSa1V;
	}

	public void setBcnSa1V(int bcnSa1V) {
		this.bcnSa1V = bcnSa1V;
	}

	public int getBcnSa1I() {
		return bcnSa1I;
	}

	public void setBcnSa1I(int bcnSa1I) {
		this.bcnSa1I = bcnSa1I;
	}

	public int getBcnSa2V() {
		return bcnSa2V;
	}

	public void setBcnSa2V(int bcnSa2V) {
		this.bcnSa2V = bcnSa2V;
	}

	public int getBcnSa2I() {
		return bcnSa2I;
	}

	public void setBcnSa2I(int bcnSa2I) {
		this.bcnSa2I = bcnSa2I;
	}

	public int getBcnEpsT() {
		return bcnEpsT;
	}

	public void setBcnEpsT(int bcnEpsT) {
		this.bcnEpsT = bcnEpsT;
	}

	public int getBcnEpsBusV() {
		return bcnEpsBusV;
	}

	public void setBcnEpsBusV(int bcnEpsBusV) {
		this.bcnEpsBusV = bcnEpsBusV;
	}

	public int getBcnEpsBusI() {
		return bcnEpsBusI;
	}

	public void setBcnEpsBusI(int bcnEpsBusI) {
		this.bcnEpsBusI = bcnEpsBusI;
	}

	public int getBcnXactV() {
		return bcnXactV;
	}

	public void setBcnXactV(int bcnXactV) {
		this.bcnXactV = bcnXactV;
	}

	public int getBcnXactI() {
		return bcnXactI;
	}

	public void setBcnXactI(int bcnXactI) {
		this.bcnXactI = bcnXactI;
	}

	public int getBcnUhfV() {
		return bcnUhfV;
	}

	public void setBcnUhfV(int bcnUhfV) {
		this.bcnUhfV = bcnUhfV;
	}

	public int getBcnUhfI() {
		return bcnUhfI;
	}

	public void setBcnUhfI(int bcnUhfI) {
		this.bcnUhfI = bcnUhfI;
	}

	public int getBcnSbdV() {
		return bcnSbdV;
	}

	public void setBcnSbdV(int bcnSbdV) {
		this.bcnSbdV = bcnSbdV;
	}

	public int getBcnSbdI() {
		return bcnSbdI;
	}

	public void setBcnSbdI(int bcnSbdI) {
		this.bcnSbdI = bcnSbdI;
	}

	public int getBcnVrumV() {
		return bcnVrumV;
	}

	public void setBcnVrumV(int bcnVrumV) {
		this.bcnVrumV = bcnVrumV;
	}

	public int getBcnVrumI() {
		return bcnVrumI;
	}

	public void setBcnVrumI(int bcnVrumI) {
		this.bcnVrumI = bcnVrumI;
	}

	public int getBcnGpsV() {
		return bcnGpsV;
	}

	public void setBcnGpsV(int bcnGpsV) {
		this.bcnGpsV = bcnGpsV;
	}

	public int getBcnGpsI() {
		return bcnGpsI;
	}

	public void setBcnGpsI(int bcnGpsI) {
		this.bcnGpsI = bcnGpsI;
	}

	public int getBcnBoomV() {
		return bcnBoomV;
	}

	public void setBcnBoomV(int bcnBoomV) {
		this.bcnBoomV = bcnBoomV;
	}

	public int getBcnBoomI() {
		return bcnBoomI;
	}

	public void setBcnBoomI(int bcnBoomI) {
		this.bcnBoomI = bcnBoomI;
	}

	public int getBcnIfbT1() {
		return bcnIfbT1;
	}

	public void setBcnIfbT1(int bcnIfbT1) {
		this.bcnIfbT1 = bcnIfbT1;
	}

	public short getBcnAdcsRw1T() {
		return bcnAdcsRw1T;
	}

	public void setBcnAdcsRw1T(short bcnAdcsRw1T) {
		this.bcnAdcsRw1T = bcnAdcsRw1T;
	}

	public short getBcnAdcsRwSp1() {
		return bcnAdcsRwSp1;
	}

	public void setBcnAdcsRwSp1(short bcnAdcsRwSp1) {
		this.bcnAdcsRwSp1 = bcnAdcsRwSp1;
	}

	public short getBcnAdcsRwSp2() {
		return bcnAdcsRwSp2;
	}

	public void setBcnAdcsRwSp2(short bcnAdcsRwSp2) {
		this.bcnAdcsRwSp2 = bcnAdcsRwSp2;
	}

	public short getBcnAdcsRwSp3() {
		return bcnAdcsRwSp3;
	}

	public void setBcnAdcsRwSp3(short bcnAdcsRwSp3) {
		this.bcnAdcsRwSp3 = bcnAdcsRwSp3;
	}

	public int getBcnSunPtErr() {
		return bcnSunPtErr;
	}

	public void setBcnSunPtErr(int bcnSunPtErr) {
		this.bcnSunPtErr = bcnSunPtErr;
	}

	public short getBcnMagVecBod1() {
		return bcnMagVecBod1;
	}

	public void setBcnMagVecBod1(short bcnMagVecBod1) {
		this.bcnMagVecBod1 = bcnMagVecBod1;
	}

	public short getBcnMagVecBod2() {
		return bcnMagVecBod2;
	}

	public void setBcnMagVecBod2(short bcnMagVecBod2) {
		this.bcnMagVecBod2 = bcnMagVecBod2;
	}

	public short getBcnMagVecBod3() {
		return bcnMagVecBod3;
	}

	public void setBcnMagVecBod3(short bcnMagVecBod3) {
		this.bcnMagVecBod3 = bcnMagVecBod3;
	}

	public int getBcnSbdPaI() {
		return bcnSbdPaI;
	}

	public void setBcnSbdPaI(int bcnSbdPaI) {
		this.bcnSbdPaI = bcnSbdPaI;
	}

	public int getBcnSbdPaT() {
		return bcnSbdPaT;
	}

	public void setBcnSbdPaT(int bcnSbdPaT) {
		this.bcnSbdPaT = bcnSbdPaT;
	}

	public int getBcnCmdFailCode() {
		return bcnCmdFailCode;
	}

	public void setBcnCmdFailCode(int bcnCmdFailCode) {
		this.bcnCmdFailCode = bcnCmdFailCode;
	}

	public int getBcnVrumCmdRejRsn() {
		return bcnVrumCmdRejRsn;
	}

	public void setBcnVrumCmdRejRsn(int bcnVrumCmdRejRsn) {
		this.bcnVrumCmdRejRsn = bcnVrumCmdRejRsn;
	}

	public int getBcnCltHrLeft() {
		return bcnCltHrLeft;
	}

	public void setBcnCltHrLeft(int bcnCltHrLeft) {
		this.bcnCltHrLeft = bcnCltHrLeft;
	}

	public int getBcnCltCt() {
		return bcnCltCt;
	}

	public void setBcnCltCt(int bcnCltCt) {
		this.bcnCltCt = bcnCltCt;
	}

	public int getBcnSysMode() {
		return bcnSysMode;
	}

	public void setBcnSysMode(int bcnSysMode) {
		this.bcnSysMode = bcnSysMode;
	}

	public int getBcnUhfAlive() {
		return bcnUhfAlive;
	}

	public void setBcnUhfAlive(int bcnUhfAlive) {
		this.bcnUhfAlive = bcnUhfAlive;
	}

	public int getReusableSpare2() {
		return reusableSpare2;
	}

	public void setReusableSpare2(int reusableSpare2) {
		this.reusableSpare2 = reusableSpare2;
	}

	public boolean isBcnPldPwrCycVrum() {
		return bcnPldPwrCycVrum;
	}

	public void setBcnPldPwrCycVrum(boolean bcnPldPwrCycVrum) {
		this.bcnPldPwrCycVrum = bcnPldPwrCycVrum;
	}

	public boolean isBcnPldPwrOffVrum() {
		return bcnPldPwrOffVrum;
	}

	public void setBcnPldPwrOffVrum(boolean bcnPldPwrOffVrum) {
		this.bcnPldPwrOffVrum = bcnPldPwrOffVrum;
	}

	public boolean isBcnPldStatStVrum() {
		return bcnPldStatStVrum;
	}

	public void setBcnPldStatStVrum(boolean bcnPldStatStVrum) {
		this.bcnPldStatStVrum = bcnPldStatStVrum;
	}

	public boolean isBcnPldTimeStVrum() {
		return bcnPldTimeStVrum;
	}

	public void setBcnPldTimeStVrum(boolean bcnPldTimeStVrum) {
		this.bcnPldTimeStVrum = bcnPldTimeStVrum;
	}

	public int getBcnPldAliveStVrum() {
		return bcnPldAliveStVrum;
	}

	public void setBcnPldAliveStVrum(int bcnPldAliveStVrum) {
		this.bcnPldAliveStVrum = bcnPldAliveStVrum;
	}

	public int getReusableSpare3() {
		return reusableSpare3;
	}

	public void setReusableSpare3(int reusableSpare3) {
		this.reusableSpare3 = reusableSpare3;
	}

	public boolean isBcnPldPwrCycBoom() {
		return bcnPldPwrCycBoom;
	}

	public void setBcnPldPwrCycBoom(boolean bcnPldPwrCycBoom) {
		this.bcnPldPwrCycBoom = bcnPldPwrCycBoom;
	}

	public boolean isBcnPldPwrOffBoom() {
		return bcnPldPwrOffBoom;
	}

	public void setBcnPldPwrOffBoom(boolean bcnPldPwrOffBoom) {
		this.bcnPldPwrOffBoom = bcnPldPwrOffBoom;
	}

	public boolean isBcnPldStatStBoom() {
		return bcnPldStatStBoom;
	}

	public void setBcnPldStatStBoom(boolean bcnPldStatStBoom) {
		this.bcnPldStatStBoom = bcnPldStatStBoom;
	}

	public boolean isBcnPldTimeStBoom() {
		return bcnPldTimeStBoom;
	}

	public void setBcnPldTimeStBoom(boolean bcnPldTimeStBoom) {
		this.bcnPldTimeStBoom = bcnPldTimeStBoom;
	}

	public int getBcnPldAliveStBoom() {
		return bcnPldAliveStBoom;
	}

	public void setBcnPldAliveStBoom(int bcnPldAliveStBoom) {
		this.bcnPldAliveStBoom = bcnPldAliveStBoom;
	}

	public byte getBcnUhfT() {
		return bcnUhfT;
	}

	public void setBcnUhfT(byte bcnUhfT) {
		this.bcnUhfT = bcnUhfT;
	}

	public int getBcnSeqStateAuto() {
		return bcnSeqStateAuto;
	}

	public void setBcnSeqStateAuto(int bcnSeqStateAuto) {
		this.bcnSeqStateAuto = bcnSeqStateAuto;
	}

	public int getBcnSeqStateOp1() {
		return bcnSeqStateOp1;
	}

	public void setBcnSeqStateOp1(int bcnSeqStateOp1) {
		this.bcnSeqStateOp1 = bcnSeqStateOp1;
	}

	public int getBcnSeqStateOp2() {
		return bcnSeqStateOp2;
	}

	public void setBcnSeqStateOp2(int bcnSeqStateOp2) {
		this.bcnSeqStateOp2 = bcnSeqStateOp2;
	}

	public int getBcnSeqStateOp3() {
		return bcnSeqStateOp3;
	}

	public void setBcnSeqStateOp3(int bcnSeqStateOp3) {
		this.bcnSeqStateOp3 = bcnSeqStateOp3;
	}

	public boolean isReusableSpare4() {
		return reusableSpare4;
	}

	public void setReusableSpare4(boolean reusableSpare4) {
		this.reusableSpare4 = reusableSpare4;
	}

	public boolean isReusableSpare5() {
		return reusableSpare5;
	}

	public void setReusableSpare5(boolean reusableSpare5) {
		this.reusableSpare5 = reusableSpare5;
	}

	public boolean isReusableSpare6() {
		return reusableSpare6;
	}

	public void setReusableSpare6(boolean reusableSpare6) {
		this.reusableSpare6 = reusableSpare6;
	}

	public boolean isReusableSpare7() {
		return reusableSpare7;
	}

	public void setReusableSpare7(boolean reusableSpare7) {
		this.reusableSpare7 = reusableSpare7;
	}

	public boolean isReusableSpare8() {
		return reusableSpare8;
	}

	public void setReusableSpare8(boolean reusableSpare8) {
		this.reusableSpare8 = reusableSpare8;
	}

	public boolean isReusableSpare9() {
		return reusableSpare9;
	}

	public void setReusableSpare9(boolean reusableSpare9) {
		this.reusableSpare9 = reusableSpare9;
	}

	public boolean isBcnHtrPwrStateBat2() {
		return bcnHtrPwrStateBat2;
	}

	public void setBcnHtrPwrStateBat2(boolean bcnHtrPwrStateBat2) {
		this.bcnHtrPwrStateBat2 = bcnHtrPwrStateBat2;
	}

	public boolean isBcnHtrPwrStateBat1() {
		return bcnHtrPwrStateBat1;
	}

	public void setBcnHtrPwrStateBat1(boolean bcnHtrPwrStateBat1) {
		this.bcnHtrPwrStateBat1 = bcnHtrPwrStateBat1;
	}

	public boolean isReusableSpare10() {
		return reusableSpare10;
	}

	public void setReusableSpare10(boolean reusableSpare10) {
		this.reusableSpare10 = reusableSpare10;
	}

	public boolean isBcnPwrStateBoom() {
		return bcnPwrStateBoom;
	}

	public void setBcnPwrStateBoom(boolean bcnPwrStateBoom) {
		this.bcnPwrStateBoom = bcnPwrStateBoom;
	}

	public boolean isBcnPwrStateGps() {
		return bcnPwrStateGps;
	}

	public void setBcnPwrStateGps(boolean bcnPwrStateGps) {
		this.bcnPwrStateGps = bcnPwrStateGps;
	}

	public boolean isBcnPwrStateUnused() {
		return bcnPwrStateUnused;
	}

	public void setBcnPwrStateUnused(boolean bcnPwrStateUnused) {
		this.bcnPwrStateUnused = bcnPwrStateUnused;
	}

	public boolean isBcnPwrStateVrum() {
		return bcnPwrStateVrum;
	}

	public void setBcnPwrStateVrum(boolean bcnPwrStateVrum) {
		this.bcnPwrStateVrum = bcnPwrStateVrum;
	}

	public boolean isBcnPwrStateSbd() {
		return bcnPwrStateSbd;
	}

	public void setBcnPwrStateSbd(boolean bcnPwrStateSbd) {
		this.bcnPwrStateSbd = bcnPwrStateSbd;
	}

	public boolean isBcnPwrStateUhf() {
		return bcnPwrStateUhf;
	}

	public void setBcnPwrStateUhf(boolean bcnPwrStateUhf) {
		this.bcnPwrStateUhf = bcnPwrStateUhf;
	}

	public boolean isBcnPwrStateAdcs() {
		return bcnPwrStateAdcs;
	}

	public void setBcnPwrStateAdcs(boolean bcnPwrStateAdcs) {
		this.bcnPwrStateAdcs = bcnPwrStateAdcs;
	}

	public int getBcnFpTaskState() {
		return bcnFpTaskState;
	}

	public void setBcnFpTaskState(int bcnFpTaskState) {
		this.bcnFpTaskState = bcnFpTaskState;
	}

	public int getBcnFpStateWp23() {
		return bcnFpStateWp23;
	}

	public void setBcnFpStateWp23(int bcnFpStateWp23) {
		this.bcnFpStateWp23 = bcnFpStateWp23;
	}

	public int getBcnFpStateWp22() {
		return bcnFpStateWp22;
	}

	public void setBcnFpStateWp22(int bcnFpStateWp22) {
		this.bcnFpStateWp22 = bcnFpStateWp22;
	}

	public int getBcnFpStateWp21() {
		return bcnFpStateWp21;
	}

	public void setBcnFpStateWp21(int bcnFpStateWp21) {
		this.bcnFpStateWp21 = bcnFpStateWp21;
	}

	public int getBcnFpStateWp20() {
		return bcnFpStateWp20;
	}

	public void setBcnFpStateWp20(int bcnFpStateWp20) {
		this.bcnFpStateWp20 = bcnFpStateWp20;
	}

	public int getBcnFpStateWp19() {
		return bcnFpStateWp19;
	}

	public void setBcnFpStateWp19(int bcnFpStateWp19) {
		this.bcnFpStateWp19 = bcnFpStateWp19;
	}

	public int getBcnFpStateWp18() {
		return bcnFpStateWp18;
	}

	public void setBcnFpStateWp18(int bcnFpStateWp18) {
		this.bcnFpStateWp18 = bcnFpStateWp18;
	}

	public int getBcnFpStateWp17() {
		return bcnFpStateWp17;
	}

	public void setBcnFpStateWp17(int bcnFpStateWp17) {
		this.bcnFpStateWp17 = bcnFpStateWp17;
	}

	public int getBcnFpStateWp16() {
		return bcnFpStateWp16;
	}

	public void setBcnFpStateWp16(int bcnFpStateWp16) {
		this.bcnFpStateWp16 = bcnFpStateWp16;
	}

	public int getBcnFpStateWp15() {
		return bcnFpStateWp15;
	}

	public void setBcnFpStateWp15(int bcnFpStateWp15) {
		this.bcnFpStateWp15 = bcnFpStateWp15;
	}

	public int getBcnFpStateWp14() {
		return bcnFpStateWp14;
	}

	public void setBcnFpStateWp14(int bcnFpStateWp14) {
		this.bcnFpStateWp14 = bcnFpStateWp14;
	}

	public int getBcnFpStateWp13() {
		return bcnFpStateWp13;
	}

	public void setBcnFpStateWp13(int bcnFpStateWp13) {
		this.bcnFpStateWp13 = bcnFpStateWp13;
	}

	public int getBcnFpStateWp12() {
		return bcnFpStateWp12;
	}

	public void setBcnFpStateWp12(int bcnFpStateWp12) {
		this.bcnFpStateWp12 = bcnFpStateWp12;
	}

	public int getBcnFpStateWp11() {
		return bcnFpStateWp11;
	}

	public void setBcnFpStateWp11(int bcnFpStateWp11) {
		this.bcnFpStateWp11 = bcnFpStateWp11;
	}

	public int getBcnFpStateWp10() {
		return bcnFpStateWp10;
	}

	public void setBcnFpStateWp10(int bcnFpStateWp10) {
		this.bcnFpStateWp10 = bcnFpStateWp10;
	}

	public int getBcnFpStateWp9() {
		return bcnFpStateWp9;
	}

	public void setBcnFpStateWp9(int bcnFpStateWp9) {
		this.bcnFpStateWp9 = bcnFpStateWp9;
	}

	public int getBcnFpStateWp8() {
		return bcnFpStateWp8;
	}

	public void setBcnFpStateWp8(int bcnFpStateWp8) {
		this.bcnFpStateWp8 = bcnFpStateWp8;
	}

	public int getBcnFpStateWp7() {
		return bcnFpStateWp7;
	}

	public void setBcnFpStateWp7(int bcnFpStateWp7) {
		this.bcnFpStateWp7 = bcnFpStateWp7;
	}

	public int getBcnFpStateWp6() {
		return bcnFpStateWp6;
	}

	public void setBcnFpStateWp6(int bcnFpStateWp6) {
		this.bcnFpStateWp6 = bcnFpStateWp6;
	}

	public int getBcnFpStateWp5() {
		return bcnFpStateWp5;
	}

	public void setBcnFpStateWp5(int bcnFpStateWp5) {
		this.bcnFpStateWp5 = bcnFpStateWp5;
	}

	public int getBcnFpStateWp4() {
		return bcnFpStateWp4;
	}

	public void setBcnFpStateWp4(int bcnFpStateWp4) {
		this.bcnFpStateWp4 = bcnFpStateWp4;
	}

	public int getBcnFpStateWp3() {
		return bcnFpStateWp3;
	}

	public void setBcnFpStateWp3(int bcnFpStateWp3) {
		this.bcnFpStateWp3 = bcnFpStateWp3;
	}

	public int getBcnFpStateWp2() {
		return bcnFpStateWp2;
	}

	public void setBcnFpStateWp2(int bcnFpStateWp2) {
		this.bcnFpStateWp2 = bcnFpStateWp2;
	}

	public int getBcnFpStateWp1() {
		return bcnFpStateWp1;
	}

	public void setBcnFpStateWp1(int bcnFpStateWp1) {
		this.bcnFpStateWp1 = bcnFpStateWp1;
	}

	public int getBcnFpStateWp0() {
		return bcnFpStateWp0;
	}

	public void setBcnFpStateWp0(int bcnFpStateWp0) {
		this.bcnFpStateWp0 = bcnFpStateWp0;
	}

	public int getBcnAdcsAlive() {
		return bcnAdcsAlive;
	}

	public void setBcnAdcsAlive(int bcnAdcsAlive) {
		this.bcnAdcsAlive = bcnAdcsAlive;
	}

	public boolean isBcnAdcsAttVld() {
		return bcnAdcsAttVld;
	}

	public void setBcnAdcsAttVld(boolean bcnAdcsAttVld) {
		this.bcnAdcsAttVld = bcnAdcsAttVld;
	}

	public boolean isBcnAdcsRefVld() {
		return bcnAdcsRefVld;
	}

	public void setBcnAdcsRefVld(boolean bcnAdcsRefVld) {
		this.bcnAdcsRefVld = bcnAdcsRefVld;
	}

	public boolean isBcnAdcsTimeVld() {
		return bcnAdcsTimeVld;
	}

	public void setBcnAdcsTimeVld(boolean bcnAdcsTimeVld) {
		this.bcnAdcsTimeVld = bcnAdcsTimeVld;
	}

	public boolean isBcnAdcsMode() {
		return bcnAdcsMode;
	}

	public void setBcnAdcsMode(boolean bcnAdcsMode) {
		this.bcnAdcsMode = bcnAdcsMode;
	}

	public boolean isBcnAdcsRecSunPt() {
		return bcnAdcsRecSunPt;
	}

	public void setBcnAdcsRecSunPt(boolean bcnAdcsRecSunPt) {
		this.bcnAdcsRecSunPt = bcnAdcsRecSunPt;
	}

	public int getBcnAdcsSunPtState() {
		return bcnAdcsSunPtState;
	}

	public void setBcnAdcsSunPtState(int bcnAdcsSunPtState) {
		this.bcnAdcsSunPtState = bcnAdcsSunPtState;
	}

	public int getBcnAdcsCmdAcc() {
		return bcnAdcsCmdAcc;
	}

	public void setBcnAdcsCmdAcc(int bcnAdcsCmdAcc) {
		this.bcnAdcsCmdAcc = bcnAdcsCmdAcc;
	}

	public int getBcnAdcsCmdFail() {
		return bcnAdcsCmdFail;
	}

	public void setBcnAdcsCmdFail(int bcnAdcsCmdFail) {
		this.bcnAdcsCmdFail = bcnAdcsCmdFail;
	}

	public int getBcnAdcsCmdStat() {
		return bcnAdcsCmdStat;
	}

	public void setBcnAdcsCmdStat(int bcnAdcsCmdStat) {
		this.bcnAdcsCmdStat = bcnAdcsCmdStat;
	}

	public int getPadding() {
		return padding;
	}

	public void setPadding(int padding) {
		this.padding = padding;
	}

	public int getPadding2() {
		return padding2;
	}

	public void setPadding2(int padding2) {
		this.padding2 = padding2;
	}

	public long getChecksum() {
		return checksum;
	}

	public void setChecksum(long checksum) {
		this.checksum = checksum;
	}
}
