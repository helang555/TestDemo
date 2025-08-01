package df;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

public class gtr4 {
	public static void main(String[] args) {
		System.out.println("Try programiz.pro");
        int [] a = {1,3,2,6,4,5,9,7};
        int temp;
        for (int i=0;i<a.length;i++){
            for (int j=0; j<a.length;j++){
                if(a[i]<a[j]) {
                temp = a[i];
                a[i] = a[j];
                a[j] = temp;
            }
        }
        for(int b :a){
            System.out.println(b);
        }
	}
	}
}
