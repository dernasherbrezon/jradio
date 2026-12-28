package ru.r2cloud.jradio.cp16;

import static com.google.code.beanmatchers.BeanMatchers.hasValidBeanConstructor;
import static com.google.code.beanmatchers.BeanMatchers.hasValidGettersAndSetters;
import static org.hamcrest.CoreMatchers.allOf;
import static org.hamcrest.MatcherAssert.assertThat;

import org.junit.Test;

import ru.r2cloud.jradio.AssertJson;
import ru.r2cloud.jradio.fec.ViterbiTest;

public class Cp16BeaconTest {

	@Test
	public void testUHFStatistics() throws Exception {
		byte[] data = ViterbiTest.hexStringToByteArray(
				"9C6C86A040400296966C9092A80D03CC450000DF000040000111848681419345E0000001C350000200CB336201C1C1C34F859268076D000000001CFF81006A00A38802880265FFFF1CFF80FF0000AF1CFF1CFF1CFFCB000000E61D0000002200008216000997E5001E263E085D000009B40000002C00008DC0000EB800000425F000041B68003994800026676B5CC3000000BE00170006000303844CA5427E00000000001C00000000000000034E36435020203100000000000000000000000000000000000000000000000000000000003800000000000000FFFF0000000000000000FF02FD0705FEE0F7FA000001");
		Cp16Beacon result = new Cp16Beacon();
		result.readBeacon(data);
		AssertJson.assertObjectsEqual("Cp16Beacon.json", result);
	}

	@Test
	public void testPojo() {
		assertThat(Cp16Beacon.class, allOf(hasValidBeanConstructor(), hasValidGettersAndSetters()));
		assertThat(Temperature.class, allOf(hasValidBeanConstructor(), hasValidGettersAndSetters()));
		assertThat(Power.class, allOf(hasValidBeanConstructor(), hasValidGettersAndSetters()));
		assertThat(SidePanel.class, allOf(hasValidBeanConstructor(), hasValidGettersAndSetters()));
		assertThat(FlightSoftwareTelemetry.class, allOf(hasValidBeanConstructor(), hasValidGettersAndSetters()));
		assertThat(CallsignValue.class, allOf(hasValidBeanConstructor(), hasValidGettersAndSetters()));
		assertThat(CommsParameters.class, allOf(hasValidBeanConstructor(), hasValidGettersAndSetters()));
		assertThat(Carp.class, allOf(hasValidBeanConstructor(), hasValidGettersAndSetters()));
		assertThat(Owl.class, allOf(hasValidBeanConstructor(), hasValidGettersAndSetters()));
		assertThat(ImuData.class, allOf(hasValidBeanConstructor(), hasValidGettersAndSetters()));
		assertThat(Camera.class, allOf(hasValidBeanConstructor(), hasValidGettersAndSetters()));
	}

}
