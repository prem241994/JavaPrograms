package javaPrograms;

public class RemoveJunk {
	
	public static void main(String[] args) {
		
		String s = "@$%@%@%*&^* software Testing (&%$&(&!!!";
	    s=s.replaceAll("[^a-zA-Z0-9]", "");
	    System.err.println("Removed junk " + s);
	    
	}
	
}
