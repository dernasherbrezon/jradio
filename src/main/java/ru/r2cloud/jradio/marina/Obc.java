package ru.r2cloud.jradio.marina;

public class Obc {

	private long uptime;
	private long uptimeTotal;
	private long clockTime;
	private int freeHeap;
	private int minEverHeap;
	private int lastUsedBootSlot;
	private int allowedBootAttempts;
	private long lifetimeBootCounter;
	private String resetCause;

	public Obc() {
		// do nothing
	}

	public Obc(String[] parts) {
		int i = 1;
		uptime = Long.parseLong(parts[i++]);
		uptimeTotal = Long.parseLong(parts[i++]);
		clockTime = Long.parseLong(parts[i++]);
		freeHeap = Integer.parseInt(parts[i++]);
		minEverHeap = Integer.parseInt(parts[i++]);
		lastUsedBootSlot = Integer.parseInt(parts[i++]);
		allowedBootAttempts = Integer.parseInt(parts[i++]);
		lifetimeBootCounter = Long.parseLong(parts[i++]);
		resetCause = parts[i++];
	}

	public long getUptime() {
		return uptime;
	}

	public void setUptime(long uptime) {
		this.uptime = uptime;
	}

	public long getUptimeTotal() {
		return uptimeTotal;
	}

	public void setUptimeTotal(long uptimeTotal) {
		this.uptimeTotal = uptimeTotal;
	}

	public long getClockTime() {
		return clockTime;
	}

	public void setClockTime(long clockTime) {
		this.clockTime = clockTime;
	}

	public int getFreeHeap() {
		return freeHeap;
	}

	public void setFreeHeap(int freeHeap) {
		this.freeHeap = freeHeap;
	}

	public int getMinEverHeap() {
		return minEverHeap;
	}

	public void setMinEverHeap(int minEverHeap) {
		this.minEverHeap = minEverHeap;
	}

	public int getLastUsedBootSlot() {
		return lastUsedBootSlot;
	}

	public void setLastUsedBootSlot(int lastUsedBootSlot) {
		this.lastUsedBootSlot = lastUsedBootSlot;
	}

	public int getAllowedBootAttempts() {
		return allowedBootAttempts;
	}

	public void setAllowedBootAttempts(int allowedBootAttempts) {
		this.allowedBootAttempts = allowedBootAttempts;
	}

	public long getLifetimeBootCounter() {
		return lifetimeBootCounter;
	}

	public void setLifetimeBootCounter(long lifetimeBootCounter) {
		this.lifetimeBootCounter = lifetimeBootCounter;
	}

	public String getResetCause() {
		return resetCause;
	}

	public void setResetCause(String resetCause) {
		this.resetCause = resetCause;
	}

}
