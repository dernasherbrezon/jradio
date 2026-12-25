package ru.r2cloud.jradio.sprite;

import java.io.DataInputStream;
import java.io.IOException;

import ru.r2cloud.jradio.util.BitInputStream;

public class SpriteSwStat {

	private int swCmdRecvCnt;
	private int swCmdFmtCnt;
	private int swCmdRjctCnt;
	private int swCmdSuccCnt;
	private CommandFailCode swCmdFailCode;
	private boolean swCmdXsumState;
	private boolean swCmdArmStateUhf;
	private boolean swCmdArmStateSeq;
	private boolean swCmdArmStateDbg;
	private boolean swEpsPwrStateHtr2;
	private boolean swEpsPwrStateHvps;
	private boolean swEpsPwrStateRelay;
	private boolean swEpsPwrStateDet;
	private boolean swEpsPwrStateDeploy;
	private boolean swEpsPwrStateSband;
	private boolean swEpsPwrStateUhf;
	private boolean swEpsPwrStateAdcs;
	private long swTimeSinceRx;
	private boolean swBatAliveState;
	private int swModeCltCnt;
	private SystemMode swModeSystemMode;
	private boolean swSbandSyncState;
	private long swSbandTimeout;
	private int swUhfAlive;
	private int swUhfTemp;
	private SequenceState swSeqStateAuto;
	private SequenceState swSeqStateOp1;
	private SequenceState swSeqStateOp2;
	private SequenceState swSeqStateOp3;
	private SequenceStopCode swSeqStopCodeAuto;
	private SequenceStopCode swSeqStopCodeOp1;
	private SequenceStopCode swSeqStopCodeOp2;
	private SequenceStopCode swSeqStopCodeOp3;
	private SequenceBuffer swSeqExecBufAuto;
	private SequenceBuffer swSeqExecBufOp1;
	private SequenceBuffer swSeqExecBufOp2;
	private SequenceBuffer swSeqExecBufOp3;
	private long swStorePartitionWriteMisc;
	private long swStorePartitionReadMisc;
	private long swStorePartitionWriteAdcs;
	private long swStorePartitionReadAdcs;
	private long swStorePartitionWriteBeacon;
	private long swStorePartitionReadBeacon;
	private long swStorePartitionWriteLog;
	private long swStorePartitionReadLog;
	private long swStorePartitionWriteSci;
	private long swStorePartitionReadSci;
	private int swFpRespCnt;
	private int swAnaBusV;
	private int swAna3p3V;
	private int swAna2p5V;
	private int swAna1p8V;
	private int swAna1p0V;
	private int swAna3p3I;
	private int swAna1p8I;
	private int swAna1p0I;
	private int swAnaCdhTemp;
	private int swAnaCdh3p3Ref;
	private int swAnaSa12V;
	private int swAnaSa12I;
	private int swAnaSa34V;
	private int swAnaSa34I;
	private int swAnaBat1V;
	private int swAnaBat2V;
	private int swAnaEpsTemp;
	private int swAnaEps3p3Ref;
	private int swAnaEpsBusV;
	private int swAnaEpsBusI;
	private int swAnaXactV;
	private int swAnaXactI;
	private int swAnaUhfV;
	private int swAnaUhfI;
	private int swAnaSbandV;
	private int swAnaSbandI;
	private int swAnaInstV;
	private int swAnaInstI;
	private int swAnaIfbV;
	private int swAnaIfbI;
	private int swAnaIfbTemp;
	private AdcsAliveState swAdcsAlive;
	private boolean swAdcsEcl;
	private boolean swAdcsAttValid;
	private boolean swAdcsRefValid;
	private boolean swAdcsTimeValid;
	private AdcsMode swAdcsMode;
	private boolean swAdcsRecommendSunPoint;
	private SunPointState swAdcsSunPointState;
	private FpState swFpTaskState;
	private int swAdcsAnaVoltage2p5;
	private int swAdcsAnaVoltage1p8;
	private int swAdcsAnaVoltage1p0;
	private int swAdcsAnaDetTemp;
	private int swAdcsAnaMotor1Temp;
	private int swAdcsAnaMotor2Temp;
	private int swAdcsAnaMotor3Temp;
	private int swAdcsAnaMotor4Temp;
	private int swAdcsAnaDigitalBusV;
	private int swAdcsCmdAcpt;
	private int swAdcsCmdFail;
	private int swAdcsTime;
	private int swAdcsSunVec1;
	private int swAdcsSunVec2;
	private int swAdcsSunVec3;
	private int swAdcsWheelSp1;
	private int swAdcsWheelSp2;
	private int swAdcsWheelSp3;
	private int swAdcsBodyRt1;
	private float swAdcsBodyRt1Dps;
	private float swAdcsBodyRt1Rpm;
	private int swAdcsBodyRt2;
	private float swAdcsBodyRt2Dps;
	private float swAdcsBodyRt2Rpm;
	private int swAdcsBodyRt3;
	private float swAdcsBodyRt3Dps;
	private float swAdcsBodyRt3Rpm;
	private int swAdcsBodyQuat1;
	private int swAdcsBodyQuat2;
	private int swAdcsBodyQuat3;
	private int swAdcsBodyQuat4;
	private long swSpare0;
	private long swSpare1;
	private int swFpPassiveCount;
	private int swFpErrCount;
	private FpState swFpWpStateWp31;
	private FpState swFpWpStateWp30;
	private FpState swFpWpStateWp29;
	private FpState swFpWpStateWp28;
	private FpState swFpWpStateWp27;
	private FpState swFpWpStateWp26;
	private FpState swFpWpStateWp25;
	private FpState swFpWpStateWp24;
	private FpState swFpWpStateWp23;
	private FpState swFpWpStateWp22;
	private FpState swFpWpStateWp21;
	private FpState swFpWpStateWp20;
	private FpState swFpWpStateWp19;
	private FpState swFpWpStateWp18;
	private FpState swFpWpStateWp17;
	private FpState swFpWpStateWp16;
	private FpState swFpWpStateWp15;
	private FpState swFpWpStateWp14;
	private FpState swFpWpStateWp13;
	private FpState swFpWpStateWp12;
	private FpState swFpWpStateWp11;
	private FpState swFpWpStateWp10;
	private FpState swFpWpStateWp9;
	private FpState swFpWpStateWp8;
	private FpState swFpWpStateWp7;
	private FpState swFpWpStateWp6;
	private FpState swFpWpStateWp5;
	private FpState swFpWpStateWp4;
	private FpState swFpWpStateWp3;
	private FpState swFpWpStateWp2;
	private FpState swFpWpStateWp1;
	private FpState swFpWpStateWp0;

	public SpriteSwStat() {
		// do nothing
	}

