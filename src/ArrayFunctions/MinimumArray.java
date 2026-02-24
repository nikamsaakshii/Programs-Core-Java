package ArrayFunctions;

public class MinimumArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int [] a = {56,8,47,55,};
		int mini = a[0];
		
		for(int i =1; i<a.length;i++) {
			if(a[i]<mini) {
				mini =a[i];
				
			}
		}
		System.out.println("Minimum element in Array:"+mini);

	}

}
