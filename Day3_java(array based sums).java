package DSATheory;

public class Day3 {
	
	public static void sum1() {
		int a[]= {1,8,3,2,4,7,5,0};
		int first = a[0];
		int second = a[0];
		for(int i=1;i<a.length;i++) {
			if(first<a[i]) {
				second = first;
				first = a[i];
			}
			if(second<a[i] && a[i]!=first) {
				second = a[i];
			}
		}
		System.out.println(first);
		System.out.println(second);
	}
	
	public static void sum2() {
		int a[] = {1,2,3,4,5};
		int n = a.length;
		int k = 2;
		k = k%n;
		int b[] = new int[n];
		for(int i=0;i<a.length;i++) {
			System.out.println("----------------------");
			System.out.println("a[i] :"+a[i]);
			System.out.println("k : "+k);
			System.out.println("n : "+n);
			System.out.println("a[(i+k)%n] : "+a[(i+k)%n]);
			b[i]=a[(i+k)%n];
		}
		for(int i=0;i<a.length;i++) {
			System.out.println(b[i]);
		}
		
	}

	public static void main(String[] args) {
		
//		sum1();
		sum2();

	}

}