	public SpriteSwStat(DataInputStream dis) throws IOException {
		BitInputStream bis = new BitInputStream(dis);
		swCmdRecvCnt = bis.readUnsignedShort();
		swCmdFmtCnt = bis.readUnsignedShort();
		swCmdRjctCnt = bis.readUnsignedShort();
		swCmdSuccCnt = bis.readUnsignedShort();
		bis.skipBits(32);
		swCmdFailCode = CommandFailCode.valueOfCode(bis.readUnsignedByte());
		swCmdXsumState = bis.readUnsignedByte() > 0;
		bis.skipBits(5);
		swCmdArmStateUhf = bis.readBoolean();
		swCmdArmStateSeq = bis.readBoolean();
		swCmdArmStateDbg = bis.readBoolean();
		swEpsPwrStateHtr2 = bis.readBoolean();
		swEpsPwrStateHvps = bis.readBoolean();
		swEpsPwrStateRelay = bis.readBoolean();
		swEpsPwrStateDet = bis.readBoolean();
		swEpsPwrStateDeploy = bis.readBoolean();
		swEpsPwrStateSband = bis.readBoolean();
		swEpsPwrStateUhf = bis.readBoolean();
		swEpsPwrStateAdcs = bis.readBoolean();
		swTimeSinceRx = bis.readUnsignedLong(32);
		swBatAliveState = bis.readUnsignedByte() > 0;
		swModeCltCnt = bis.readUnsignedByte();
		swModeSystemMode = SystemMode.valueOfCode(bis.readUnsignedByte());
		swSbandSyncState = bis.readUnsignedByte() > 0;
		swSbandTimeout = bis.readUnsignedLong(32);
		bis.skipBits(8);
		swUhfAlive = bis.readUnsignedByte();
		swUhfTemp = bis.readByte();
		bis.skipBits(8);
		swSeqStateAuto = SequenceState.valueOfCode(bis.readUnsignedByte());
		swSeqStateOp1 = SequenceState.valueOfCode(bis.readUnsignedByte());
		swSeqStateOp2 = SequenceState.valueOfCode(bis.readUnsignedByte());
		swSeqStateOp3 = SequenceState.valueOfCode(bis.readUnsignedByte());
		swSeqStopCodeAuto = SequenceStopCode.valueOfCode(bis.readUnsignedByte());
		swSeqStopCodeOp1 = SequenceStopCode.valueOfCode(bis.readUnsignedByte());
		swSeqStopCodeOp2 = SequenceStopCode.valueOfCode(bis.readUnsignedByte());
		swSeqStopCodeOp3 = SequenceStopCode.valueOfCode(bis.readUnsignedByte());
		swSeqExecBufAuto = SequenceBuffer.valueOfCode(bis.readUnsignedShort());
		swSeqExecBufOp1 = SequenceBuffer.valueOfCode(bis.readUnsignedShort());
		swSeqExecBufOp2 = SequenceBuffer.valueOfCode(bis.readUnsignedShort());
		swSeqExecBufOp3 = SequenceBuffer.valueOfCode(bis.readUnsignedShort());
		swStorePartitionWriteMisc = bis.readUnsignedLong(32);
		swStorePartitionReadMisc = bis.readUnsignedLong(32);
		swStorePartitionWriteAdcs = bis.readUnsignedLong(32);
		swStorePartitionReadAdcs = bis.readUnsignedLong(32);
		swStorePartitionWriteBeacon = bis.readUnsignedLong(32);
		swStorePartitionReadBeacon = bis.readUnsignedLong(32);
		swStorePartitionWriteLog = bis.readUnsignedLong(32);
		swStorePartitionReadLog = bis.readUnsignedLong(32);
		swStorePartitionWriteSci = bis.readUnsignedLong(32);
		swStorePartitionReadSci = bis.readUnsignedLong(32);
		swFpRespCnt = bis.readUnsignedShort();
		swAnaBusV = bis.readUnsignedShort();
		swAna3p3V = bis.readUnsignedShort();
		swAna2p5V = bis.readUnsignedShort();
		swAna1p8V = bis.readUnsignedShort();
		swAna1p0V = bis.readUnsignedShort();
		swAna3p3I = bis.readUnsignedShort();
		swAna1p8I = bis.readUnsignedShort();
		swAna1p0I = bis.readUnsignedShort();
		swAnaCdhTemp = bis.readUnsignedShort();
		swAnaCdh3p3Ref = bis.readUnsignedShort();
		swAnaSa12V = bis.readUnsignedShort();
		swAnaSa12I = bis.readUnsignedShort();
		swAnaSa34V = bis.readUnsignedShort();
		swAnaSa34I = bis.readUnsignedShort();
		swAnaBat1V = bis.readUnsignedShort();
		swAnaBat2V = bis.readUnsignedShort();
		swAnaEpsTemp = bis.readUnsignedShort();
		swAnaEps3p3Ref = bis.readUnsignedShort();
		swAnaEpsBusV = bis.readUnsignedShort();
		swAnaEpsBusI = bis.readUnsignedShort();
		swAnaXactV = bis.readUnsignedShort();
		swAnaXactI = bis.readUnsignedShort();
		swAnaUhfV = bis.readUnsignedShort();
		swAnaUhfI = bis.readUnsignedShort();
		swAnaSbandV = bis.readUnsignedShort();
		swAnaSbandI = bis.readUnsignedShort();
		swAnaInstV = bis.readUnsignedShort();
		swAnaInstI = bis.readUnsignedShort();
		swAnaIfbV = bis.readUnsignedShort();
		swAnaIfbI = bis.readUnsignedShort();
		swAnaIfbTemp = bis.readUnsignedShort();
		swAdcsAlive = AdcsAliveState.valueOfCode(bis.readUnsignedByte());
		swAdcsEcl = bis.readUnsignedByte() > 0;
		swAdcsAttValid = bis.readBoolean();
		swAdcsRefValid = bis.readBoolean();
		swAdcsTimeValid = bis.readBoolean();
		swAdcsMode = AdcsMode.valueOfCode(bis.readUnsignedInt(1));
		swAdcsRecommendSunPoint = bis.readBoolean();
		swAdcsSunPointState = SunPointState.valueOfCode(bis.readUnsignedInt(3));
		swFpTaskState = FpState.valueOfCode(bis.readUnsignedByte());
		swAdcsAnaVoltage2p5 = bis.readUnsignedByte();
		swAdcsAnaVoltage1p8 = bis.readUnsignedByte();
		swAdcsAnaVoltage1p0 = bis.readUnsignedByte();
		swAdcsAnaDetTemp = bis.readByte();
		swAdcsAnaMotor1Temp = bis.readShort();
		swAdcsAnaMotor2Temp = bis.readShort();
		swAdcsAnaMotor3Temp = bis.readShort();
		swAdcsAnaMotor4Temp = bis.readShort();
		swAdcsAnaDigitalBusV = bis.readShort();
		swAdcsCmdAcpt = bis.readUnsignedByte();
		swAdcsCmdFail = bis.readUnsignedByte();
		swAdcsTime = bis.readInt();
		swAdcsSunVec1 = bis.readShort();
		swAdcsSunVec2 = bis.readShort();
		swAdcsSunVec3 = bis.readShort();
		swAdcsWheelSp1 = bis.readShort();
		swAdcsWheelSp2 = bis.readShort();
		swAdcsWheelSp3 = bis.readShort();
		swAdcsBodyRt1 = bis.readInt();
		swAdcsBodyRt1Dps = (float) (swAdcsBodyRt1 * 2.864788975654116e-07);
		swAdcsBodyRt1Rpm = (float) (swAdcsBodyRt1 * 4.77464829275686e-08);
		swAdcsBodyRt2 = bis.readInt();
		swAdcsBodyRt2Dps = (float) (swAdcsBodyRt2 * 2.864788975654116e-07);
		swAdcsBodyRt2Rpm = (float) (swAdcsBodyRt2 * 4.77464829275686e-08);
		swAdcsBodyRt3 = bis.readInt();
		swAdcsBodyRt3Dps = (float) (swAdcsBodyRt3 * 2.864788975654116e-07);
		swAdcsBodyRt3Rpm = (float) (swAdcsBodyRt3 * 4.77464829275686e-08);
		swAdcsBodyQuat1 = bis.readInt();
		swAdcsBodyQuat2 = bis.readInt();
		swAdcsBodyQuat3 = bis.readInt();
		swAdcsBodyQuat4 = bis.readInt();
		swSpare0 = bis.readUnsignedLong(32);
		swSpare1 = bis.readUnsignedLong(32);
		swFpPassiveCount = bis.readUnsignedShort();
		swFpErrCount = bis.readUnsignedShort();
		swFpWpStateWp31 = FpState.valueOfCode(bis.readUnsignedInt(2));
		swFpWpStateWp30 = FpState.valueOfCode(bis.readUnsignedInt(2));
		swFpWpStateWp29 = FpState.valueOfCode(bis.readUnsignedInt(2));
		swFpWpStateWp28 = FpState.valueOfCode(bis.readUnsignedInt(2));
		swFpWpStateWp27 = FpState.valueOfCode(bis.readUnsignedInt(2));
		swFpWpStateWp26 = FpState.valueOfCode(bis.readUnsignedInt(2));
		swFpWpStateWp25 = FpState.valueOfCode(bis.readUnsignedInt(2));
		swFpWpStateWp24 = FpState.valueOfCode(bis.readUnsignedInt(2));
		swFpWpStateWp23 = FpState.valueOfCode(bis.readUnsignedInt(2));
		swFpWpStateWp22 = FpState.valueOfCode(bis.readUnsignedInt(2));
		swFpWpStateWp21 = FpState.valueOfCode(bis.readUnsignedInt(2));
		swFpWpStateWp20 = FpState.valueOfCode(bis.readUnsignedInt(2));
		swFpWpStateWp19 = FpState.valueOfCode(bis.readUnsignedInt(2));
		swFpWpStateWp18 = FpState.valueOfCode(bis.readUnsignedInt(2));
		swFpWpStateWp17 = FpState.valueOfCode(bis.readUnsignedInt(2));
		swFpWpStateWp16 = FpState.valueOfCode(bis.readUnsignedInt(2));
		swFpWpStateWp15 = FpState.valueOfCode(bis.readUnsignedInt(2));
		swFpWpStateWp14 = FpState.valueOfCode(bis.readUnsignedInt(2));
		swFpWpStateWp13 = FpState.valueOfCode(bis.readUnsignedInt(2));
		swFpWpStateWp12 = FpState.valueOfCode(bis.readUnsignedInt(2));
		swFpWpStateWp11 = FpState.valueOfCode(bis.readUnsignedInt(2));
		swFpWpStateWp10 = FpState.valueOfCode(bis.readUnsignedInt(2));
		swFpWpStateWp9 = FpState.valueOfCode(bis.readUnsignedInt(2));
		swFpWpStateWp8 = FpState.valueOfCode(bis.readUnsignedInt(2));
		swFpWpStateWp7 = FpState.valueOfCode(bis.readUnsignedInt(2));
		swFpWpStateWp6 = FpState.valueOfCode(bis.readUnsignedInt(2));
		swFpWpStateWp5 = FpState.valueOfCode(bis.readUnsignedInt(2));
		swFpWpStateWp4 = FpState.valueOfCode(bis.readUnsignedInt(2));
		swFpWpStateWp3 = FpState.valueOfCode(bis.readUnsignedInt(2));
		swFpWpStateWp2 = FpState.valueOfCode(bis.readUnsignedInt(2));
		swFpWpStateWp1 = FpState.valueOfCode(bis.readUnsignedInt(2));
		swFpWpStateWp0 = FpState.valueOfCode(bis.readUnsignedInt(2));
		bis.skipBits(32);
	}

