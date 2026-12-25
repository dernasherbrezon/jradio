package ru.r2cloud.jradio.sprite;

import static com.google.code.beanmatchers.BeanMatchers.hasValidBeanConstructor;
import static com.google.code.beanmatchers.BeanMatchers.hasValidGettersAndSetters;
import static org.hamcrest.CoreMatchers.allOf;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.junit.Assert.assertArrayEquals;
import static org.junit.Assert.assertNull;

import org.junit.Test;

import ru.r2cloud.jradio.AssertJson;
import ru.r2cloud.jradio.fec.ViterbiTest;

public class SpriteBeaconTest {

	@Test
	public void testSwStat() throws Exception {
		byte[] data = ViterbiTest.hexStringToByteArray("9882A6A0404040A6A0A492A88A4103F00801DE4D00F532C11E7C0002013400000005012F00001007000100030000312601000200000000000001160000020000000000000000005C0000000000026A3C00026A3D00004CD000004CD10000A3FB0000A3FC0000003E0000003F0002A2E40002A2C10000000008180C5B08F404E1016500C4016A09380802078700C4071501090710070C088F080206E901B6055F00450425002D0000004B000000000000000000000201F702A67641150A550A710ABDDD380F1A0D00000000000021D8F0004FFF7AF83BFB85FFFFFC1EFFFDD237FFFFDC25185593D4E494A7ACFDC5D1A071690F9A1234ABCD1234ABCD00000000000002AAAAAAAAAAE2FE1CD8");
		SpriteBeacon result = new SpriteBeacon();
		result.readBeacon(data);
		AssertJson.assertObjectsEqual("SpriteBeacon.json", result);
	}

	@Test
	public void testUnknownApid() throws Exception {
		byte[] data = ViterbiTest.hexStringToByteArray("9882A6A0404060A6A0A492A88A6103F0000200FF0003DEADBEEF");
		SpriteBeacon result = new SpriteBeacon();
		result.readBeacon(data);
		assertNull(result.getSecondary());
		assertNull(result.getSwStat());
		assertArrayEquals(ViterbiTest.hexStringToByteArray("DEADBEEF"), result.getUnknownPayload());
	}

	@Test
	public void testPojo() {
		assertThat(SpriteBeacon.class, allOf(hasValidBeanConstructor(), hasValidGettersAndSetters()));
		assertThat(SpritePrimaryHeader.class, allOf(hasValidBeanConstructor(), hasValidGettersAndSetters()));
		assertThat(SpriteSwStat.class, allOf(hasValidBeanConstructor(), hasValidGettersAndSetters()));
	}
}
