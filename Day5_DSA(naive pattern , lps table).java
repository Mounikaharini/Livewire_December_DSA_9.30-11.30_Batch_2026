package DSAClass;

public class Day5Theory {
	
	public static void e1() {
		
//		Naive pattern matching algorithm
//		String a = "AABAACAADAABAABA";
//		String b = "AABA";
		
		String a = "amahyayamamdihyayadammamama";
		String b = "dihya";
		int m = b.length();
		for(int i=0;i<=a.length()-m;i++) {
			int j;
			for(j=0;j<m;j++) {
				if(a.charAt(i+j)!=b.charAt(j)) {
					break;
				}
			}
			if(j==m) {
				System.out.println("Pattern Found in index of "+i);
			}
		}
	}
	public static int[] lpsTable(char[] str) {
//		String str = "abcabbcabcdefabcxyz";
		int len = str.length;
        int[] lps = new int[len];
        int prefixLength = 0;
        int i = 1;
        while (i < len) {
//        	System.out.println(str.charAt(i)+ " " + str.charAt(prefixLength));
//        	System.out.println("i = "+i+"p = "+prefixLength);
//        	int c =0;
        	
            if (str[i] == str[prefixLength]) {
                prefixLength++;
                lps[i] = prefixLength;
                i++;
            } 
            
            else if (prefixLength != 0) {
                prefixLength = lps[prefixLength - 1];
            } 
            
            else {
                lps[i] = 0;
                i++;
            }
        }
//        System.out.println("LPS Array:");
//        for (int value : lps) {
//            System.out.print(value + " ");
//        }
        return lps;
	}
	public static void main(String[] args) {
		e1();
	}

}