	public int getSwCmdRecvCnt() {
		return swCmdRecvCnt;
	}

	public void setSwCmdRecvCnt(int swCmdRecvCnt) {
		this.swCmdRecvCnt = swCmdRecvCnt;
	}

	public int getSwCmdFmtCnt() {
		return swCmdFmtCnt;
	}

	public void setSwCmdFmtCnt(int swCmdFmtCnt) {
		this.swCmdFmtCnt = swCmdFmtCnt;
	}

	public int getSwCmdRjctCnt() {
		return swCmdRjctCnt;
	}

	public void setSwCmdRjctCnt(int swCmdRjctCnt) {
		this.swCmdRjctCnt = swCmdRjctCnt;
	}

	public int getSwCmdSuccCnt() {
		return swCmdSuccCnt;
	}

	public void setSwCmdSuccCnt(int swCmdSuccCnt) {
		this.swCmdSuccCnt = swCmdSuccCnt;
	}

	public CommandFailCode getSwCmdFailCode() {
		return swCmdFailCode;
	}

	public void setSwCmdFailCode(CommandFailCode swCmdFailCode) {
		this.swCmdFailCode = swCmdFailCode;
	}

	public boolean isSwCmdXsumState() {
		return swCmdXsumState;
	}

	public void setSwCmdXsumState(boolean swCmdXsumState) {
		this.swCmdXsumState = swCmdXsumState;
	}

	public boolean isSwCmdArmStateUhf() {
		return swCmdArmStateUhf;
	}

	public void setSwCmdArmStateUhf(boolean swCmdArmStateUhf) {
		this.swCmdArmStateUhf = swCmdArmStateUhf;
	}

	public boolean isSwCmdArmStateSeq() {
		return swCmdArmStateSeq;
	}

	public void setSwCmdArmStateSeq(boolean swCmdArmStateSeq) {
		this.swCmdArmStateSeq = swCmdArmStateSeq;
	}

	public boolean isSwCmdArmStateDbg() {
		return swCmdArmStateDbg;
	}

	public void setSwCmdArmStateDbg(boolean swCmdArmStateDbg) {
		this.swCmdArmStateDbg = swCmdArmStateDbg;
	}

	public boolean isSwEpsPwrStateHtr2() {
		return swEpsPwrStateHtr2;
	}

	public void setSwEpsPwrStateHtr2(boolean swEpsPwrStateHtr2) {
		this.swEpsPwrStateHtr2 = swEpsPwrStateHtr2;
	}

	public boolean isSwEpsPwrStateHvps() {
		return swEpsPwrStateHvps;
	}

	public void setSwEpsPwrStateHvps(boolean swEpsPwrStateHvps) {
		this.swEpsPwrStateHvps = swEpsPwrStateHvps;
	}

