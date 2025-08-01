package df;

public class gtr {
	public static void main(String[] args) {
		int[] a = {1,2,36,7,4,5};
		int temp;
		for (int i=0;i<a.length;i++) {
			for (int j=0;j<a.length;j++) {
				if(a[i]<a[j]) {
					temp = a[i];
					a[i] = a[j];
					a[j] = temp;
				}
			}
		}
		for(int g : a) {
			System.out.println(g);
		}
	}
}
