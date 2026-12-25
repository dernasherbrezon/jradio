package ru.r2cloud.jradio.marina;

public class Sol {

	private Float tempZp;
	private Float tempXp;
	private Float tempYp;
	private Float tempZn;
	private Float tempXn;
	private Float tempYn;
	private Integer diodeZp;
	private Integer diodeXp;
	private Integer diodeYp;
	private Integer diodeZn;
	private Integer diodeXn;
	private Integer diodeYn;

	public Sol() {
		// do nothing
	}

	public Sol(String[] parts) {
		int i = 1;
		tempYn = parseTemp(parts[i++]);
		tempXp = parseTemp(parts[i++]);
		tempZp = parseTemp(parts[i++]);
		tempZn = parseTemp(parts[i++]);
		tempXn = parseTemp(parts[i++]);
		tempYp = parseTemp(parts[i++]);
		diodeYn = parseDiode(parts[i++]);
		diodeXp = parseDiode(parts[i++]);
		diodeZp = parseDiode(parts[i++]);
		diodeZn = parseDiode(parts[i++]);
		diodeXn = parseDiode(parts[i++]);
		diodeYp = parseDiode(parts[i++]);
	}

	// sensors which cannot be read are transmitted as "nan"
	private static Float parseTemp(String value) {
		if (value.equalsIgnoreCase("nan")) {
			return null;
		}
		return Integer.parseInt(value) * 0.01f;
	}

	private static Integer parseDiode(String value) {
		if (value.equalsIgnoreCase("nan")) {
			return null;
		}
		return Integer.valueOf(value);
	}

	public Float getTempZp() {
		return tempZp;
	}

	public void setTempZp(Float tempZp) {
		this.tempZp = tempZp;
	}

	public Float getTempXp() {
		return tempXp;
	}

	public void setTempXp(Float tempXp) {
		this.tempXp = tempXp;
	}

	public Float getTempYp() {
		return tempYp;
	}

	public void setTempYp(Float tempYp) {
		this.tempYp = tempYp;
	}

	public Float getTempZn() {
		return tempZn;
	}

	public void setTempZn(Float tempZn) {
		this.tempZn = tempZn;
	}

	public Float getTempXn() {
		return tempXn;
	}

	public void setTempXn(Float tempXn) {
		this.tempXn = tempXn;
	}

	public Float getTempYn() {
		return tempYn;
	}

	public void setTempYn(Float tempYn) {
		this.tempYn = tempYn;
	}

	public Integer getDiodeZp() {
		return diodeZp;
	}

	public void setDiodeZp(Integer diodeZp) {
		this.diodeZp = diodeZp;
	}

	public Integer getDiodeXp() {
		return diodeXp;
	}

	public void setDiodeXp(Integer diodeXp) {
		this.diodeXp = diodeXp;
	}

	public Integer getDiodeYp() {
		return diodeYp;
	}

	public void setDiodeYp(Integer diodeYp) {
		this.diodeYp = diodeYp;
	}

	public Integer getDiodeZn() {
		return diodeZn;
	}

	public void setDiodeZn(Integer diodeZn) {
		this.diodeZn = diodeZn;
	}

	public Integer getDiodeXn() {
		return diodeXn;
	}

	public void setDiodeXn(Integer diodeXn) {
		this.diodeXn = diodeXn;
	}

	public Integer getDiodeYn() {
		return diodeYn;
	}

	public void setDiodeYn(Integer diodeYn) {
		this.diodeYn = diodeYn;
	}

}
