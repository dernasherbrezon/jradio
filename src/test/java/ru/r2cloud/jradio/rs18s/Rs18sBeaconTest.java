package ru.r2cloud.jradio.rs18s;

import static com.google.code.beanmatchers.BeanMatchers.hasValidBeanConstructor;
import static com.google.code.beanmatchers.BeanMatchers.hasValidGettersAndSetters;
import static org.hamcrest.CoreMatchers.allOf;
import static org.hamcrest.MatcherAssert.assertThat;

import java.io.IOException;

import org.junit.Test;

import ru.r2cloud.jradio.AssertJson;
import ru.r2cloud.jradio.fec.ViterbiTest;
import ru.r2cloud.jradio.fec.ccsds.UncorrectableException;

public class Rs18sBeaconTest {

	@Test
	public void testGeneralTelemetry() throws Exception {
		assertBeacon("Rs18sSupervisorBeacon.json",
				"A460A2848E4060A4A66270A6406300F01C1C1C0001004000CDEE336BC5A6336B9400008080A818030071E41900CBEE336BC00300000000230024002F8796BECF72F6BC2EF55F3E19F07546A75B8FC66BFDF8C603000000001D1C1C0001003C00CDEE336BF6A6336B3400000000000000000000000000000000280000000000200021002304000000000900992B366B021F0167010100BB00CCEE336B");
	}

	@Test
	public void testPower() throws Exception {
		assertBeacon("Rs18sUhfAndPower.json", "A460A2848E4060A4A66270A6406300F046420200010019000804FF6F210E001EB8EE336B387D0100600900002700EC1E0021DE040001002E00D3135E13A3138401280134000B010800240000001100A2002B004400510030B00400BC1E59E9010069C5965AF004");
	}

	@Test
	public void testSpectrometer() throws Exception {
		assertBeacon("Rs18sSpectrometer.json",
				"A460A2848E4060A4A66270A6406300F033101C0001009500005E3A000000000000000005000000000000000000000000000000000000000000000000E5FFE5FFE7FFECFF0000F364D70000000000000000000000000034312E030E04F501F20AE82E000000000000010000000000000000000000000000000000000000000000020000000000000000000000000000000000000000000000000000000000000000000000189301000800000000");
	}

	@Test
	public void testAttitude() throws Exception {
		assertBeacon("Rs18sAttitude.json", "A460A2848E4060A4A66270A6406300F076081C0001004A00A3EE336B1F260007860010A887C4F4DBBDC5227E3B454136D6BFF62744C04FC9D8C0F649893EB5CCE43DEAF0F5BEE7DB533F85E9A9168316120340F780F54AFFD4FFC1006C0D6E009D07");
	}

	@Test
	public void testUnknown() throws Exception {
		assertBeacon("Rs18sUnknown.json", "A460A2848E4060A4A66270A6406300F018010200010002005942");
	}

	@Test
	public void testPojo() {
		assertThat(AltSupervisorBeacon.class, allOf(hasValidBeanConstructor(), hasValidGettersAndSetters()));
		assertThat(Attitude.class, allOf(hasValidBeanConstructor(), hasValidGettersAndSetters()));
		assertThat(ChatKey.class, allOf(hasValidBeanConstructor(), hasValidGettersAndSetters()));
		assertThat(ChatMessage.class, allOf(hasValidBeanConstructor(), hasValidGettersAndSetters()));
		assertThat(ChatReplayEnd.class, allOf(hasValidBeanConstructor(), hasValidGettersAndSetters()));
		assertThat(ChatStored.class, allOf(hasValidBeanConstructor(), hasValidGettersAndSetters()));
		assertThat(DigitalMessage.class, allOf(hasValidBeanConstructor(), hasValidGettersAndSetters()));
		assertThat(Echo.class, allOf(hasValidBeanConstructor(), hasValidGettersAndSetters()));
		assertThat(GeneralTelemetry.class, allOf(hasValidBeanConstructor(), hasValidGettersAndSetters()));
		assertThat(MainSupervisorBeacon.class, allOf(hasValidBeanConstructor(), hasValidGettersAndSetters()));
		assertThat(PacketHeader.class, allOf(hasValidBeanConstructor(), hasValidGettersAndSetters()));
		assertThat(PowerTelemetry.class, allOf(hasValidBeanConstructor(), hasValidGettersAndSetters()));
		assertThat(PowerTelemetry5ch.class, allOf(hasValidBeanConstructor(), hasValidGettersAndSetters()));
		assertThat(PowerTelemetry6u.class, allOf(hasValidBeanConstructor(), hasValidGettersAndSetters()));
		assertThat(ExtendedPowerTelemetry.class, allOf(hasValidBeanConstructor(), hasValidGettersAndSetters()));
		assertThat(UhfTelemetry.class, allOf(hasValidBeanConstructor(), hasValidGettersAndSetters()));
		assertThat(Rs18sBeacon.class, allOf(hasValidBeanConstructor(), hasValidGettersAndSetters()));
		assertThat(SpectrometerBeacon.class, allOf(hasValidBeanConstructor(), hasValidGettersAndSetters()));
		assertThat(SupervisorHeader.class, allOf(hasValidBeanConstructor(), hasValidGettersAndSetters()));
		assertThat(UhfBeacon.class, allOf(hasValidBeanConstructor(), hasValidGettersAndSetters()));
	}

	private static void assertBeacon(String expected, String hex) throws IOException, UncorrectableException {
		Rs18sBeacon result = new Rs18sBeacon();
		result.readBeacon(ViterbiTest.hexStringToByteArray(hex));
		AssertJson.assertObjectsEqual(expected, result);
	}
}