	public boolean isSwEpsPwrStateRelay() {
		return swEpsPwrStateRelay;
	}

	public void setSwEpsPwrStateRelay(boolean swEpsPwrStateRelay) {
		this.swEpsPwrStateRelay = swEpsPwrStateRelay;
	}

	public boolean isSwEpsPwrStateDet() {
		return swEpsPwrStateDet;
	}

	public void setSwEpsPwrStateDet(boolean swEpsPwrStateDet) {
		this.swEpsPwrStateDet = swEpsPwrStateDet;
	}

	public boolean isSwEpsPwrStateDeploy() {
		return swEpsPwrStateDeploy;
	}

	public void setSwEpsPwrStateDeploy(boolean swEpsPwrStateDeploy) {
		this.swEpsPwrStateDeploy = swEpsPwrStateDeploy;
	}

	public boolean isSwEpsPwrStateSband() {
		return swEpsPwrStateSband;
	}

	public void setSwEpsPwrStateSband(boolean swEpsPwrStateSband) {
		this.swEpsPwrStateSband = swEpsPwrStateSband;
	}

	public boolean isSwEpsPwrStateUhf() {
		return swEpsPwrStateUhf;
	}

	public void setSwEpsPwrStateUhf(boolean swEpsPwrStateUhf) {
		this.swEpsPwrStateUhf = swEpsPwrStateUhf;
	}

	public boolean isSwEpsPwrStateAdcs() {
		return swEpsPwrStateAdcs;
	}

	public void setSwEpsPwrStateAdcs(boolean swEpsPwrStateAdcs) {
		this.swEpsPwrStateAdcs = swEpsPwrStateAdcs;
	}

	public long getSwTimeSinceRx() {
		return swTimeSinceRx;
	}

	public void setSwTimeSinceRx(long swTimeSinceRx) {
		this.swTimeSinceRx = swTimeSinceRx;
	}

	public boolean isSwBatAliveState() {
		return swBatAliveState;
	}

	public void setSwBatAliveState(boolean swBatAliveState) {
		this.swBatAliveState = swBatAliveState;
	}

	public int getSwModeCltCnt() {
		return swModeCltCnt;
	}

	public void setSwModeCltCnt(int swModeCltCnt) {
		this.swModeCltCnt = swModeCltCnt;
	}

	public SystemMode getSwModeSystemMode() {
		return swModeSystemMode;
	}

	public void setSwModeSystemMode(SystemMode swModeSystemMode) {
		this.swModeSystemMode = swModeSystemMode;
	}

	public boolean isSwSbandSyncState() {
		return swSbandSyncState;
	}

	public void setSwSbandSyncState(boolean swSbandSyncState) {
		this.swSbandSyncState = swSbandSyncState;
	}

	public long getSwSbandTimeout() {
		return swSbandTimeout;
	}

	public void setSwSbandTimeout(long swSbandTimeout) {
		this.swSbandTimeout = swSbandTimeout;
	}

	public int getSwUhfAlive() {
		return swUhfAlive;
	}

	public void setSwUhfAlive(int swUhfAlive) {
		this.swUhfAlive = swUhfAlive;
	}

	public int getSwUhfTemp() {
		return swUhfTemp;
	}

	public void setSwUhfTemp(int swUhfTemp) {
		this.swUhfTemp = swUhfTemp;
	}

	public SequenceState getSwSeqStateAuto() {
		return swSeqStateAuto;
	}

	public void setSwSeqStateAuto(SequenceState swSeqStateAuto) {
		this.swSeqStateAuto = swSeqStateAuto;
	}

	public SequenceState getSwSeqStateOp1() {
		return swSeqStateOp1;
	}

	public void setSwSeqStateOp1(SequenceState swSeqStateOp1) {
		this.swSeqStateOp1 = swSeqStateOp1;
	}

	public SequenceState getSwSeqStateOp2() {
		return swSeqStateOp2;
	}

	public void setSwSeqStateOp2(SequenceState swSeqStateOp2) {
		this.swSeqStateOp2 = swSeqStateOp2;
	}

	public SequenceState getSwSeqStateOp3() {
		return swSeqStateOp3;
	}

	public void setSwSeqStateOp3(SequenceState swSeqStateOp3) {
		this.swSeqStateOp3 = swSeqStateOp3;
	}

	public SequenceStopCode getSwSeqStopCodeAuto() {
		return swSeqStopCodeAuto;
	}

	public void setSwSeqStopCodeAuto(SequenceStopCode swSeqStopCodeAuto) {
		this.swSeqStopCodeAuto = swSeqStopCodeAuto;
	}

	public SequenceStopCode getSwSeqStopCodeOp1() {
		return swSeqStopCodeOp1;
	}

	public void setSwSeqStopCodeOp1(SequenceStopCode swSeqStopCodeOp1) {
		this.swSeqStopCodeOp1 = swSeqStopCodeOp1;
	}

	public SequenceStopCode getSwSeqStopCodeOp2() {
		return swSeqStopCodeOp2;
	}

	public void setSwSeqStopCodeOp2(SequenceStopCode swSeqStopCodeOp2) {
		this.swSeqStopCodeOp2 = swSeqStopCodeOp2;
	}

	public SequenceStopCode getSwSeqStopCodeOp3() {
		return swSeqStopCodeOp3;
	}

	public void setSwSeqStopCodeOp3(SequenceStopCode swSeqStopCodeOp3) {
		this.swSeqStopCodeOp3 = swSeqStopCodeOp3;
	}

	public SequenceBuffer getSwSeqExecBufAuto() {
		return swSeqExecBufAuto;
	}

	public void setSwSeqExecBufAuto(SequenceBuffer swSeqExecBufAuto) {
		this.swSeqExecBufAuto = swSeqExecBufAuto;
	}

	public SequenceBuffer getSwSeqExecBufOp1() {
		return swSeqExecBufOp1;
	}

	public void setSwSeqExecBufOp1(SequenceBuffer swSeqExecBufOp1) {
		this.swSeqExecBufOp1 = swSeqExecBufOp1;
	}

	public SequenceBuffer getSwSeqExecBufOp2() {
		return swSeqExecBufOp2;
	}

	public void setSwSeqExecBufOp2(SequenceBuffer swSeqExecBufOp2) {
		this.swSeqExecBufOp2 = swSeqExecBufOp2;
	}

	public SequenceBuffer getSwSeqExecBufOp3() {
		return swSeqExecBufOp3;
	}

	public void setSwSeqExecBufOp3(SequenceBuffer swSeqExecBufOp3) {
		this.swSeqExecBufOp3 = swSeqExecBufOp3;
	}

	public long getSwStorePartitionWriteMisc() {
		return swStorePartitionWriteMisc;
	}

	public void setSwStorePartitionWriteMisc(long swStorePartitionWriteMisc) {
		this.swStorePartitionWriteMisc = swStorePartitionWriteMisc;
	}

	public long getSwStorePartitionReadMisc() {
		return swStorePartitionReadMisc;
	}

