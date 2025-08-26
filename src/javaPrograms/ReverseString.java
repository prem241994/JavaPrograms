package javaPrograms;

public class ReverseString {

	
	public static void main(String[] args) {
		
		System.err.println("Reversed String is " + reverseString("Selenium"));
		System.err.println("Reversed String is " + bufferReverse("PremKumar"));
		
	}
	
	public static String reverseString(String value) {
		String s = value;
		int len = s.length(); //8
		String rev ="";
	
		
		for(int i=len-1; i>=0; i--) {
			 rev = rev + s.charAt(i);
			
		}
	   return rev;
	}
	
	public static StringBuffer bufferReverse(String value) {
	    StringBuffer sf=  new StringBuffer(value);
		return sf.reverse();
	}
	
}
