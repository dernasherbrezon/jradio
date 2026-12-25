package ru.r2cloud.jradio.marina;

import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.TreeMap;

import javax.imageio.ImageIO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class MarinaPictureDecoder implements Iterator<BufferedImage> {

	private static final Logger LOG = LoggerFactory.getLogger(MarinaPictureDecoder.class);
	private static final int DEFAULT_CHUNK_SIZE = 128;
	// protects from huge allocations caused by corrupted packet numbers
	private static final int MAX_PACKETS = 65536;

	private final Iterator<TreeMap<Integer, Img>> transmissions;

	public MarinaPictureDecoder(List<MarinaBeacon> beacons) {
		// the same uid with a different total is a separate image
		Map<String, TreeMap<Integer, Img>> grouped = new LinkedHashMap<>();
		for (MarinaBeacon cur : beacons) {
			Img img = cur.getImg();
			if (img == null || img.getPacketNum() < 1 || img.getPacketNum() > img.getTotalPackets() || img.getTotalPackets() > MAX_PACKETS) {
				continue;
			}
			String key = img.getUid() + "," + img.getTotalPackets();
			TreeMap<Integer, Img> packets = grouped.get(key);
			if (packets == null) {
				packets = new TreeMap<>();
				grouped.put(key, packets);
			}
			packets.put(img.getPacketNum(), img);
		}
		transmissions = grouped.values().iterator();
	}

	@Override
	public boolean hasNext() {
		return transmissions.hasNext();
	}

	@Override
	public BufferedImage next() {
		if (!transmissions.hasNext()) {
			throw new NoSuchElementException();
		}
		try {
			return ImageIO.read(new ByteArrayInputStream(assemble(transmissions.next())));
		} catch (Exception e) {
			LOG.info("unable to create image: {}", e.getMessage());
			return null;
		}
	}

	private static byte[] assemble(TreeMap<Integer, Img> packets) throws IOException {
		int chunkSize = DEFAULT_CHUNK_SIZE;
		for (Img cur : packets.values()) {
			// only the last packet can be shorter than others
			if (cur.getPacketNum() != cur.getTotalPackets()) {
				chunkSize = cur.getData().length;
				break;
			}
		}
		byte[] missing = new byte[chunkSize];
		ByteArrayOutputStream result = new ByteArrayOutputStream();
		for (int i = 1; i <= packets.lastKey(); i++) {
			Img cur = packets.get(i);
			// fill the gaps with zeros to keep the offsets of the following packets
			result.write(cur == null ? missing : cur.getData());
		}
		return result.toByteArray();
	}

}
