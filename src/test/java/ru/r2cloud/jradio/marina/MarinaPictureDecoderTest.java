package ru.r2cloud.jradio.marina;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

import org.junit.Test;

import ru.r2cloud.jradio.TestUtil;
import ru.r2cloud.jradio.fec.ViterbiTest;

public class MarinaPictureDecoderTest {

	@Test
	public void testSuccess() throws Exception {
		List<MarinaBeacon> beacons = new ArrayList<>();
		try (BufferedReader r = new BufferedReader(new InputStreamReader(MarinaPictureDecoderTest.class.getClassLoader().getResourceAsStream("marina_beacons.txt")))) {
			String curline = null;
			while ((curline = r.readLine()) != null) {
				curline = curline.trim();
				MarinaBeacon cur = new MarinaBeacon();
				cur.readBeacon(ViterbiTest.hexStringToByteArray(curline));
				beacons.add(cur);
			}
		}
		MarinaPictureDecoder decoder = new MarinaPictureDecoder(beacons);
		assertTrue(decoder.hasNext());
		TestUtil.assertImage("expected/marina/marina.png", decoder.next());
		assertFalse(decoder.hasNext());
	}

}
