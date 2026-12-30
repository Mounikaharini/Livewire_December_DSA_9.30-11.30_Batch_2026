package DSAClass;

public class Day6Theory {
	public static void lpsTable() {
		String str1 = "PQPQPQ";
		char str[]=str1.toCharArray();
		int len = str.length;
        int[] lps = new int[len];
        int prefixLength = 0;
        int i = 1;
        while (i < len) {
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
        System.out.println("LPS Array:");
        for (int value : lps) {
            System.out.print(value + " ");
        }
	}
	
	
	public static int[] lpsTable(char[] str) {
//		String str = "abaacab";
		int len = str.length;
        int[] lps = new int[len];
        int prefixLength = 0;
        int i = 1;
        while (i < len) {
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
        System.out.println("LPS Array:");
        for (int value : lps) {
            System.out.print(value + " ");
        }
        return lps;
	}
	
	public static void KnuthMorrisPratt_KMP_Algorithm(String text, String pattern) {
		
        if (pattern.length() == 0 || pattern.length() > text.length()) {
            System.out.println("No valid match possible.");
            return;
        }

        char[] txt = text.toCharArray();
        char[] pat = pattern.toCharArray();
        int[] lps = lpsTable(pat);

        int i = 0; // Pointer for txt (never moves backward)
        int j = 0; // Pointer for pat
        boolean found = false;

        while (i < txt.length) {
            if (txt[i] == pat[j]) {
                i++;
                j++;
            }

            if (j == pat.length) {
                System.out.println("Match found at index: " + (i - j));
                found = true;
                // Keep overlapping prefix aligned for the next match
                j = lps[j - 1];
            } 
            
            else if (i < txt.length && txt[i] != pat[j]) {
                if (j != 0) {
                    j = lps[j - 1];
                } 
                
                else {
                    i++;
                }
            }
        }
        if (!found) {
            System.out.println("Pattern not found.");
        }
    }
	
	public static void slidingWindow() {
		int a[] = {1,5,8,6,5,4,7,5,32};
		int n = 3;
		int cSum = 0;
		int max = Integer.MIN_VALUE;
		if(a.length<n) {
			System.out.println("Not Possible to make sum");
		}
		for(int i=0;i<n;i++) {
			cSum = cSum + a[i];
		}
		//c=14
		for(int i=n;i<a.length;i++) {
			cSum = (cSum - a[i-n]) + a[i];
			//14 - 1 = 13 + 6 = 19
			//19 - 5 = 14 + 5 = 19
			//19 - 8 = 11 + 4 = 15
			//15 - 6 = 9 + 7 = 16
			//16 - 5 = 11 + 5 = 16
			//16 - 4 = 12 + 32 = 44
			
			max = Math.max(max, cSum);
		}
		System.out.println(max);
	
	}
	
	public static void main(String[] args) {
//		lpsTable();
		slidingWindow();
	}

}