	public void setSwStorePartitionReadMisc(long swStorePartitionReadMisc) {
		this.swStorePartitionReadMisc = swStorePartitionReadMisc;
	}

	public long getSwStorePartitionWriteAdcs() {
		return swStorePartitionWriteAdcs;
	}

	public void setSwStorePartitionWriteAdcs(long swStorePartitionWriteAdcs) {
		this.swStorePartitionWriteAdcs = swStorePartitionWriteAdcs;
	}

	public long getSwStorePartitionReadAdcs() {
		return swStorePartitionReadAdcs;
	}

	public void setSwStorePartitionReadAdcs(long swStorePartitionReadAdcs) {
		this.swStorePartitionReadAdcs = swStorePartitionReadAdcs;
	}

	public long getSwStorePartitionWriteBeacon() {
		return swStorePartitionWriteBeacon;
	}

	public void setSwStorePartitionWriteBeacon(long swStorePartitionWriteBeacon) {
		this.swStorePartitionWriteBeacon = swStorePartitionWriteBeacon;
	}

	public long getSwStorePartitionReadBeacon() {
		return swStorePartitionReadBeacon;
	}

	public void setSwStorePartitionReadBeacon(long swStorePartitionReadBeacon) {
		this.swStorePartitionReadBeacon = swStorePartitionReadBeacon;
	}

	public long getSwStorePartitionWriteLog() {
		return swStorePartitionWriteLog;
	}

	public void setSwStorePartitionWriteLog(long swStorePartitionWriteLog) {
		this.swStorePartitionWriteLog = swStorePartitionWriteLog;
	}

	public long getSwStorePartitionReadLog() {
		return swStorePartitionReadLog;
	}

	public void setSwStorePartitionReadLog(long swStorePartitionReadLog) {
		this.swStorePartitionReadLog = swStorePartitionReadLog;
	}

	public long getSwStorePartitionWriteSci() {
		return swStorePartitionWriteSci;
	}

	public void setSwStorePartitionWriteSci(long swStorePartitionWriteSci) {
		this.swStorePartitionWriteSci = swStorePartitionWriteSci;
	}

	public long getSwStorePartitionReadSci() {
		return swStorePartitionReadSci;
	}

	public void setSwStorePartitionReadSci(long swStorePartitionReadSci) {
		this.swStorePartitionReadSci = swStorePartitionReadSci;
	}

	public int getSwFpRespCnt() {
		return swFpRespCnt;
	}

	public void setSwFpRespCnt(int swFpRespCnt) {
		this.swFpRespCnt = swFpRespCnt;
	}

	public int getSwAnaBusV() {
		return swAnaBusV;
	}

	public void setSwAnaBusV(int swAnaBusV) {
		this.swAnaBusV = swAnaBusV;
	}

	public int getSwAna3p3V() {
		return swAna3p3V;
	}

	public void setSwAna3p3V(int swAna3p3V) {
		this.swAna3p3V = swAna3p3V;
	}

	public int getSwAna2p5V() {
		return swAna2p5V;
	}

	public void setSwAna2p5V(int swAna2p5V) {
		this.swAna2p5V = swAna2p5V;
	}

	public int getSwAna1p8V() {
		return swAna1p8V;
	}

	public void setSwAna1p8V(int swAna1p8V) {
		this.swAna1p8V = swAna1p8V;
	}

	public int getSwAna1p0V() {
		return swAna1p0V;
	}

	public void setSwAna1p0V(int swAna1p0V) {
		this.swAna1p0V = swAna1p0V;
	}

	public int getSwAna3p3I() {
		return swAna3p3I;
	}

	public void setSwAna3p3I(int swAna3p3I) {
		this.swAna3p3I = swAna3p3I;
	}

	public int getSwAna1p8I() {
		return swAna1p8I;
	}

	public void setSwAna1p8I(int swAna1p8I) {
		this.swAna1p8I = swAna1p8I;
	}

	public int getSwAna1p0I() {
		return swAna1p0I;
	}

	public void setSwAna1p0I(int swAna1p0I) {
		this.swAna1p0I = swAna1p0I;
	}

	public int getSwAnaCdhTemp() {
		return swAnaCdhTemp;
	}

	public void setSwAnaCdhTemp(int swAnaCdhTemp) {
		this.swAnaCdhTemp = swAnaCdhTemp;
	}

	public int getSwAnaCdh3p3Ref() {
		return swAnaCdh3p3Ref;
	}

	public void setSwAnaCdh3p3Ref(int swAnaCdh3p3Ref) {
		this.swAnaCdh3p3Ref = swAnaCdh3p3Ref;
	}

	public int getSwAnaSa12V() {
		return swAnaSa12V;
	}

	public void setSwAnaSa12V(int swAnaSa12V) {
		this.swAnaSa12V = swAnaSa12V;
	}

	public int getSwAnaSa12I() {
		return swAnaSa12I;
	}

	public void setSwAnaSa12I(int swAnaSa12I) {
		this.swAnaSa12I = swAnaSa12I;
	}

	public int getSwAnaSa34V() {
		return swAnaSa34V;
	}

	public void setSwAnaSa34V(int swAnaSa34V) {
		this.swAnaSa34V = swAnaSa34V;
	}

	public int getSwAnaSa34I() {
		return swAnaSa34I;
	}

	public void setSwAnaSa34I(int swAnaSa34I) {
		this.swAnaSa34I = swAnaSa34I;
	}

	public int getSwAnaBat1V() {
		return swAnaBat1V;
	}

	public void setSwAnaBat1V(int swAnaBat1V) {
		this.swAnaBat1V = swAnaBat1V;
	}

	public int getSwAnaBat2V() {
		return swAnaBat2V;
	}

	public void setSwAnaBat2V(int swAnaBat2V) {
		this.swAnaBat2V = swAnaBat2V;
	}

	public int getSwAnaEpsTemp() {
		return swAnaEpsTemp;
	}

	public void setSwAnaEpsTemp(int swAnaEpsTemp) {
		this.swAnaEpsTemp = swAnaEpsTemp;
	}

	public int getSwAnaEps3p3Ref() {
		return swAnaEps3p3Ref;
	}

	public void setSwAnaEps3p3Ref(int swAnaEps3p3Ref) {
		this.swAnaEps3p3Ref = swAnaEps3p3Ref;
	}

	public int getSwAnaEpsBusV() {
		return swAnaEpsBusV;
	}

	public void setSwAnaEpsBusV(int swAnaEpsBusV) {
		this.swAnaEpsBusV = swAnaEpsBusV;
	}

	public int getSwAnaEpsBusI() {
		return swAnaEpsBusI;
	}

	public void setSwAnaEpsBusI(int swAnaEpsBusI) {
		this.swAnaEpsBusI = swAnaEpsBusI;
	}

	public int getSwAnaXactV() {
		return swAnaXactV;
	}

	public void setSwAnaXactV(int swAnaXactV) {
		this.swAnaXactV = swAnaXactV;
	}

	public int getSwAnaXactI() {
		return swAnaXactI;
	}

