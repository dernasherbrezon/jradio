package ru.r2cloud.jradio.foresail1p;

import static com.google.code.beanmatchers.BeanMatchers.hasValidBeanConstructor;
import static com.google.code.beanmatchers.BeanMatchers.hasValidGettersAndSetters;
import static org.hamcrest.CoreMatchers.allOf;
import static org.hamcrest.MatcherAssert.assertThat;

import org.junit.Test;

import ru.r2cloud.jradio.AssertJson;
import ru.r2cloud.jradio.fec.ViterbiTest;

public class Foresail1pBeaconTest {

	@Test
	public void testObcHousekeeping() throws Exception {
		assertBeacon("Foresail1pBeacon-obc.json", "664F483246315309F54E054400FA00F70B340B34002D1003026B34DD2900020E000124A80701001A001C03DDE32BB00500920081FF060000000000EF4CEF2C4B4F4B2FEF6CE97C");
	}

	@Test
	public void testEpsHousekeeping() throws Exception {
		assertBeacon("Foresail1pBeacon-eps.json",
				"664F483246315309F721054400FA00F40B340B3400751003036B34F86DC11B6400040479E0000003005A000B00F000372C57047900A94311010605581F8F0F750E830E5A0E2C006A0097008400CEFFA8FFA8FFABFF48FF7BFD50FF00000000180000000000550030003000000000001800000000005300300030000000000018000000000058009F03300012FB5001");
	}

	@Test
	public void testUhfHousekeeping() throws Exception {
		assertBeacon("Foresail1pBeacon-uhf.json", "664F483246315309F724054400FA00040B340B34003F1003046B34F8A9DF780200AB0003010000000001532F0000000000000000000000000000AD65B165000101FA000000FA0000004100380077FFD8FF00000000A22A457E");
	}

	@Test
	public void testAdcsHousekeeping() throws Exception {
		assertBeacon("Foresail1pBeacon-adcs.json", "664F483246315309F723054400FA008E0B340B3400561003056B34F8A9000185DC6F478D90FF442C5D9D450DE3834507CC0FBFFBF997C04581BD40800008800C000000000000000000000000000000000000F40109006400090060095208C0010C000800250000000000000061B4B54C");
	}

	@Test
	public void testRepeater() throws Exception {
		assertBeacon("Foresail1pBeacon-repeater.json", "664F483246315313066C054400FA009A8298984040406088986E9C88A4609E90648C62A6F703F02D2E2D2E202D2D2E2D4CFD1C237508");
	}

	@Test
	public void testEvent() throws Exception {
		assertBeacon("Foresail1pBeacon-event.json", "664F483246315308ACE9054400FA00AA0B340B34000D1004036B34DCB207E2960000001D4DB6D1");
	}

	@Test
	public void testPojo() {
		assertThat(Foresail1pBeacon.class, allOf(hasValidBeanConstructor(), hasValidGettersAndSetters()));
		assertThat(SkylinkFrame.class, allOf(hasValidBeanConstructor(), hasValidGettersAndSetters()));
		assertThat(SkylinkHeader.class, allOf(hasValidBeanConstructor(), hasValidGettersAndSetters()));
		assertThat(PusHeader.class, allOf(hasValidBeanConstructor(), hasValidGettersAndSetters()));
		assertThat(ObcHousekeeping.class, allOf(hasValidBeanConstructor(), hasValidGettersAndSetters()));
		assertThat(EpsHousekeeping.class, allOf(hasValidBeanConstructor(), hasValidGettersAndSetters()));
		assertThat(UhfHousekeeping.class, allOf(hasValidBeanConstructor(), hasValidGettersAndSetters()));
		assertThat(AdcsHousekeeping.class, allOf(hasValidBeanConstructor(), hasValidGettersAndSetters()));
		assertThat(CompressedQuaternion.class, allOf(hasValidBeanConstructor(), hasValidGettersAndSetters()));
		assertThat(Event.class, allOf(hasValidBeanConstructor(), hasValidGettersAndSetters()));
		assertThat(RepeaterFrame.class, allOf(hasValidBeanConstructor(), hasValidGettersAndSetters()));
	}

	private static void assertBeacon(String expected, String hex) throws Exception {
		AssertJson.assertObjectsEqual(expected, parse(hex));
	}

	private static Foresail1pBeacon parse(String hex) throws Exception {
		Foresail1pBeacon result = new Foresail1pBeacon();
		result.readBeacon(ViterbiTest.hexStringToByteArray(hex));
		return result;
	}

}
