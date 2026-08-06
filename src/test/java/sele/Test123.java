package sele;


import org.testng.annotations.Test;
import org.testng.Assert;


public class Test123 {

	@Test

	public void login() {
		System.out.println("Login Failed");
		Assert.fail();
	}

	@Test(dependsOnMethods = "login")
	public void addEmployee() {
		System.out.println("Employee Added");
	}

	@Test(dependsOnMethods = "addEmployee")
	public void editEmployee() {
		System.out.println("Employee Updated");
	}

	@Test(dependsOnMethods = "editEmployee")
	public void deleteEmployee() {
		System.out.println("Employee Deleted");
	}
}
