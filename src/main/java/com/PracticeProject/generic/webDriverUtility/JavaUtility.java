package com.PracticeProject.generic.webDriverUtility;

import java.util.Random;

public class JavaUtility {

	public int generateRandomNum() {
		Random random=new Random();
		int randomInt=random.nextInt(1000);
		return randomInt;
	}
}
