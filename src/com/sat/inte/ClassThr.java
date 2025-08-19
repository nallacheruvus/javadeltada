package com.sat.inte;

public class ClassThr implements Runnable {

	@Override
	public void run() {
		for (int i = 1; i <100; i++) {
			System.out.println("Log("+i+")="+Math.log(i));
		}
	}

}
