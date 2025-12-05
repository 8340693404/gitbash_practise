package Imp_Selenium_Script;

public class A_Program_Sum_String {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s="javavavav1234@#456";
		/*int sum =0;
		for(int i=0;i<s.length();i++) {
			char ch =s.charAt(i);
			if(ch>='0'&& ch<='9') {
			sum+=ch-'0';
			
		}

	}
		System.out.println(sum);

}
}*/
		
		        int sum = 0;

		        for (int i = 0; i < s.length(); i++) {
		            char ch = s.charAt(i);
		            if (Character.isDigit(ch)) {
		                sum += ch - '0'; // Convert char to int
		            }
		        }

		        System.out.println("Sum of digits: " + sum);
		        System.out.println(s.replaceAll("[^0-9]",""));
		        System.out.println(s.replaceAll("[^a-zA-Z]",""));

		        System.out.println(s.replaceAll("[0-9a-zA-Z ]",""));

		    }
		}

