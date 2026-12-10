package DSAClass;

import java.util.Scanner;

public class Day1Theory {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		/*
		int a = 10;
		int b = 3;
		//arithmetic operator
		System.out.println(a+b);
		System.out.println(a-b);
		System.out.println(a*b);
		System.out.println(a/b);
		System.out.println(a%b);
		
		//assignment operator
		int c = 29;
		c+=10;
		System.out.println(c);
		c-=10;
		System.out.println(c);
		c*=10;
		System.out.println(c);
		c/=10;
		System.out.println(c);
		c%=2;
		System.out.println(c);
		
		//relational operator
		int d = 90;
		int e = 90;
		int f = 87;
		System.out.println(d==e);
		System.out.println(d!=f);
		System.out.println(d<f);
		System.out.println(d>f);
		System.out.println(d<=e);
		System.out.println(d>=e);
		
		//logical operator
		// && || !
		System.out.println(10<89 && 17<56);
		System.out.println(100<89 || 17<56);
		System.out.println(!(10<89 && 17<56));
		
		//ternary operator
		int g = 90;
		int h = 89;
		String op = g>h?"Yes":"No";
		System.out.println(op);
		
		
		
		//control flow -> 4 types
		//sequence control -> line by line execution
		//selection control -> simple if , if .. else , if .. else if .. else , nested if 
		
		
		System.out.print("Enter username : ");
		String un = s.nextLine();
		
		//simple if
		
		if (un.equals("admin")) {
			System.out.println("Welcome");
		}
		
		//else and else if
		
		if (un.equals("admin")) {
			System.out.println("Welcome");
		}
		else if(un.equals("ADMIN")) {
			System.out.println("Welcome");
		}
		else {
			System.out.println("Incorrect Username");
		}
		
		//nested if
		
		if ((un.equals("admin")) || (un.equals("ADMIN"))){
			System.out.println("Enter Password : ");
			int pwd = s.nextInt();
			if (pwd==1234) {
				System.out.println("Welcome");
			}
			else {
				System.out.println("Incorrect Password");
			}
		}
		else {
			System.out.println("Incorrect Username");
		}
		
		
		//iterative control
		//Entry check loop -> for , while
		//Exit check loop ->do while
		
		//Entry check loop
		
		for(int i=1;i<=5;i++) {
			System.out.print(i+" ");
		}
		
		for(int i=5;i>=1;i--) {
			System.out.print(i+" ");
		}
		
		for(int i=1;i<=5;i++) {
			for(int j=1;j<=5;j++) {
				System.out.print("* ");
			}
			System.out.println();
		}
		for(int i=1;i<=5;i++) {
			for(int j=1;j<=5;j++) {
				System.out.print(i+" ");
			}
			System.out.println();
		}
		for(int i=1;i<=5;i++) {
			for(int j=1;j<=5;j++) {
				System.out.print(j+" ");
			}
			System.out.println();
		}
		
//		*
//		* * 
//		* * * 
//		* * * * 
//		* * * * *
		
//		1  2  3  4  5
//	1   11
//	2   21 22
//	3   31 32 33
//	4   41 42 43 44
//	5   51 52 53 54 55
		
		for(int i=1;i<=5;i++) {
			for(int j=1;j<=i;j++) {
				System.out.print("* ");
			}
			System.out.println();
		}
		
		
//		* * * * * 
//		  * * * * 
//		    * * * 
//		      * * 
//		        *
//		11 12 13 14 15
//		   22 23 24 25
//		      33 34 35
//		         44 45
//		            55
		
//		1 - i
//		i - 5
		for(int i=1;i<=5;i++) {
			for(int k=1;k<i;k++) {
				System.out.print("  ");
			}
			for(int j=i;j<=5;j++ ) {
				System.out.print("* ");
			}
			System.out.println();
		}
		
		for(int i=1;i<=5;i++) {
			for(int j=i;j<=5;j++ ) {
				System.out.print("* ");
			}
			System.out.println();
		}
		
		for(int i=1;i<=4;i++) {
			for(int j=1;j<=i;j++) {
				System.out.print("* ");
			}
			System.out.println();
		}
		for(int i=1;i<=5;i++) {
			for(int j=i;j<=5;j++ ) {
				System.out.print("* ");
			}
			System.out.println();
		}
		
//				* 
//			  * * 
//			* * * 
//		  * * * * 
//		* * * * * 
		*/
		
//		int i = 1;
//		while (i<=5) {
//			System.out.println(i);
//			i++;
//		}
		
//		int i = 5;
//		while (i>=1) {
//			System.out.println(i);
//			i--;
//		}
		
//		int n = 1234;
//		int c = 0;
//		while(n>0) {
//			n = n/10;
//			c++;
//		}
//		System.out.println(c);
		
		
//		int n = 875412;
//		int c = 0;
//		while(n>0) {
//			int r = n%10;
//			c = c + r;
//			n = n/10;
//		}
//		System.out.println(c);
		
		//exit check loop
		
//		int i = 10;
//		do {
//			System.out.println(i);
//			i++;
//		}while(i<=9);
		
//		int i = 1;
//		do {
//			System.out.println(i);
//			i++;
//		}while(i<=9);
		
		//c-array
//		int a[] = {10,20,30,40,50};
//		
//		System.out.println(a);
//		for(int i:a) {
//			System.out.println(i);
//		}
		
		//1d
//		int a[] = new int[5];
//		a[0]=10;
//		a[1]=20;
//		a[2]=30;
//		a[3]=40;
//		a[4]=50;
//		for(int i:a) {
//			System.out.println(i);
//		}
		
		int a[] = new int[5];
		for(int i=0;i<a.length;i++) {
			System.out.println("Enter Value "+i+" : ");
			a[i]=s.nextInt();
		}
		for(int i:a) {
			System.out.println(i);
		}
		
		
		
	}

}
