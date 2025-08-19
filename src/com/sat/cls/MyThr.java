package com.sat.cls;

public class MyThr extends Thread {
	@Override
	public void run() {
		for (int i = 1; i <100; i++) {
			System.out.println("Sqrt("+i+")="+Math.sqrt(i));
		}
	}
}
