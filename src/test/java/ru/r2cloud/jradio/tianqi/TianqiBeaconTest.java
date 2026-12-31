package ru.r2cloud.jradio.tianqi;

import static com.google.code.beanmatchers.BeanMatchers.hasValidBeanConstructor;
import static com.google.code.beanmatchers.BeanMatchers.hasValidGettersAndSetters;
import static org.hamcrest.CoreMatchers.allOf;
import static org.hamcrest.MatcherAssert.assertThat;

import org.junit.Test;

import ru.r2cloud.jradio.AssertJson;
import ru.r2cloud.jradio.fec.ViterbiTest;

public class TianqiBeaconTest {

	@Test
	public void testOrbit() throws Exception {
		TianqiBeacon result = new TianqiBeacon();
		result.readBeacon(ViterbiTest.hexStringToByteArray("EBF04010E637AA10F80410E637A900004ADE07163A5D39FE42335B9C437587224312F8CB438389E11935D0CA23E18CCFEDDBC847A160C4B93516BDB95B356D820E59C679CE6CA95C2895019C6E6EF327CBCBA9EE1D4ED4B90379C143BCD56200C977BA57"));
		AssertJson.assertObjectsEqual("TianqiBeaconOrbit.json", result);
	}

	@Test
	public void testPadded() throws Exception {
		TianqiBeacon result = new TianqiBeacon();
		result.readBeacon(ViterbiTest.hexStringToByteArray("EBF8C010E5EE0C17F80410E5EE0A00004ADB767D3A7CC414424865E4427FDA00432DFCC9439A038B9286F201032BC82970990000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000000"));
		AssertJson.assertObjectsEqual("TianqiBeaconPadded.json", result);
	}

	@Test
	public void testUnknownType() throws Exception {
		TianqiBeacon result = new TianqiBeacon();
		result.readBeacon(ViterbiTest.hexStringToByteArray("F60500AD59169B2408AE84DE9614CE4BE9AB39786811B5DC182EED6E5A45CA773616C8E92D002D1E01CABE4199E1F030194E22AD496E09D25A16B89C2F27FCA83144EFA871E4EF56282B2A95A9AA7FE7E4D133AD38616A56DE882412703C23411D3765B78DD7A0CF62ED694ED629BEA9B791A717CB01DE46E2CF291AAEE9A35EE756F318EEB6709B70BDE7FFA1281341C1B7D3F9E48ABBA8C5B30E19BB44653344144965A608EFC8E2F688C933"));
		AssertJson.assertObjectsEqual("TianqiBeaconUnknownType.json", result);
	}

	@Test
	public void testShort() throws Exception {
		TianqiBeacon result = new TianqiBeacon();
		result.readBeacon(ViterbiTest.hexStringToByteArray("EBA7C0002A8948002A8950002A895419"));
		AssertJson.assertObjectsEqual("TianqiBeaconShort.json", result);
	}

	@Test
	public void testPojo() {
		assertThat(TianqiBeacon.class, allOf(hasValidBeanConstructor(), hasValidGettersAndSetters()));
		assertThat(TianqiOrbit.class, allOf(hasValidBeanConstructor(), hasValidGettersAndSetters()));
	}

}
