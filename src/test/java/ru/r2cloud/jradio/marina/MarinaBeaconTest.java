package ru.r2cloud.jradio.marina;

import static com.google.code.beanmatchers.BeanMatchers.hasValidBeanConstructor;
import static com.google.code.beanmatchers.BeanMatchers.hasValidGettersAndSetters;
import static org.hamcrest.CoreMatchers.allOf;
import static org.hamcrest.MatcherAssert.assertThat;

import org.junit.Test;

import ru.r2cloud.jradio.AssertJson;
import ru.r2cloud.jradio.fec.ViterbiTest;

public class MarinaBeaconTest {

	@Test
	public void testUhf() throws Exception {
		assertBeacon("86A240404040609E9A729A82A46103F0552C3933303735362C31343632393138352C31362C302C323737312C323833322C323633312C3134342C444C374E44522C323638312C313332373538392C37312C373600", "MarinaBeaconUhf.json");
	}

	@Test
	public void testVhf() throws Exception {
		assertBeacon("86A240404040609E9A729A82A46103F0562C313038313739392C31343738303231342C342C302C323931342C323932302C323731382C333930342C444C374E44522C33383338322C3330343133312C37332C363500", "MarinaBeaconVhf.json");
	}

	@Test
	public void testMessage() throws Exception {
		assertBeacon("86A240404040609E9A729A82A46103F068747470733A2F2F6769746C61622E636F6D2F73706163656D616E69632D7075626C69632F736174656C6C697465732F6D6172696E612F736D2D68616D2D696D6167652D7265636F6E737472756374", "MarinaBeaconMessage.json");
	}

	@Test
	public void testImg() throws Exception {
		assertBeacon("86A240404040609E9A729A82A46103F0494D472C3236313232332C30303030463846382C342C31392C71504477774A52486D6649386F4A756F414B4B3838766F53435075654C6A62766953546441316A632F52326470495065636C3650365239614C386A65636837747038547155586D4468694C467A7934443179586E4475412B776863767A303935677A68515255564B3067455431553862576879554439414B4F656F354B752F35565A75394B5739775A482B6B5A5545432B467A6A47517545566863706A5674795A46617A784C346651464D3D00000070A14420530A4B00", "MarinaBeaconImg.json");
	}

	@Test
	public void testPojo() {
		assertThat(MarinaBeacon.class, allOf(hasValidBeanConstructor(), hasValidGettersAndSetters()));
		assertThat(Obc.class, allOf(hasValidBeanConstructor(), hasValidGettersAndSetters()));
		assertThat(Psu.class, allOf(hasValidBeanConstructor(), hasValidGettersAndSetters()));
		assertThat(Mgs.class, allOf(hasValidBeanConstructor(), hasValidGettersAndSetters()));
		assertThat(Lod.class, allOf(hasValidBeanConstructor(), hasValidGettersAndSetters()));
		assertThat(Cls.class, allOf(hasValidBeanConstructor(), hasValidGettersAndSetters()));
		assertThat(Img.class, allOf(hasValidBeanConstructor(), hasValidGettersAndSetters()));
		assertThat(Sol.class, allOf(hasValidBeanConstructor(), hasValidGettersAndSetters()));
	}

	private static void assertBeacon(String hex, String expected) throws Exception {
		MarinaBeacon result = new MarinaBeacon();
		result.readBeacon(ViterbiTest.hexStringToByteArray(hex));
		AssertJson.assertObjectsEqual(expected, result);
	}
	
}
