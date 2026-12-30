package ru.r2cloud.jradio.spirone;

import static com.google.code.beanmatchers.BeanMatchers.hasValidBeanConstructor;
import static com.google.code.beanmatchers.BeanMatchers.hasValidGettersAndSetters;
import static org.hamcrest.CoreMatchers.allOf;
import static org.hamcrest.MatcherAssert.assertThat;

import java.util.Date;
import java.util.Random;

import org.junit.BeforeClass;
import org.junit.Test;

import com.google.code.beanmatchers.BeanMatchers;

import ru.r2cloud.jradio.AssertJson;
import ru.r2cloud.jradio.fec.ViterbiTest;

public class SpironeBeaconTest {

	@BeforeClass
	public static void init() {
		BeanMatchers.registerValueGenerator(() -> new Date(new Random().nextInt()), Date.class);
	}

	@Test
	public void testSimple() throws Exception {
		byte[] data = ViterbiTest.hexStringToByteArray("6C96608CB000606C96608CB0006103F042A2BA005350493E021A0C1A162F0800000000000000000000000000BF80000000000000000000000320653C524F4E4500");
		SpironeBeacon result = new SpironeBeacon();
		result.readBeacon(data);
		AssertJson.assertObjectsEqual("SpironeBeacon-simple.json", result);
	}

	@Test
	public void testFull() throws Exception {
		byte[] data = ViterbiTest.hexStringToByteArray(
				"6C96608CB000606C96608CB0006103F042A2A9005350493E021A0C1A162E1C00000000000000000000000000BF8000000000000000000000042065009603003F008A00040000000000000A7B080E08AA009C00DD01D73F80000000000000000000000000000000000000000000000000000000000000000000000000000043107A5FC217205AC04E2762010100005CF300000000001515131512120A0B15150F380011C0B72508FD8C313C524F4E4500");
		SpironeBeacon result = new SpironeBeacon();
		result.readBeacon(data);
		AssertJson.assertObjectsEqual("SpironeBeacon-full.json", result);
	}

	@Test
	public void testPojo() {
		assertThat(SpironeBeacon.class, allOf(hasValidBeanConstructor(), hasValidGettersAndSetters()));
		assertThat(SimpleBeacon.class, allOf(hasValidBeanConstructor(), hasValidGettersAndSetters()));
		assertThat(FullBeacon.class, allOf(hasValidBeanConstructor(), hasValidGettersAndSetters()));
	}

}