	public void setSwAnaXactI(int swAnaXactI) {
		this.swAnaXactI = swAnaXactI;
	}

	public int getSwAnaUhfV() {
		return swAnaUhfV;
	}

	public void setSwAnaUhfV(int swAnaUhfV) {
		this.swAnaUhfV = swAnaUhfV;
	}

	public int getSwAnaUhfI() {
		return swAnaUhfI;
	}

	public void setSwAnaUhfI(int swAnaUhfI) {
		this.swAnaUhfI = swAnaUhfI;
	}

	public int getSwAnaSbandV() {
		return swAnaSbandV;
	}

	public void setSwAnaSbandV(int swAnaSbandV) {
		this.swAnaSbandV = swAnaSbandV;
	}

	public int getSwAnaSbandI() {
		return swAnaSbandI;
	}

	public void setSwAnaSbandI(int swAnaSbandI) {
		this.swAnaSbandI = swAnaSbandI;
	}

	public int getSwAnaInstV() {
		return swAnaInstV;
	}

	public void setSwAnaInstV(int swAnaInstV) {
		this.swAnaInstV = swAnaInstV;
	}

	public int getSwAnaInstI() {
		return swAnaInstI;
	}

	public void setSwAnaInstI(int swAnaInstI) {
		this.swAnaInstI = swAnaInstI;
	}

	public int getSwAnaIfbV() {
		return swAnaIfbV;
	}

	public void setSwAnaIfbV(int swAnaIfbV) {
		this.swAnaIfbV = swAnaIfbV;
	}

	public int getSwAnaIfbI() {
		return swAnaIfbI;
	}

	public void setSwAnaIfbI(int swAnaIfbI) {
		this.swAnaIfbI = swAnaIfbI;
	}

	public int getSwAnaIfbTemp() {
		return swAnaIfbTemp;
	}

	public void setSwAnaIfbTemp(int swAnaIfbTemp) {
		this.swAnaIfbTemp = swAnaIfbTemp;
	}

	public AdcsAliveState getSwAdcsAlive() {
		return swAdcsAlive;
	}

	public void setSwAdcsAlive(AdcsAliveState swAdcsAlive) {
		this.swAdcsAlive = swAdcsAlive;
	}

	public boolean isSwAdcsEcl() {
		return swAdcsEcl;
	}

	public void setSwAdcsEcl(boolean swAdcsEcl) {
		this.swAdcsEcl = swAdcsEcl;
	}

	public boolean isSwAdcsAttValid() {
		return swAdcsAttValid;
	}

	public void setSwAdcsAttValid(boolean swAdcsAttValid) {
		this.swAdcsAttValid = swAdcsAttValid;
	}

	public boolean isSwAdcsRefValid() {
		return swAdcsRefValid;
	}

	public void setSwAdcsRefValid(boolean swAdcsRefValid) {
		this.swAdcsRefValid = swAdcsRefValid;
	}

	public boolean isSwAdcsTimeValid() {
		return swAdcsTimeValid;
	}

	public void setSwAdcsTimeValid(boolean swAdcsTimeValid) {
		this.swAdcsTimeValid = swAdcsTimeValid;
	}

	public AdcsMode getSwAdcsMode() {
		return swAdcsMode;
	}

	public void setSwAdcsMode(AdcsMode swAdcsMode) {
		this.swAdcsMode = swAdcsMode;
	}

	public boolean isSwAdcsRecommendSunPoint() {
		return swAdcsRecommendSunPoint;
	}

	public void setSwAdcsRecommendSunPoint(boolean swAdcsRecommendSunPoint) {
		this.swAdcsRecommendSunPoint = swAdcsRecommendSunPoint;
	}

	public SunPointState getSwAdcsSunPointState() {
		return swAdcsSunPointState;
	}

	public void setSwAdcsSunPointState(SunPointState swAdcsSunPointState) {
		this.swAdcsSunPointState = swAdcsSunPointState;
	}

	public FpState getSwFpTaskState() {
		return swFpTaskState;
	}

	public void setSwFpTaskState(FpState swFpTaskState) {
		this.swFpTaskState = swFpTaskState;
	}

	public int getSwAdcsAnaVoltage2p5() {
		return swAdcsAnaVoltage2p5;
	}

	public void setSwAdcsAnaVoltage2p5(int swAdcsAnaVoltage2p5) {
		this.swAdcsAnaVoltage2p5 = swAdcsAnaVoltage2p5;
	}

	public int getSwAdcsAnaVoltage1p8() {
		return swAdcsAnaVoltage1p8;
	}

	public void setSwAdcsAnaVoltage1p8(int swAdcsAnaVoltage1p8) {
		this.swAdcsAnaVoltage1p8 = swAdcsAnaVoltage1p8;
	}

	public int getSwAdcsAnaVoltage1p0() {
		return swAdcsAnaVoltage1p0;
	}

	public void setSwAdcsAnaVoltage1p0(int swAdcsAnaVoltage1p0) {
		this.swAdcsAnaVoltage1p0 = swAdcsAnaVoltage1p0;
	}

	public int getSwAdcsAnaDetTemp() {
		return swAdcsAnaDetTemp;
	}

	public void setSwAdcsAnaDetTemp(int swAdcsAnaDetTemp) {
		this.swAdcsAnaDetTemp = swAdcsAnaDetTemp;
	}

	public int getSwAdcsAnaMotor1Temp() {
		return swAdcsAnaMotor1Temp;
	}

	public void setSwAdcsAnaMotor1Temp(int swAdcsAnaMotor1Temp) {
		this.swAdcsAnaMotor1Temp = swAdcsAnaMotor1Temp;
	}

	public int getSwAdcsAnaMotor2Temp() {
		return swAdcsAnaMotor2Temp;
	}

	public void setSwAdcsAnaMotor2Temp(int swAdcsAnaMotor2Temp) {
		this.swAdcsAnaMotor2Temp = swAdcsAnaMotor2Temp;
	}

	public int getSwAdcsAnaMotor3Temp() {
		return swAdcsAnaMotor3Temp;
	}

	public void setSwAdcsAnaMotor3Temp(int swAdcsAnaMotor3Temp) {
		this.swAdcsAnaMotor3Temp = swAdcsAnaMotor3Temp;
	}

	public int getSwAdcsAnaMotor4Temp() {
		return swAdcsAnaMotor4Temp;
	}

	public void setSwAdcsAnaMotor4Temp(int swAdcsAnaMotor4Temp) {
		this.swAdcsAnaMotor4Temp = swAdcsAnaMotor4Temp;
	}

	public int getSwAdcsAnaDigitalBusV() {
		return swAdcsAnaDigitalBusV;
	}

	public void setSwAdcsAnaDigitalBusV(int swAdcsAnaDigitalBusV) {
		this.swAdcsAnaDigitalBusV = swAdcsAnaDigitalBusV;
	}

	public int getSwAdcsCmdAcpt() {
		return swAdcsCmdAcpt;
	}

	public void setSwAdcsCmdAcpt(int swAdcsCmdAcpt) {
		this.swAdcsCmdAcpt = swAdcsCmdAcpt;
	}

