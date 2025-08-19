package com.sat.cls;

import com.sat.inte.MyFuncA;
import com.sat.inte.MyFuncB;

public class MnClsA implements MyFuncA,MyFuncB {
	public static void main(String[] args) {
		MyImplA a=new MyImplA();//original
		a.prnRoot(21);
		MyFuncA aa=new MyFuncA() {//Anonymous
			@Override
			public void prnRoot(int a) {
				System.out.println(Math.sqrt(a));
			}
		};
		aa.prnRoot(21);
		System.out.println(aa.retUp("satish"));
		System.out.println(a.retUp("satish"));
		MnClsA aaa=new MnClsA();
		aaa.prnRoot(21);
		System.out.println(aaa.retUp("satish"));
		var ab=a.retFirstStriUp("sATISH N");
		System.out.println(ab);
		MyFuncB funcb=new MyFuncB() {
			@Override
			public String retFirstStriUp(String j) {
				return j.substring(0, 1).toUpperCase()+j.substring(1, j.length()).toLowerCase();
			}
		};
		System.out.println(funcb.retFirstStriUp("sATISH N"));
		System.out.println(aaa.retFirstStriUp("sATISH N"));
	}

	@Override
	public void prnRoot(int a) {
		System.out.println(Math.sqrt(a));
	}

	@Override
	public String retFirstStriUp(String j) {
		return j.substring(0, 1).toUpperCase()+j.substring(1, j.length()).toLowerCase();
	}
}
