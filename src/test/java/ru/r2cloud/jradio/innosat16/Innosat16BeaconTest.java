package ru.r2cloud.jradio.innosat16;

import static com.google.code.beanmatchers.BeanMatchers.hasValidBeanConstructor;
import static com.google.code.beanmatchers.BeanMatchers.hasValidGettersAndSetters;
import static org.hamcrest.CoreMatchers.allOf;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.junit.Assert.assertArrayEquals;

import org.junit.Test;

import ru.r2cloud.jradio.AssertJson;
import ru.r2cloud.jradio.fec.ViterbiTest;

public class Innosat16BeaconTest {

	@Test
	public void testTelemetry() throws Exception {
		byte[] data = ViterbiTest.hexStringToByteArray("848A82869E9C60A4A67264A66EE103F0010201039702BE301F5058F6063A89D500025C03C502BB301F7F7F7F7F3A899600000000000000000B1E302503F87F00004C010014000000");
		Innosat16Beacon result = new Innosat16Beacon();
		result.readBeacon(data);
		AssertJson.assertObjectsEqual("Innosat16Beacon-telemetry.json", result);
	}

	@Test
	public void testGnss1() throws Exception {
		byte[] data = ViterbiTest.hexStringToByteArray("11984635BD4266C92CCAA2010000724746CA515950495C66B64A33D6B1C5DB3B5F457C2D61C5D929E4BE733C4DBFF5D5B73E7DA930BEE592F7B5457CBB3BB2E0AE3A030000000000");
		Innosat16Beacon result = new Innosat16Beacon();
		result.readBeacon(data);
		AssertJson.assertObjectsEqual("Innosat16Beacon-gnss1.json", result);
	}

	@Test
	public void testUnknown() throws Exception {
		byte[] data = ViterbiTest.hexStringToByteArray("11982D29BD52960000228008812300158A0302000810161011108D427C003A89FF0F7F7F7F7F7F7F7F7F7F7F7F7F7F00000000000000000000000000000000000000000000000000");
		Innosat16Beacon result = new Innosat16Beacon();
		result.readBeacon(data);
		AssertJson.assertObjectsEqual("Innosat16Beacon-unknown.json", result);
	}

	@Test
	public void testUnknownCommand() throws Exception {
		byte[] data = { 2, 1, 64, 7, 17, 17, 1, 2, 3 };
		Innosat16Beacon beacon = new Innosat16Beacon();
		beacon.readBeacon(data);
		assertArrayEquals(new byte[] { 1, 2, 3 }, beacon.getPayload());
	}

	@Test
	public void testPojo() {
		assertThat(Innosat16Beacon.class, allOf(hasValidBeanConstructor(), hasValidGettersAndSetters()));
		assertThat(Innosat16Telemetry.class, allOf(hasValidBeanConstructor(), hasValidGettersAndSetters()));
		assertThat(Innosat16DataHeader.class, allOf(hasValidBeanConstructor(), hasValidGettersAndSetters()));
		assertThat(Innosat16Gnss1.class, allOf(hasValidBeanConstructor(), hasValidGettersAndSetters()));
		assertThat(Innosat16Gnss2.class, allOf(hasValidBeanConstructor(), hasValidGettersAndSetters()));
	}

}
