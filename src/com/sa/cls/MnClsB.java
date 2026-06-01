package com.sa.cls;

import java.util.Scanner;

public class MnClsB {
	public static void main(String[] args) {
		System.out.println("Which is your favorite season 1 for summer,2 for rainy,3 for winter");
		SummerCls clsa = new SummerCls();
		RainyCls clsb = new RainyCls();
		WinterCls clsc = new WinterCls();
		int a = (new Scanner(System.in)).nextInt();
		switch (a) {
		case 1:
			NewClsA aa = new NewClsA(clsa);
			break;
		case 2:
			NewClsA ab = new NewClsA(clsb);
			break;
		case 3:
			NewClsA ac = new NewClsA(clsc);
			break;
		case 4:
			System.out.println("This is not given");
			break;
		}
	}
}
