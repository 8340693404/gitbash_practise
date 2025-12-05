package Imp_Selenium_Script;

public class Tripllet_Program {
	    public static void main(String[] args) {
	        int[] a = { 5,5,0,1, 2,2,2,2, 1, 1, 1,1, 0, 1, 1, 0, 3, 3, 3,5, 4, 2,2,2,2,6,6,6};

	        for (int i = 0; i < a.length-2; i++) {
	       //    if (a[i] == a[i+1] && a[i] == a[i+2]   && a[i] == a[i+3]) {
	            	
	            	//print quad
	                
	          //    System.out.println("quad:" +a[i]);
	             //   i += 3;
	        //  }
	            
	            //print triplet
	            
	              if (a[i] == a[i+1] && a[i] == a[i+2] ) {
	                
		              System.out.println("triplet:" +a[i]);
		                i += 2;
		            }
	        }
	        
	    }
	}
