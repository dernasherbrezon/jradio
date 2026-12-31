package ru.r2cloud.jradio.fossasat;

import static com.google.code.beanmatchers.BeanMatchers.hasValidBeanConstructor;
import static com.google.code.beanmatchers.BeanMatchers.hasValidGettersAndSetters;
import static org.hamcrest.CoreMatchers.allOf;
import static org.hamcrest.MatcherAssert.assertThat;

import org.junit.Test;

import ru.r2cloud.jradio.AssertJson;
import ru.r2cloud.jradio.fec.ViterbiTest;

public class FossaSat2e21BeaconTest {

	@Test
	public void testTelemetry() throws Exception {
		FossaSat2e21Beacon result = new FossaSat2e21Beacon();
		result.readBeacon(ViterbiTest.hexStringToByteArray("464F303231016924346BFF6724346B0000000000000000000000000000000804020694"));
		AssertJson.assertObjectsEqual("FossaSat2e21BeaconTelemetry.json", result);
	}

	@Test
	public void testInvalidGpsTime() throws Exception {
		FossaSat2e21Beacon result = new FossaSat2e21Beacon();
		result.readBeacon(ViterbiTest.hexStringToByteArray("464F30323101E323346BFFF050736D0000000000000000000000000000000804020692"));
		AssertJson.assertObjectsEqual("FossaSat2e21BeaconInvalidGpsTime.json", result);
	}

	@Test
	public void testInvalidPosition() throws Exception {
		FossaSat2e21Beacon result = new FossaSat2e21Beacon();
		result.readBeacon(ViterbiTest.hexStringToByteArray("464F303231011729346BFF1729346BE70300836BF6486CBD600180D399F80200000598"));
		AssertJson.assertObjectsEqual("FossaSat2e21BeaconInvalidPosition.json", result);
	}

	@Test
	public void test2e26() throws Exception {
		FossaSat2e21Beacon result = new FossaSat2e21Beacon();
		result.readBeacon(ViterbiTest.hexStringToByteArray("464F303236017B39346BFF3151736D0000010000000000000000000000001819161418"));
		AssertJson.assertObjectsEqual("FossaSat2e21Beacon2e26.json", result);
	}

	@Test
	public void testPojo() {
		assertThat(FossaSat2e21Beacon.class, allOf(hasValidBeanConstructor(), hasValidGettersAndSetters()));
		assertThat(FossaSat2e21Telemetry.class, allOf(hasValidBeanConstructor(), hasValidGettersAndSetters()));
	}
}
