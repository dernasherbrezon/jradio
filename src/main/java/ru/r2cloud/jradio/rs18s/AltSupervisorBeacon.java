package ru.r2cloud.jradio.rs18s;

import java.io.IOException;
import ru.r2cloud.jradio.util.LittleEndianDataInputStream;

public class AltSupervisorBeacon {

	private SupervisorHeader head;
	private int mfsFlags;
	private int mfsCached;
	private int mfsSent;
	private int mfsFailed;
	private int mfsNextId;
	private long mfsNextSlot;
	private int sstvState;
	private int sstvFlags;
	private int sstvNextFile;
	private int sstvSent;
	private int sstvRefused;
	private int sstvOutOfArea;
	private long sstvLastTx;
	private boolean mfsEnabled;
	private boolean mfsReady;
	private boolean mfsScanning;
	private boolean mfsLocked;
	private boolean mfsAx25;
	private boolean mfsMore;
	private boolean mfsOnAir;
	private boolean mfsReplay;
	private boolean sstvSet;
	private boolean sstvArea;
	private boolean sstvGrid;
	private boolean sstvFix;
	private boolean sstvOnAir;

	public AltSupervisorBeacon() {
		// do nothing
	}

	public AltSupervisorBeacon(LittleEndianDataInputStream dis) throws IOException {
		head = new SupervisorHeader(dis);
		mfsFlags = dis.readUnsignedByte();
		mfsCached = dis.readUnsignedByte();
		mfsSent = dis.readUnsignedShort();
		mfsFailed = dis.readUnsignedShort();
		mfsNextId = dis.readUnsignedShort();
		mfsNextSlot = dis.readUnsignedInt();
		sstvState = dis.readUnsignedByte();
		sstvFlags = dis.readUnsignedByte();
		sstvNextFile = dis.readUnsignedByte();
		sstvSent = dis.readUnsignedShort();
		sstvRefused = dis.readUnsignedShort();
		sstvOutOfArea = dis.readUnsignedShort();
		sstvLastTx = dis.readUnsignedInt();
		mfsEnabled = (mfsFlags & 0x01) != 0;
		mfsReady = (mfsFlags & 0x02) != 0;
		mfsScanning = (mfsFlags & 0x04) != 0;
		mfsLocked = (mfsFlags & 0x08) != 0;
		mfsAx25 = (mfsFlags & 0x10) != 0;
		mfsMore = (mfsFlags & 0x20) != 0;
		mfsOnAir = (mfsFlags & 0x40) != 0;
		mfsReplay = (mfsFlags & 0x80) != 0;
		sstvSet = (sstvFlags & 0x01) != 0;
		sstvArea = (sstvFlags & 0x02) != 0;
		sstvGrid = (sstvFlags & 0x04) != 0;
		sstvFix = (sstvFlags & 0x08) != 0;
		sstvOnAir = (sstvFlags & 0x10) != 0;
	}

	public SupervisorHeader getHead() {
		return head;
	}

	public void setHead(SupervisorHeader head) {
		this.head = head;
	}

	public int getMfsFlags() {
		return mfsFlags;
	}

	public void setMfsFlags(int mfsFlags) {
		this.mfsFlags = mfsFlags;
	}

	public int getMfsCached() {
		return mfsCached;
	}

	public void setMfsCached(int mfsCached) {
		this.mfsCached = mfsCached;
	}

	public int getMfsSent() {
		return mfsSent;
	}

	public void setMfsSent(int mfsSent) {
		this.mfsSent = mfsSent;
	}

	public int getMfsFailed() {
		return mfsFailed;
	}

	public void setMfsFailed(int mfsFailed) {
		this.mfsFailed = mfsFailed;
	}

	public int getMfsNextId() {
		return mfsNextId;
	}

	public void setMfsNextId(int mfsNextId) {
		this.mfsNextId = mfsNextId;
	}

	public long getMfsNextSlot() {
		return mfsNextSlot;
	}

	public void setMfsNextSlot(long mfsNextSlot) {
		this.mfsNextSlot = mfsNextSlot;
	}

	public int getSstvState() {
		return sstvState;
	}

	public void setSstvState(int sstvState) {
		this.sstvState = sstvState;
	}

	public int getSstvFlags() {
		return sstvFlags;
	}

	public void setSstvFlags(int sstvFlags) {
		this.sstvFlags = sstvFlags;
	}

	public int getSstvNextFile() {
		return sstvNextFile;
	}

	public void setSstvNextFile(int sstvNextFile) {
		this.sstvNextFile = sstvNextFile;
	}

	public int getSstvSent() {
		return sstvSent;
	}

	public void setSstvSent(int sstvSent) {
		this.sstvSent = sstvSent;
	}

	public int getSstvRefused() {
		return sstvRefused;
	}

	public void setSstvRefused(int sstvRefused) {
		this.sstvRefused = sstvRefused;
	}

	public int getSstvOutOfArea() {
		return sstvOutOfArea;
	}

	public void setSstvOutOfArea(int sstvOutOfArea) {
		this.sstvOutOfArea = sstvOutOfArea;
	}

	public long getSstvLastTx() {
		return sstvLastTx;
	}

	public void setSstvLastTx(long sstvLastTx) {
		this.sstvLastTx = sstvLastTx;
	}

	public boolean isMfsEnabled() {
		return mfsEnabled;
	}

	public void setMfsEnabled(boolean mfsEnabled) {
		this.mfsEnabled = mfsEnabled;
	}

	public boolean isMfsReady() {
		return mfsReady;
	}

	public void setMfsReady(boolean mfsReady) {
		this.mfsReady = mfsReady;
	}

	public boolean isMfsScanning() {
		return mfsScanning;
	}

	public void setMfsScanning(boolean mfsScanning) {
		this.mfsScanning = mfsScanning;
	}

	public boolean isMfsLocked() {
		return mfsLocked;
	}

	public void setMfsLocked(boolean mfsLocked) {
		this.mfsLocked = mfsLocked;
	}

	public boolean isMfsAx25() {
		return mfsAx25;
	}

	public void setMfsAx25(boolean mfsAx25) {
		this.mfsAx25 = mfsAx25;
	}

	public boolean isMfsMore() {
		return mfsMore;
	}

	public void setMfsMore(boolean mfsMore) {
		this.mfsMore = mfsMore;
	}

	public boolean isMfsOnAir() {
		return mfsOnAir;
	}

	public void setMfsOnAir(boolean mfsOnAir) {
		this.mfsOnAir = mfsOnAir;
	}

	public boolean isMfsReplay() {
		return mfsReplay;
	}

	public void setMfsReplay(boolean mfsReplay) {
		this.mfsReplay = mfsReplay;
	}

	public boolean isSstvSet() {
		return sstvSet;
	}

	public void setSstvSet(boolean sstvSet) {
		this.sstvSet = sstvSet;
	}

	public boolean isSstvArea() {
		return sstvArea;
	}

	public void setSstvArea(boolean sstvArea) {
		this.sstvArea = sstvArea;
	}

	public boolean isSstvGrid() {
		return sstvGrid;
	}

	public void setSstvGrid(boolean sstvGrid) {
		this.sstvGrid = sstvGrid;
	}

	public boolean isSstvFix() {
		return sstvFix;
	}

	public void setSstvFix(boolean sstvFix) {
		this.sstvFix = sstvFix;
	}

	public boolean isSstvOnAir() {
		return sstvOnAir;
	}

	public void setSstvOnAir(boolean sstvOnAir) {
		this.sstvOnAir = sstvOnAir;
	}

}
