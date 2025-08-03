package Arrays;
import java.util.*;

public class duplicate {

	public static void main(String[] args) {
		 int[] arr = {10, 15 , 20, 15, 50, 10, 20, 45};
		 
		 Set<Integer> unique = new LinkedHashSet<>();
		 
		 for(int num : arr) {
			 unique.add(num);
		 }
		 
		 System.out.println("Unique elements: ");
		 for(int num : unique) {
			 System.out.println(num);
		 }

	}

}
