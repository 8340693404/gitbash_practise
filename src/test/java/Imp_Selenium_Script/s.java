package Imp_Selenium_Script;

public class s {
    public static void main(String[] args) {
        int[] a = {5,5,5,0,1,2,2,2,0,1,1,1,1,0,1,1,0,3,3,3,5,4,2,6,6,6,6,6};

        int i = 0;
        while (i < a.length) {
            // Check quadruplet
            if (i + 3 < a.length && a[i] == a[i+1] && a[i] == a[i+2] && a[i] == a[i+3]) {
                System.out.println("quad: " + a[i]);
                i += 4; // skip all 4
            }
            // Check triplet
            else if (i + 2 < a.length && a[i] == a[i+1] && a[i] == a[i+2]) {
                System.out.println("triplet: " + a[i]);
                i += 3; // skip all 3
            }
            else {
                i++; // move to next if no match
            }
        }
    }
}
