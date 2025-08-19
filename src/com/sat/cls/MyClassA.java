package com.sat.cls;

import com.sat.inte.InterA;
import com.sat.inte.InterB;
import com.sat.inte.InterC;

public class MyClassA implements InterA, InterC {
	@Override
	public String retRev(String j) {
		return new StringBuffer(j).reverse().toString();
	}
}
