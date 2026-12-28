package ru.r2cloud.jradio.kostka;

import static com.google.code.beanmatchers.BeanMatchers.hasValidBeanConstructor;
import static com.google.code.beanmatchers.BeanMatchers.hasValidGettersAndSetters;
import static org.hamcrest.CoreMatchers.allOf;
import static org.hamcrest.MatcherAssert.assertThat;

import java.io.EOFException;
import java.io.IOException;

import org.junit.Test;

import ru.r2cloud.jradio.AssertJson;
import ru.r2cloud.jradio.fec.ViterbiTest;
import ru.r2cloud.jradio.fec.ccsds.UncorrectableException;

public class KostkaBeaconTest {

	@Test
	public void testObc() throws Exception {
		byte[] data = ViterbiTest.hexStringToByteArray("86A240404040609E966096A6A86103F04F42432C3235352C302C312C3939373434362C31343831303035312C313739383435353634362C302C313336392C3131362C38");
		KostkaBeacon result = new KostkaBeacon();
		result.readBeacon(data);
		AssertJson.assertObjectsEqual("KostkaBeaconObc.json", result);
	}

	@Test
	public void testMrgLegacy() throws Exception {
		byte[] data = ViterbiTest.hexStringToByteArray("86A240404040609E966096A6A86103F0552C323239373033392C31353034363938332C342C302C313833392C313832332C313733372C33312C4956335A58462C31353937382C313634373131392C39332C31313400");
		KostkaBeacon result = new KostkaBeacon();
		result.readBeacon(data);
		AssertJson.assertObjectsEqual("KostkaBeaconMrgLegacy.json", result);
	}

	@Test
	public void testSol() throws Exception {
		byte[] data = ViterbiTest.hexStringToByteArray("86A240404040609E966096A6A86103F0534F4C2C3532352C2D32353530302C323235302C313139342C333034342C2D32383730362C2D32313037352C2D31303031332C3137393332352C323732333831");
		KostkaBeacon result = new KostkaBeacon();
		result.readBeacon(data);
		AssertJson.assertObjectsEqual("KostkaBeaconSol.json", result);
	}

	@Test
	public void testEps() throws Exception {
		byte[] data = ViterbiTest.hexStringToByteArray("86A240404040609E966096A6A86103F04550532C333635393534332C31343936323336382C322C33363836342C33363139352C3432302C31363733342C3232382C302C302C38322C302C31352C302C38342C333339333431");
		KostkaBeacon result = new KostkaBeacon();
		result.readBeacon(data);
		AssertJson.assertObjectsEqual("KostkaBeaconEps.json", result);
	}

	@Test
	public void testAtr() throws Exception {
		byte[] data = ViterbiTest.hexStringToByteArray("86A240404040609E966096A6A86103F04154522C302C302C302C302C302C302C30");
		KostkaBeacon result = new KostkaBeacon();
		result.readBeacon(data);
		AssertJson.assertObjectsEqual("KostkaBeaconAtr.json", result);
	}

	@Test
	public void testImu() throws Exception {
		byte[] data = ViterbiTest.hexStringToByteArray("86A240404040609E966096A6A86103F0494D552C302C302C302C302C302C302C302C302C302C30");
		KostkaBeacon result = new KostkaBeacon();
		result.readBeacon(data);
		AssertJson.assertObjectsEqual("KostkaBeaconImu.json", result);
	}

	@Test(expected = UncorrectableException.class)
	public void testInvalidNumber() throws Exception {
		read("86A240404040609E966096A6A86103F04154522C612C323030302C332C2D39302C31352C323135302C30");
	}

	@Test(expected = UncorrectableException.class)
	public void testInvalidFieldCount() throws Exception {
		read("86A240404040609E966096A6A86103F04F42432C312C32");
	}

	@Test(expected = EOFException.class)
	public void testTruncatedHeader() throws Exception {
		read("86A240404040609E9660");
	}

	@Test
	public void testPojo() {
		assertThat(KostkaBeacon.class, allOf(hasValidBeanConstructor(), hasValidGettersAndSetters()));
		assertThat(Obc.class, allOf(hasValidBeanConstructor(), hasValidGettersAndSetters()));
		assertThat(Mrg.class, allOf(hasValidBeanConstructor(), hasValidGettersAndSetters()));
		assertThat(Sol.class, allOf(hasValidBeanConstructor(), hasValidGettersAndSetters()));
		assertThat(Eps.class, allOf(hasValidBeanConstructor(), hasValidGettersAndSetters()));
		assertThat(Atr.class, allOf(hasValidBeanConstructor(), hasValidGettersAndSetters()));
		assertThat(Imu.class, allOf(hasValidBeanConstructor(), hasValidGettersAndSetters()));
	}

	private static KostkaBeacon read(String hex) throws IOException, UncorrectableException {
		KostkaBeacon result = new KostkaBeacon();
		result.readBeacon(ViterbiTest.hexStringToByteArray(hex));
		return result;
	}

}
