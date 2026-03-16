package apps;
import org.testng.Assert;
import org.testng.annotations.Test;
public class loginTest {
	@Test
	public void testValidLogin() {
		Assert.assertEquals(
			apps.validate("admin","admin123"),
			"Login Successful"
		);
	}
	@Test
	public void testWrongPassword() {
		Assert.assertEquals(
			apps.validate("admin","wrongpass"), 
			"Login Failed"
		);
	}
	@Test
	public void testWrongUsername() {
		Assert.assertEquals(
			apps.validate("wronguser","admin123"),
			"Login Failed"
		);
	}
}
