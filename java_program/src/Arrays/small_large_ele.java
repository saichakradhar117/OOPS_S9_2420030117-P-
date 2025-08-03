package Arrays;

public class small_large_ele {

	public static void main(String[] args) {
		int[] arr = {15, 10, 100, 7, 1};
		int min = arr[0];
		int max = arr[0];
		
		for(int n : arr) {
			if(n < min)
				
				min = n;
			if(n > max)
				
				max = n;
		}
		

		System.out.println("smallest number:" +min);
		System.out.println("largest number:" +max);

	}

}
