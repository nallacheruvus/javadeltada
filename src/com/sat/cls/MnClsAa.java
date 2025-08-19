package com.sat.cls;

import com.sat.inte.ClassThr;

public class MnClsAa {
	public static void main(String[] args) {
//		Runnable runa=new Runnable() {
//			@Override
//			public void run() {
//				System.out.println("hai");
//				
//			}
//		};
//		runa.run();
		
		
		
//		Runnable aRunna[]=new Runnable[] {
//				()->{
//					for (int i = 1; i < 10; i++) {
//						System.out.println("Printing roots :"+Math.sqrt(i));
//					}
//				},
//				()->{
//					for (int i = 1; i < 10; i++) {
//						System.out.println("Printing logs :"+Math.log(i));
//					}
//				},
//				()->{
//					for (int i = 1; i < 10; i++) {
//						System.out.println("Printing log10 :"+Math.log10(i));
//					}
//				},
//				()->{
//					for (int i = 1; i < 100; i++) {
//						System.out.println("Printing Cubes :"+Math.pow(i,3));
//						Runnable ra=()->{
//							for (int j = 1; j < 10; j++) {
//								System.out.println("**********"+Math.log(j));
//							}
//						};
//						ra.run();
//					}
//				}
//		};
		//Thread group
		Runnable aRunna[]=runaGrp();
		for(Runnable r:aRunna) {
			r.run();
		}
	}

	private static Runnable[] runaGrp() {
		Runnable r1=()->{
			for (int i = 1; i < 10; i++) {
				System.out.println("Printing roots :"+Math.sqrt(i));
			}
		};
		Runnable r2=()->{
			for (int i = 1; i < 10; i++) {
				System.out.println("Printing logs :"+Math.log(i));
			}
		};
		Runnable r3=()->{
			for (int i = 1; i < 10; i++) {
				System.out.println("Printing log10 :"+Math.log10(i));
			}
		};
		Runnable r4=()->{
			for (int i = 1; i < 10; i++) {
				System.out.println("Printing Squares :"+Math.pow(i,2));
			}
		};
		Runnable r5=()->{
			for (int i = 1; i < 10; i++) {
				System.out.println("Printing Cubes :"+Math.pow(i,3));
			}
			Runnable ra=()->{
				for (int j = 1; j < 10; j++) {
					System.out.println("**********"+Math.log(j));
					try {
						Thread.sleep(1000);
					} catch (InterruptedException e) {
						e.printStackTrace();
					}
				}
			};
			ra.run();
		};
		return new Runnable[]{r1,r2,r3,r4,r5};
	}

	private static void methThr10() {
		Runnable trun=()->System.out.println("****Hello from thread");
		Thread t1=new Thread(trun);
		t1.setPriority(10);
		t1.setDaemon(true);
		t1.start();
//		var t2=new Thread(trun);
//		t2.start();
//		(new Thread(trun)).start();
		Thread t3=new Thread(()->System.out.println("Hai from thread"));
		t3.start();
		(new Thread(()->System.out.println("Another hello from thread"))).start();
	}

	private static void thrMeth9() {
		Runnable myrun=()->{
			for (int i = 0; i < 100; i++) {
				System.out.println("^^^^^^"+Math.pow(i, 2));
			}
		};
		myrun.run();
	}

	private static void thrMeth7() {
		new Runnable() {
			@Override
			public void run() {
				for (int i = 0; i < 100; i++) {
					System.out.println("&&&&&&&"+Math.pow(i, 2));
				}
			}
		}.run();
	}

	private static void thrMeth6() {
		new Thread(new Runnable() {
			@Override
			public void run() {
				for (int i = 0; i < 100; i++) {
					System.out.println("!!!!!!"+Math.pow(i, 2));
				}
			}
		}).start();
	}

	private static void thrMeth5() {
		Runnable rrun=new Runnable() {
			@Override
			public void run() {
				for (int i = 0; i < 100; i++) {
					System.out.println("^^^^^^^"+Math.pow(i, 2));
				}
			}
		};
		rrun.run();
	}

	private static void thrMeth4() {
		Runnable trun=new Runnable() {
			@Override
			public void run() {
				for (int i = 0; i < 100; i++) {
					System.out.println("@@@@@@@"+Math.pow(i, 3));
				}
			}
		};
		Thread thre=new Thread(trun);
		thre.start();
	}

	private static void methThread3() {
		Thread thrc=new Thread(new Runnable() {
			@Override
			public void run() {
				for (int i = 0; i < 100; i++) {
					System.out.println("********"+Math.pow(i, 3));
				}
			}
		});
		for (int i = 0; i < 100; i++) {
			System.out.println("$$$$$$$"+Math.pow(i, 2));
		}
	}

	private static void methTwothr() {
		ClassThr thrb=new ClassThr();
		thrb.run();
		for (int i = 1; i <= 100; i++) {
			System.out.println("********"+Math.pow(i, 3));
		}
	}

	private static void methOneThr() {
		MyThr thra=new MyThr();
		thra.start();
		for (int i = 0; i < 100; i++) {
			System.out.println("********"+Math.pow(i, 2));
		}
	}

}
