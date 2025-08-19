package com.sat.cls;

import com.sat.inte.MyFuncA;
import com.sat.inte.MyFuncB;

public class MyImplA implements MyFuncA,MyFuncB {
	@Override
	public void prnRoot(int a) {
		System.out.println(Math.sqrt(a));
	}

	@Override
	public String retFirstStriUp(String j) {
		String a=j.substring(0,1).toUpperCase()+j.substring(1, j.length()).toLowerCase();
		return a;
	}
}