	public int getSwAdcsCmdFail() {
		return swAdcsCmdFail;
	}

	public void setSwAdcsCmdFail(int swAdcsCmdFail) {
		this.swAdcsCmdFail = swAdcsCmdFail;
	}

	public int getSwAdcsTime() {
		return swAdcsTime;
	}

	public void setSwAdcsTime(int swAdcsTime) {
		this.swAdcsTime = swAdcsTime;
	}

	public int getSwAdcsSunVec1() {
		return swAdcsSunVec1;
	}

	public void setSwAdcsSunVec1(int swAdcsSunVec1) {
		this.swAdcsSunVec1 = swAdcsSunVec1;
	}

	public int getSwAdcsSunVec2() {
		return swAdcsSunVec2;
	}

	public void setSwAdcsSunVec2(int swAdcsSunVec2) {
		this.swAdcsSunVec2 = swAdcsSunVec2;
	}

	public int getSwAdcsSunVec3() {
		return swAdcsSunVec3;
	}

	public void setSwAdcsSunVec3(int swAdcsSunVec3) {
		this.swAdcsSunVec3 = swAdcsSunVec3;
	}

	public int getSwAdcsWheelSp1() {
		return swAdcsWheelSp1;
	}

	public void setSwAdcsWheelSp1(int swAdcsWheelSp1) {
		this.swAdcsWheelSp1 = swAdcsWheelSp1;
	}

	public int getSwAdcsWheelSp2() {
		return swAdcsWheelSp2;
	}

	public void setSwAdcsWheelSp2(int swAdcsWheelSp2) {
		this.swAdcsWheelSp2 = swAdcsWheelSp2;
	}

	public int getSwAdcsWheelSp3() {
		return swAdcsWheelSp3;
	}

	public void setSwAdcsWheelSp3(int swAdcsWheelSp3) {
		this.swAdcsWheelSp3 = swAdcsWheelSp3;
	}

	public int getSwAdcsBodyRt1() {
		return swAdcsBodyRt1;
	}

	public void setSwAdcsBodyRt1(int swAdcsBodyRt1) {
		this.swAdcsBodyRt1 = swAdcsBodyRt1;
	}

	public float getSwAdcsBodyRt1Dps() {
		return swAdcsBodyRt1Dps;
	}

	public void setSwAdcsBodyRt1Dps(float swAdcsBodyRt1Dps) {
		this.swAdcsBodyRt1Dps = swAdcsBodyRt1Dps;
	}

	public float getSwAdcsBodyRt1Rpm() {
		return swAdcsBodyRt1Rpm;
	}

	public void setSwAdcsBodyRt1Rpm(float swAdcsBodyRt1Rpm) {
		this.swAdcsBodyRt1Rpm = swAdcsBodyRt1Rpm;
	}

	public int getSwAdcsBodyRt2() {
		return swAdcsBodyRt2;
	}

	public void setSwAdcsBodyRt2(int swAdcsBodyRt2) {
		this.swAdcsBodyRt2 = swAdcsBodyRt2;
	}

	public float getSwAdcsBodyRt2Dps() {
		return swAdcsBodyRt2Dps;
	}

	public void setSwAdcsBodyRt2Dps(float swAdcsBodyRt2Dps) {
		this.swAdcsBodyRt2Dps = swAdcsBodyRt2Dps;
	}

	public float getSwAdcsBodyRt2Rpm() {
		return swAdcsBodyRt2Rpm;
	}

	public void setSwAdcsBodyRt2Rpm(float swAdcsBodyRt2Rpm) {
		this.swAdcsBodyRt2Rpm = swAdcsBodyRt2Rpm;
	}

	public int getSwAdcsBodyRt3() {
		return swAdcsBodyRt3;
	}

	public void setSwAdcsBodyRt3(int swAdcsBodyRt3) {
		this.swAdcsBodyRt3 = swAdcsBodyRt3;
	}

	public float getSwAdcsBodyRt3Dps() {
		return swAdcsBodyRt3Dps;
	}

	public void setSwAdcsBodyRt3Dps(float swAdcsBodyRt3Dps) {
		this.swAdcsBodyRt3Dps = swAdcsBodyRt3Dps;
	}

	public float getSwAdcsBodyRt3Rpm() {
		return swAdcsBodyRt3Rpm;
	}

	public void setSwAdcsBodyRt3Rpm(float swAdcsBodyRt3Rpm) {
		this.swAdcsBodyRt3Rpm = swAdcsBodyRt3Rpm;
	}

	public int getSwAdcsBodyQuat1() {
		return swAdcsBodyQuat1;
	}

	public void setSwAdcsBodyQuat1(int swAdcsBodyQuat1) {
		this.swAdcsBodyQuat1 = swAdcsBodyQuat1;
	}

	public int getSwAdcsBodyQuat2() {
		return swAdcsBodyQuat2;
	}

	public void setSwAdcsBodyQuat2(int swAdcsBodyQuat2) {
		this.swAdcsBodyQuat2 = swAdcsBodyQuat2;
	}

	public int getSwAdcsBodyQuat3() {
		return swAdcsBodyQuat3;
	}

	public void setSwAdcsBodyQuat3(int swAdcsBodyQuat3) {
		this.swAdcsBodyQuat3 = swAdcsBodyQuat3;
	}

	public int getSwAdcsBodyQuat4() {
		return swAdcsBodyQuat4;
	}

	public void setSwAdcsBodyQuat4(int swAdcsBodyQuat4) {
		this.swAdcsBodyQuat4 = swAdcsBodyQuat4;
	}

	public long getSwSpare0() {
		return swSpare0;
	}

	public void setSwSpare0(long swSpare0) {
		this.swSpare0 = swSpare0;
	}

	public long getSwSpare1() {
		return swSpare1;
	}

	public void setSwSpare1(long swSpare1) {
		this.swSpare1 = swSpare1;
	}

	public int getSwFpPassiveCount() {
		return swFpPassiveCount;
	}

	public void setSwFpPassiveCount(int swFpPassiveCount) {
		this.swFpPassiveCount = swFpPassiveCount;
	}

	public int getSwFpErrCount() {
		return swFpErrCount;
	}

	public void setSwFpErrCount(int swFpErrCount) {
		this.swFpErrCount = swFpErrCount;
	}

	public FpState getSwFpWpStateWp31() {
		return swFpWpStateWp31;
	}

	public void setSwFpWpStateWp31(FpState swFpWpStateWp31) {
		this.swFpWpStateWp31 = swFpWpStateWp31;
	}

	public FpState getSwFpWpStateWp30() {
		return swFpWpStateWp30;
	}

	public void setSwFpWpStateWp30(FpState swFpWpStateWp30) {
		this.swFpWpStateWp30 = swFpWpStateWp30;
	}

	public FpState getSwFpWpStateWp29() {
		return swFpWpStateWp29;
	}

	public void setSwFpWpStateWp29(FpState swFpWpStateWp29) {
		this.swFpWpStateWp29 = swFpWpStateWp29;
	}

	public FpState getSwFpWpStateWp28() {
		return swFpWpStateWp28;
	}

