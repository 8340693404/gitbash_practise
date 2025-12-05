package Imp_Selenium_Script;

public class Triplet_Program1 {

	public static void main(String[] args) {
		 int[] a = {1, 0, 1, 1, 0, 1, 1, 1, 1, 0, 1, 1, 0, 3, 3, 3,3,5, 4, 2, 6, 6, 6, 6};
		 int count=0;

	        for (int i = 0; i < a.length - 2; i++) {
	            if (i==a.length-3 && a[i]==a[i+1] && a[i]==a[i+2]) {
	            	count++;
	            	System.out.println(a[i] + " is a triplet");
	            	
			    }
	            else if (a[i]==a[i+1] && a[i]==a[i+2] && a[i]!=a[i+3]) {
	            	count++;
	            	System.out.println(a[i] + " is a triplet");
	            }
	           
			}
	        
	}
}

	
