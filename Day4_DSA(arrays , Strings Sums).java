package DSAClass;

public class Day4Theory1 {
	
	public static void sum1() {
		int[] arr = {1, 2, 3, 4};
		int n = arr.length;

		for (int start = 1; start <=n; start++) {
		//n=3 , start = 1
	    	//n=3 , start = 2
	    	//n=3 , start = 3
			
		    for (int end = 0; end <=n-start; end++) {
		    	//end = 0 -> 2
		    	//end = 1 -> 1
		    	//end = 0 -> 0
		    	
		        for (int k = end; k < end+start; k++) {
		        	//k = 0 -> 1
		        	//k = 1 -> 2
		        	//k = 2 -> 3
		        	
		        	//k = 0 -> 2
		        	//k = 1 -> 3
		        	
		        	//k = 0 -> 3
		 
		            System.out.print(arr[k] + " ");   
		        }
		        System.out.println();
		    }
		}
	}
	
	public static void sum2() {
		int[] arr = {1, 2, 3, 4};
		int target = 7;
		int n = arr.length;

		for (int start = 1; start <=n; start++) {
		    for (int end = 0; end <=n-start; end++) {
		    		int sum = 0;
		        for (int k = end; k < end+start; k++) {
		        		sum = sum + arr[k]; 
		        }
		        if (sum==target) {
			        	for (int k = end; k < end+start; k++) {
				            System.out.print(arr[k] + " ");       
				    } 	
			        	break;
		        }
		    }
		}
	}
	
	public static void sum3() {
		int[] arr = {1, 2, 3, 4, 5, 6};
		int n = arr.length;
		int target = 6;
		int count = 0;

		for (int start = 0; start < n; start++) {
		    for (int end = start; end < n; end++) {
		        // Print subarray from 'start' to 'end'
		    		int sum = 0;
		    		for (int k = start; k <= end; k++) {
		            sum = sum + arr[k];
		        }
		    		if(sum==target) {
		    			count++;
		    		}
		    }
		}
		System.out.println(count);
	}
	public static void sum4() {
		//insert data
		int a[] = {10, 20, 30, 40, 0};
		int pos = 2;
		int value = 25;
		for(int i = 4; i > pos; i--) {
			//i = 4 -> 2
			
		    a[i] = a[i-1];
		    //a[4]=a[3]
		    //a[4] = 0->40
		    //a={10,20,30,40,40}
		    
		    //a[3]=a[2]
		    //a[3]=40->30
		    //a={10,20,30,30,40}
		}
		
		a[pos] = value;
		//a[2] = 25
		//a={10,20,25,30,40}
		
		for(int i:a) {
			System.out.println(i);
		}	
	}
	public static void sum5() {
		int a[] = {10, 20, 30, 40, 50, 60};
		int pos = 2;
		for(int i = pos; i < a.length-1; i++) {
		    a[i] = a[i+1];
		}
		a[a.length-1]=0;
		System.out.println(java.util.Arrays.toString(a));

	}
	public static void sum6() {
		 String s = "Java Programming";
	        String s2 = "java programming";
	        // 1. Length
	        System.out.println("Length: " + s.length());
	        // 2. Character at index
	        System.out.println("Character: " + s.charAt(2));
	        // 3. Concatenation
	        System.out.println("Concat: " + s.concat(" Language"));
	        // 4. Compare strings
	        System.out.println("Equals: " + s.equals(s2));
	        // 5. Compare ignoring case
	        System.out.println("Equals Ignore Case: " + s.equalsIgnoreCase(s2));
	        // 6. Uppercase
	        System.out.println("Uppercase: " + s.toUpperCase());
	        // 7. Lowercase
	        System.out.println("Lowercase: " + s.toLowerCase());
	        // 8. Substring
	        System.out.println("Substring: " + s.substring(0, 4));
	        // 9. Replace
	        System.out.println("Replace: " + s.replace("Java", "Python"));
	        // 10. Trim
	        String s3 = "  Hello World  ";
	        System.out.println("Trim: " + s3.trim());
	        // 11. Index Of 
	        System.out.println("Index Of: " + s.indexOf('a'));
	        // 12. Last Index Of
	        System.out.println("Last Index Of: " + s.lastIndexOf('a'));
	        // 13. Contains
	        System.out.println("Contains: " + s.contains("Java"));
	        // 14. Starts With
	        System.out.println("Starts With: " + s.startsWith("Java"));
	        // 15. Ends With
	        System.out.println("Ends With: " + s.endsWith("ing"));
	        // 16. Empty Check
	        System.out.println("Is Empty: " + s.isEmpty());
	        // 17. Convert to Character Array
	        char[] ch = s.toCharArray();
	        System.out.println("Character Array: " + ch[0]);
	        // 18. Join
	        System.out.println("Join: " + String.join("-", "Java", "Python", "SQL"));
	        // 19. Repeat
	        System.out.println("Repeat: " + "Java ".repeat(3));
	        // 20. Split
	        String[] words = s.split(" ");
	        System.out.println("Split:");
	        for (String word : words) {
	            System.out.println(word);
	        }
	        // 21. Value Of
	        int num = 100;
	        System.out.println("Value Of: " + String.valueOf(num));
	        // 22. Compare To
	        System.out.println("Compare To: " + "Apple".compareTo("Banana"));
	        // 23. Replace All
	        System.out.println("Replace All: " + s.replaceAll("a", "@"));
	        // 24. Strip
	        System.out.println("Strip: " + "  Hello  ".strip());
	        // 25. Blank Check
	        System.out.println("Is Blank: " + "   ".isBlank());
	}
	
	public static void sum7() {
		//reverse a string
		String s = "JAVA";
		char[] a = s.toCharArray();
		int c = 0;
		for(int i:a) {
			c++;
		}
		for(int x = c-1;x>=0;x--) {
			System.out.println(s.charAt(x));
		}
	}
	
	public static void sum8() {
		//palindrome
		String s = "JAVVAJ";
		char[] a = s.toCharArray();
		int c = 0;
		for(int i:a) {
			c++;
		}
		int i = 0;
		int j = c-1;
		boolean flag = true;
		while(i<=j) {
			if(s.charAt(i)==s.charAt(j)) {
				i++;
				j--;
			}
			else {
				flag = false;
				break;
			}
		}
		if(flag==true) {
			System.out.println("palindrome");
		}
		else {
			System.out.println("Not a palindrome");
		}
	}
	
	
	public static void main(String[] args) {
		sum8();
	}

}


// array = {1,2,3,4};
// {}
// {1}
// {2}
// {3}
// {4}
// {1,2}
// {1,3}
// {1,4}
// {2,3}
// {2,4}
// {3,4}
// {1,2,3}
// {2,3,4}
// {1,2,4}
// {1,3,4}
// {1,2,3,4}
// 

