package Imp_Selenium_Script;

public class Z_Tri_quad {


		public static void main(String[] args) {
			
			
			        int[] a = {5,5,0,1, 2,2,2,2, 1, 1, 1,1, 0, 1, 1, 0, 3, 3, 3,5, 4, 2,2,2,2,6,6,6,6};

			        for (int i = 0; i < a.length - 2; i++) {
			            // Check quadruplet first (4 equal consecutive)
			            if (i < a.length - 3 && a[i] == a[i+1] && a[i] == a[i+2] && a[i] == a[i+3]) {
			                System.out.println("quadruplet: " + a[i]);
			                i += 3;  // skip ahead 4 elements (index + 3)
			            }
			            // else check triplet
			            else if (a[i] == a[i+1] && a[i] == a[i+2]) {
			                System.out.println("triplet: " + a[i]);
			                i += 2;  // skip ahead 3 elements (index + 2)
			            }
			        }
			    


		}

	}



