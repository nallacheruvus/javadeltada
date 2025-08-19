package com.sat.cls;

import com.sat.inte.MyBasCls;
import com.sat.inte.MyFunC;
import com.sat.inte.MyFunD;
import com.sat.inte.MyFuncB;

@FunctionalInterface
interface IFaceD{
	void prnMe(String name);
}

public class MnClsB {

	public static void main(String[] args) {
		IFaceD dd=(n)->System.out.println("Hello There Mr./Ms. "+n.toUpperCase());
		dd.prnMe("Satish");
		IFaceD fd=new IFaceD() {
			
			@Override
			public void prnMe(String name) {
				System.out.println("Hello There Mr./Ms. "+name.toUpperCase());
			}
		};
		fd.prnMe("Satish");
	}

	private static void methWithAnon() {
		MyBasCls cls=new MyBasCls() {
			@Override
			public void prnRootTwo() {
				System.out.println(Math.sqrt(2));
			}
		};
		cls.setName("Satish");
		cls.setEmail("sat@yahoo.com");
		cls.prnRootTwo();
	}

	private static void methRegAbs() {
		MyChdCls cls=new MyChdCls();
		cls.prnRootTwo();
	}

	private static void withLambdaFun() {
		MyFunD fund=()->{
			String j="";
			int k=1;
			while(k<=100) {
				j+="Log("+k+")="+Math.log(k)+";";
				k++;
			}
			return j;
		};
		System.out.println(fund.retLogNos());
	}

	private static void withoutLambdaFun() {
		MyFunD dd=new MyFunD() {
			String j="";
			@Override
			public String retLogNos() {
				for (int i = 1; i <= 100; i++) {
					j+="Log("+i+")="+Math.log(i)+";";
				}
				return j;
			}
		};
		System.out.println(dd.retLogNos());
	}

	private static void withLambdaB() {
		MyFunC func=(a,b)->Math.hypot(a, b);
		MyFunC fund=(a,b)->{
			var a1=Math.pow(a, 2);
			var a2=Math.pow(b, 2);
			var a3=Math.sqrt(a1+a2);
			return a3;
		};
		MyFunC fune=(a,b)->{
			var a1=a*a;
			var a2=b*b;
			var a3=Math.sqrt(a1+a2);
			return a3;
		};
		MyFunC funf=(a,b)->Math.sqrt(Math.pow(a, 2)+Math.pow(b, 2));
		System.out.println(func.retHypo(1, 2));
		System.out.println(fund.retHypo(1, 2));
		System.out.println(fune.retHypo(1, 2));
		System.out.println(funf.retHypo(1, 2));
		
	}

	private static void withLambdaA() {
		MyFunC func=(int a,int b)->Math.hypot(a, b);
		var aa=func.retHypo(1, 2);
		System.out.println(aa);
	}

	private static void withoutLambda() {
		MyFunC func=new MyFunC() {
			@Override
			public double retHypo(int a, int b) {
				var aa=Math.hypot(a, b);
				return aa;
			}
		};
		var aa=func.retHypo(1, 2);
		System.out.println(aa);
	}

	private static void myMethA() {
		MyFuncB myb=(String j)->j.substring(0, 1).toUpperCase()+j.substring(1, j.length()).toLowerCase();
		var a=myb.retFirstStriUp("sATISH N");
		System.out.println(a);
	}

}
