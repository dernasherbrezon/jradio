package ru.r2cloud.jradio.cosmo;

import static com.google.code.beanmatchers.BeanMatchers.hasValidBeanConstructor;
import static com.google.code.beanmatchers.BeanMatchers.hasValidGettersAndSetters;
import static org.hamcrest.CoreMatchers.allOf;
import static org.hamcrest.MatcherAssert.assertThat;

import org.junit.Test;

import ru.r2cloud.jradio.AssertJson;
import ru.r2cloud.jradio.fec.ViterbiTest;

public class CosmoBeaconTest {

	@Test
	public void testSuccess() throws Exception {
		byte[] data = ViterbiTest.hexStringToByteArray(
				"9882A6A0404040869EA69A9E404103F0081CC05900F932C57874006B00000000000000000044C05A000100AF0030E39B00001873000146E3FFFC416B0000632CFFFF9F46FFFF9F4603EE8E4AEDE4872D08C28C6C0D8B00140D777C4500128050BA006A000C00F60F9707F50CA37717430100FFFFF0FF0000CC00000000510000000000000001050B00000000000064E4000064E50005CD640005CD6500047B400004793B005106D206D30BBA0BC5009D0ADE07E1012108DB00B109AE06FE0213055F009B038D003B0003004F0CD000CD035B019B0001004D0AEA0CEF0513FF3207E00448F0E1FB5E10FD0000002C0002010002010E000000020000002B02AAAA00AAAAAA02F775000000000068561F3F");
		CosmoBeacon result = new CosmoBeacon();
		result.readBeacon(data);
		AssertJson.assertObjectsEqual("CosmoBeaconTelemetry.json", result);
	}

	@Test
	public void testUnknown() throws Exception {
		byte[] data = ViterbiTest.hexStringToByteArray("9882A6A0404040869EA69A9E404103F00821C056002D32C57872028BD118B33D000000000001000000001D5B0001520700000000464E3F20002F04000000119B1B925B05");
		CosmoBeacon result = new CosmoBeacon();
		result.readBeacon(data);
		AssertJson.assertObjectsEqual("CosmoBeaconUnknown.json", result);
	}

	@Test
	public void testPojo() {
		assertThat(CosmoBeacon.class, allOf(hasValidBeanConstructor(), hasValidGettersAndSetters()));
		assertThat(CosmoTelemetry.class, allOf(hasValidBeanConstructor(), hasValidGettersAndSetters()));
	}

}
