package ru.r2cloud.jradio.marina;

import java.util.Base64;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Img {

	private static Pattern BASE64 = Pattern.compile("([A-Za-z0-9+/]+={0,2})");

	private String datetime;
	private String uid;
	private int packetNum;
	private int totalPackets;
	private byte[] data;

	public Img() {
		// do nothing
	}

	public Img(String[] parts) {
		int i = 1;
		datetime = parts[i++];
		uid = parts[i++];
		packetNum = Integer.parseInt(parts[i++]);
		totalPackets = Integer.parseInt(parts[i++]);
		Matcher m = BASE64.matcher(parts[i++]);
		if (!m.find()) {
			throw new IllegalArgumentException("invalid base64");
		}
		String encoded = m.group(1);
		int equalIndex = encoded.indexOf('=');
		if (equalIndex != -1) {
			encoded = encoded.substring(0, equalIndex);
		}
		if (encoded.length() % 4 == 1) {
			encoded = encoded.substring(0, encoded.length() - 2); // strip last char
		}
		StringBuilder padding = new StringBuilder();
		int remaining = (encoded.length() % 4);
		if (remaining > 0) {
			for (int j = 0; j < 4 - remaining; j++) {
				padding.append('=');
			}
		}
		data = Base64.getDecoder().decode(encoded + padding.toString());
	}

	public static void main(String[] args) {
//		int len = 172;
//		String msg = "zAka51p+DO7XG60GdQLhzGX/+XxZmVSZcVDjaQ3xoN4NWu66aXVGO2YLH184zE5SUQflejktDmrIz+8XkCjAHprt+o+CjxDg/ajrPwFFP/Uxetv+B/rvYhSooEQyAAAAAElFTkSuQmCC";
//		Base64.getDecoder().decode(msg.substring(0, len));
	}

	public String getDatetime() {
		return datetime;
	}

	public void setDatetime(String datetime) {
		this.datetime = datetime;
	}

	public String getUid() {
		return uid;
	}

	public void setUid(String uid) {
		this.uid = uid;
	}

	public int getPacketNum() {
		return packetNum;
	}

	public void setPacketNum(int packetNum) {
		this.packetNum = packetNum;
	}

	public int getTotalPackets() {
		return totalPackets;
	}

	public void setTotalPackets(int totalPackets) {
		this.totalPackets = totalPackets;
	}

	public byte[] getData() {
		return data;
	}

	public void setData(byte[] data) {
		this.data = data;
	}

}
