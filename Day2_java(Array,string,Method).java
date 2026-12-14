package DSAClass;

import java.util.Scanner;
class demo1{
	public static void fun1() {
		System.out.println("Fun 1");
	}
	public void fun2() {
		System.out.println("Fun 2");
	}
}
public class Day2Theory {
	
	public static void fun11() {
		System.out.println("Fun 11");
	}
	public void fun12() {
		System.out.println("Fun 12");
	}
	public static int fun13() {
		return 10+10;
	}
	public static void main(String[] args) {
			demo1 d = new demo1();
			d.fun1();
			d.fun2();
			
			Day2Theory d1 = new Day2Theory();
			fun11();
			d1.fun12();
			
			System.out.println(fun13());
			
	//		array();
	//		linearSearch();
	//		stringTypes();
		
	}
	public static void array() {
		int row = 2;
		int col = 3;
		
		String a[][] = new String[row][col];
		Scanner s = new Scanner(System.in);
		for(int i=0;i<row;i++) {
			for(int j=0;j<col;j++) {
				System.out.println("Enter Data For "+i+" Row "+j+" Column :");
				a[i][j]=s.nextLine();
			}
		}
		
		for(int i=0;i<row;i++) {
			for(int j=0;j<col;j++) {
				System.out.print(a[i][j]+" ");
			}
			System.out.println();
		}
	}
	public static void linearSearch() {
		int a = 12;
		boolean flag = false;
		int b[]= {3,13,3,134,31,12,3,4,67,9,90};
		for(int i=0;i<b.length;i++) {
			if(a==b[i]) {
				flag = true;
				System.out.println("Element Found In position of "+(i+1));
				break;
			}
		}
		if(flag==false) {
			System.out.println("Element Not Found");
		}
	}
	
	public static void stringTypes() {
		
		String str1 = "Hello";
		String str2 = new String("Hello");
		
		System.out.println(str1);
		System.out.println(str2);
		
		StringBuilder str3 = new StringBuilder("hello from string ");
		str3.append("builder");
		System.out.println(str3);
		
		StringBuffer str4 = new StringBuffer("hello from string ");
		str4.append("buffer");
		System.out.println(str4);
	}

	
}
