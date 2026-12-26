package ru.r2cloud.jradio.suchai4;

import static com.google.code.beanmatchers.BeanMatchers.hasValidBeanConstructor;
import static com.google.code.beanmatchers.BeanMatchers.hasValidGettersAndSetters;
import static org.hamcrest.CoreMatchers.allOf;
import static org.hamcrest.MatcherAssert.assertThat;

import org.junit.Test;

import ru.r2cloud.jradio.AssertJson;
import ru.r2cloud.jradio.fec.ViterbiTest;

public class Suchai4BeaconTest {

	@Test
	public void testTelemetry() throws Exception {
		byte[] data = ViterbiTest.hexStringToByteArray(
				"83E53D010000690100000001000000006B01B1746B01B1740000000400000F3700000016000000F30029C3D2000737A900000000000000006A25ACD50000000000000000000000001A0FE7D000000003000012C000000078000020470000000000000068417400000000005A000000020000000000000000000000000000000000000003FFFFFFFF00001A2C0003F48000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000043D05920D2548CE8");
		Suchai4Beacon result = new Suchai4Beacon();
		result.readBeacon(data);
		AssertJson.assertObjectsEqual("Suchai4BeaconTelemetry.json", result);
	}

	@Test
	public void testPojo() {
		assertThat(Suchai4Beacon.class, allOf(hasValidBeanConstructor(), hasValidGettersAndSetters()));
		assertThat(TemperatureData.class, allOf(hasValidBeanConstructor(), hasValidGettersAndSetters()));
		assertThat(AdsData.class, allOf(hasValidBeanConstructor(), hasValidGettersAndSetters()));
		assertThat(EpsData.class, allOf(hasValidBeanConstructor(), hasValidGettersAndSetters()));
		assertThat(StatusData.class, allOf(hasValidBeanConstructor(), hasValidGettersAndSetters()));
		assertThat(StringData.class, allOf(hasValidBeanConstructor(), hasValidGettersAndSetters()));
		assertThat(OpModeLog.class, allOf(hasValidBeanConstructor(), hasValidGettersAndSetters()));
	}

}
