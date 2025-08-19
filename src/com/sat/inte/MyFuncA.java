package com.sat.inte;

@FunctionalInterface
public interface MyFuncA {
	public void prnRoot(int a);
	default String retUp(String j) {
		return j.toUpperCase();
	}
}
