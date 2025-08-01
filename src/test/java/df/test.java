package df;

public class test {

	public static void main(String[] args) {
		/*
		 * System.out.println("Try programiz.pro"); int[] a = {1,3,2,2,3,4,5,5}; for
		 * (int i=0;i<a.length;i++) { boolean isduplicate = false; for (int j=0;j<i;j++)
		 * { //System.out.println(a[i]); //System.out.println(a[j]); if(a[i]==a[j]) {
		 * isduplicate = true; break; }
		 * 
		 * } if(!isduplicate) { System.out.println(a[i]); } }
		 */
        
        
        
        
        
        
		int[] a = {1,3,2,2,3,4,5,5};
        int temp;
        for(int i=0;i<a.length;i++){
            for(int j=i+1;j<a.length;j++){
                if(a[i]>a[j]){
                temp = a[i];
                a[i] = a[j];
                a[j] = temp;
                }
            }
        }
        for(int d:a){
           System.out.println(d); 
        }
	}
	
}
