package ArrayFunctions;

public class MaxArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] a = {10,55,32,82,5};
		int max = a[0];
		
		for(int i =1;i<a.length;i++) {
			if(a[i]>max) {
				max = a[i];
				
			}
		}
		System.out.println("Maximum element in array: "+max);

	}

}