	public void setSwFpWpStateWp28(FpState swFpWpStateWp28) {
		this.swFpWpStateWp28 = swFpWpStateWp28;
	}

	public FpState getSwFpWpStateWp27() {
		return swFpWpStateWp27;
	}

	public void setSwFpWpStateWp27(FpState swFpWpStateWp27) {
		this.swFpWpStateWp27 = swFpWpStateWp27;
	}

	public FpState getSwFpWpStateWp26() {
		return swFpWpStateWp26;
	}

	public void setSwFpWpStateWp26(FpState swFpWpStateWp26) {
		this.swFpWpStateWp26 = swFpWpStateWp26;
	}

	public FpState getSwFpWpStateWp25() {
		return swFpWpStateWp25;
	}

	public void setSwFpWpStateWp25(FpState swFpWpStateWp25) {
		this.swFpWpStateWp25 = swFpWpStateWp25;
	}

	public FpState getSwFpWpStateWp24() {
		return swFpWpStateWp24;
	}

	public void setSwFpWpStateWp24(FpState swFpWpStateWp24) {
		this.swFpWpStateWp24 = swFpWpStateWp24;
	}

	public FpState getSwFpWpStateWp23() {
		return swFpWpStateWp23;
	}

	public void setSwFpWpStateWp23(FpState swFpWpStateWp23) {
		this.swFpWpStateWp23 = swFpWpStateWp23;
	}

	public FpState getSwFpWpStateWp22() {
		return swFpWpStateWp22;
	}

	public void setSwFpWpStateWp22(FpState swFpWpStateWp22) {
		this.swFpWpStateWp22 = swFpWpStateWp22;
	}

	public FpState getSwFpWpStateWp21() {
		return swFpWpStateWp21;
	}

	public void setSwFpWpStateWp21(FpState swFpWpStateWp21) {
		this.swFpWpStateWp21 = swFpWpStateWp21;
	}

	public FpState getSwFpWpStateWp20() {
		return swFpWpStateWp20;
	}

	public void setSwFpWpStateWp20(FpState swFpWpStateWp20) {
		this.swFpWpStateWp20 = swFpWpStateWp20;
	}

	public FpState getSwFpWpStateWp19() {
		return swFpWpStateWp19;
	}

	public void setSwFpWpStateWp19(FpState swFpWpStateWp19) {
		this.swFpWpStateWp19 = swFpWpStateWp19;
	}

	public FpState getSwFpWpStateWp18() {
		return swFpWpStateWp18;
	}

	public void setSwFpWpStateWp18(FpState swFpWpStateWp18) {
		this.swFpWpStateWp18 = swFpWpStateWp18;
	}

	public FpState getSwFpWpStateWp17() {
		return swFpWpStateWp17;
	}

	public void setSwFpWpStateWp17(FpState swFpWpStateWp17) {
		this.swFpWpStateWp17 = swFpWpStateWp17;
	}

	public FpState getSwFpWpStateWp16() {
		return swFpWpStateWp16;
	}

	public void setSwFpWpStateWp16(FpState swFpWpStateWp16) {
		this.swFpWpStateWp16 = swFpWpStateWp16;
	}

	public FpState getSwFpWpStateWp15() {
		return swFpWpStateWp15;
	}

	public void setSwFpWpStateWp15(FpState swFpWpStateWp15) {
		this.swFpWpStateWp15 = swFpWpStateWp15;
	}

	public FpState getSwFpWpStateWp14() {
		return swFpWpStateWp14;
	}

	public void setSwFpWpStateWp14(FpState swFpWpStateWp14) {
		this.swFpWpStateWp14 = swFpWpStateWp14;
	}

	public FpState getSwFpWpStateWp13() {
		return swFpWpStateWp13;
	}

	public void setSwFpWpStateWp13(FpState swFpWpStateWp13) {
		this.swFpWpStateWp13 = swFpWpStateWp13;
	}

	public FpState getSwFpWpStateWp12() {
		return swFpWpStateWp12;
	}

	public void setSwFpWpStateWp12(FpState swFpWpStateWp12) {
		this.swFpWpStateWp12 = swFpWpStateWp12;
	}

	public FpState getSwFpWpStateWp11() {
		return swFpWpStateWp11;
	}

	public void setSwFpWpStateWp11(FpState swFpWpStateWp11) {
		this.swFpWpStateWp11 = swFpWpStateWp11;
	}

	public FpState getSwFpWpStateWp10() {
		return swFpWpStateWp10;
	}

	public void setSwFpWpStateWp10(FpState swFpWpStateWp10) {
		this.swFpWpStateWp10 = swFpWpStateWp10;
	}

	public FpState getSwFpWpStateWp9() {
		return swFpWpStateWp9;
	}

	public void setSwFpWpStateWp9(FpState swFpWpStateWp9) {
		this.swFpWpStateWp9 = swFpWpStateWp9;
	}

	public FpState getSwFpWpStateWp8() {
		return swFpWpStateWp8;
	}

	public void setSwFpWpStateWp8(FpState swFpWpStateWp8) {
		this.swFpWpStateWp8 = swFpWpStateWp8;
	}

	public FpState getSwFpWpStateWp7() {
		return swFpWpStateWp7;
	}

	public void setSwFpWpStateWp7(FpState swFpWpStateWp7) {
		this.swFpWpStateWp7 = swFpWpStateWp7;
	}

	public FpState getSwFpWpStateWp6() {
		return swFpWpStateWp6;
	}

	public void setSwFpWpStateWp6(FpState swFpWpStateWp6) {
		this.swFpWpStateWp6 = swFpWpStateWp6;
	}

	public FpState getSwFpWpStateWp5() {
		return swFpWpStateWp5;
	}

	public void setSwFpWpStateWp5(FpState swFpWpStateWp5) {
		this.swFpWpStateWp5 = swFpWpStateWp5;
	}

	public FpState getSwFpWpStateWp4() {
		return swFpWpStateWp4;
	}

	public void setSwFpWpStateWp4(FpState swFpWpStateWp4) {
		this.swFpWpStateWp4 = swFpWpStateWp4;
	}

	public FpState getSwFpWpStateWp3() {
		return swFpWpStateWp3;
	}

	public void setSwFpWpStateWp3(FpState swFpWpStateWp3) {
		this.swFpWpStateWp3 = swFpWpStateWp3;
	}

	public FpState getSwFpWpStateWp2() {
		return swFpWpStateWp2;
	}

	public void setSwFpWpStateWp2(FpState swFpWpStateWp2) {
		this.swFpWpStateWp2 = swFpWpStateWp2;
	}

	public FpState getSwFpWpStateWp1() {
		return swFpWpStateWp1;
	}

	public void setSwFpWpStateWp1(FpState swFpWpStateWp1) {
		this.swFpWpStateWp1 = swFpWpStateWp1;
	}

	public FpState getSwFpWpStateWp0() {
		return swFpWpStateWp0;
	}

	public void setSwFpWpStateWp0(FpState swFpWpStateWp0) {
		this.swFpWpStateWp0 = swFpWpStateWp0;
	}

}
