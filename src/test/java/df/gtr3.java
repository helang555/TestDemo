package df;

public class gtr3 {
	public static void main(String[] args) {
		String hi = "harish kumar";
		
		String [] l = hi.split(" ");
		for (String k : l) {
			String h ="";
			for (int i=0;i<k.length();i++) {
				
				h = k.charAt(i) + h;
				
			}
			System.out.print(h+ " ");
		}
	}
}
