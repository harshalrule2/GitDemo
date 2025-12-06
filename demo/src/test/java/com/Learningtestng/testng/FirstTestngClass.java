package com.Learningtestng.testng;

import org.testng.Reporter;
import org.testng.annotations.Test;

public class FirstTestngClass {

	@Test(dependsOnMethods = "register")
	public void login() {
		Reporter.log("login executed sucessfully", true);
	}

	@Test(description = "verify the user is able to register or not")
	public void register() {
		Reporter.log("register executed sucessfully", true);
	}

	@Test(enabled = false)
	public void addToCart() {
		Reporter.log("add to cart executed sucessfully", true);
	}

}
