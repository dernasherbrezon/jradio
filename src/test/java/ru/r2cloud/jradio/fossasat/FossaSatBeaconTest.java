package ru.r2cloud.jradio.fossasat;

import static com.google.code.beanmatchers.BeanMatchers.hasValidBeanConstructor;
import static com.google.code.beanmatchers.BeanMatchers.hasValidGettersAndSetters;
import static org.hamcrest.CoreMatchers.allOf;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.junit.Assert.assertArrayEquals;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;

import org.junit.Test;

import ru.r2cloud.jradio.AssertJson;
import ru.r2cloud.jradio.fec.ViterbiTest;

public class FossaSatBeaconTest {

	@Test
	public void testTelemetry2e21() throws Exception {
		FossaSatBeacon result = new FossaSatBeacon();
		result.readBeacon(ViterbiTest.hexStringToByteArray("464F303231016924346BFF6724346B0000000000000000000000000000000804020694"));
		AssertJson.assertObjectsEqual("FossaSatBeaconTelemetry2e21.json", result);
	}

	@Test
	public void testInvalidGpsTime() throws Exception {
		FossaSatBeacon result = new FossaSatBeacon();
		result.readBeacon(ViterbiTest.hexStringToByteArray("464F30323101E323346BFFF050736D0000000000000000000000000000000804020692"));
		AssertJson.assertObjectsEqual("FossaSatBeaconInvalidGpsTime.json", result);
	}

	@Test
	public void testInvalidPosition() throws Exception {
		FossaSatBeacon result = new FossaSatBeacon();
		result.readBeacon(ViterbiTest.hexStringToByteArray("464F303231011729346BFF1729346BE70300836BF6486CBD600180D399F80200000598"));
		AssertJson.assertObjectsEqual("FossaSatBeaconInvalidPosition.json", result);
	}

	@Test
	public void test2e26() throws Exception {
		FossaSatBeacon result = new FossaSatBeacon();
		result.readBeacon(ViterbiTest.hexStringToByteArray("464F303236017B39346BFF3151736D0000010000000000000000000000001819161418"));
		AssertJson.assertObjectsEqual("FossaSatBeacon2e26.json", result);
	}

	@Test
	public void test2e22() throws Exception {
		FossaSatBeacon result = new FossaSatBeacon();
		result.readBeacon(ViterbiTest.hexStringToByteArray("464F30323201C0CB366BFF6851EECE0000000000000000000000000000001113210D18"));
		AssertJson.assertObjectsEqual("FossaSatBeacon2e22.json", result);
	}

	@Test
	public void test2e23() throws Exception {
		FossaSatBeacon result = new FossaSatBeacon();
		result.readBeacon(ViterbiTest.hexStringToByteArray("464F30323301DE1B8C6AFF00000000000001000000000000000000000000F9F61BFB00"));
		AssertJson.assertObjectsEqual("FossaSatBeacon2e23.json", result);
	}

	@Test
	public void test2e25() throws Exception {
		FossaSatBeacon result = new FossaSatBeacon();
		result.readBeacon(ViterbiTest.hexStringToByteArray("464F30323501C0D4366BFFBCD4366B000001000000000000000000000000191818161D"));
		AssertJson.assertObjectsEqual("FossaSatBeacon2e25.json", result);
	}

	@Test
	public void testTelemetry2e27() throws Exception {
		FossaSatBeacon result = new FossaSatBeacon();
		result.readBeacon(ViterbiTest.hexStringToByteArray("464F30323701393A346BFF373A346BDE03016F4FD5E764769A1EA8E4BCF10A0A080C147B41FF0B0B7CAFF8F2EAA404"));
		AssertJson.assertObjectsEqual("FossaSatBeaconTelemetry2e27.json", result);
	}

	@Test
	public void testOrbits() throws Exception {
		FossaSatBeacon result = new FossaSatBeacon();
		result.readBeacon(ViterbiTest.hexStringToByteArray("464F3031390366F92C6B030180001AE5DAF0B732310B380A26211C0E18000044136D79AF8573410304001ACD7F4EB8C86858381326292B340B0000805929333F5573410080001A7B2055B856BA45380A26721CB01A000017119A7BB77F7341C9090000"));
		AssertJson.assertObjectsEqual("FossaSatBeaconOrbits.json", result);
	}

	@Test
	public void testShort() throws Exception {
		FossaSatBeacon result = new FossaSatBeacon();
		result.readBeacon(ViterbiTest.hexStringToByteArray("464F30313904073F366BFFFFC9090000"));
		AssertJson.assertObjectsEqual("FossaSatBeaconShort.json", result);
	}

	@Test
	public void test2e18() throws Exception {
		FossaSatBeacon result = new FossaSatBeacon();
		result.readBeacon(ViterbiTest.hexStringToByteArray("464F30313801CFD6366BFF801343380000000000000000000000000000000C06030C9A"));
		AssertJson.assertObjectsEqual("FossaSatBeacon2e18.json", result);
	}

	@Test
	public void test2e20() throws Exception {
		FossaSatBeacon result = new FossaSatBeacon();
		result.readBeacon(ViterbiTest.hexStringToByteArray("464F3032300128FC6E68FF8013433800000000000000000000000000000004030203AE193330874006363F5FBF712142CDD1105123657D830BFCA9A89EF73FCC2EE51397141FCD47DC0AF864C73ECB27AC248851953B5579B4AC35280CF500488F2E3864EA06E9B6177ECF9B34CD9FF12D88217CE6B21D5A9E1FF1548B53C2AEBE1EFABBBBB61753A538C293E6E6B323AD9D39BC05DE82E157321512CEEFB6DAFE62FCC151A58E2F9739CD75E7B0B34EFB0AAF28F6FB34312AC44896093FD97E29ECD3A28A202C2F4436C61FD1234A8D0C6E5000"));
		AssertJson.assertObjectsEqual("FossaSatBeacon2e20.json", result);
	}

	@Test
	public void testUnknownCallsign() throws Exception {
		byte[] data = ViterbiTest.hexStringToByteArray("464F303939016924346BFF6724346B0000000000000000000000000000000804020694");
		FossaSatBeacon result = new FossaSatBeacon();
		result.readBeacon(data);
		assertEquals("FO099", result.getCallsign());
		assertNull(result.getTelemetry());
		assertArrayEquals(data, result.getPayload());
	}

	@Test
	public void testPojo() {
		assertThat(FossaSatBeacon.class, allOf(hasValidBeanConstructor(), hasValidGettersAndSetters()));
		assertThat(FossaSatOrbit.class, allOf(hasValidBeanConstructor(), hasValidGettersAndSetters()));
		assertThat(FossaSatTelemetry.class, allOf(hasValidBeanConstructor(), hasValidGettersAndSetters()));
	}

}
