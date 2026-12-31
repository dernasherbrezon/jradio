package ru.r2cloud.jradio.fossasat;

import static com.google.code.beanmatchers.BeanMatchers.hasValidBeanConstructor;
import static com.google.code.beanmatchers.BeanMatchers.hasValidGettersAndSetters;
import static org.hamcrest.CoreMatchers.allOf;
import static org.hamcrest.MatcherAssert.assertThat;

import org.junit.Test;

import ru.r2cloud.jradio.AssertJson;
import ru.r2cloud.jradio.fec.ViterbiTest;

public class FossaSatBeaconTest {

	@Test
	public void testTelemetry() throws Exception {
		FossaSatBeacon result = new FossaSatBeacon();
		result.readBeacon(ViterbiTest.hexStringToByteArray("464F30323701393A346BFF373A346BDE03016F4FD5E764769A1EA8E4BCF10A0A080C147B41FF0B0B7CAFF8F2EAA404"));
		AssertJson.assertObjectsEqual("FossaSatBeaconTelemetry.json", result);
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
	public void testPojo() {
		assertThat(FossaSatBeacon.class, allOf(hasValidBeanConstructor(), hasValidGettersAndSetters()));
		assertThat(FossaSatOrbit.class, allOf(hasValidBeanConstructor(), hasValidGettersAndSetters()));
		assertThat(FossaSatTelemetry.class, allOf(hasValidBeanConstructor(), hasValidGettersAndSetters()));
	}

}
