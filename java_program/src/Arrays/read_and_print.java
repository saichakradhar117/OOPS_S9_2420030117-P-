package Arrays;

import java.util.Scanner;

public class read_and_print {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int[] arr = new int[5];
		System.out.println("Enter 5 elements: ");
		for(int i = 0; i < arr.length; i++) {
			arr[i] = sc.nextInt();
		}
		
		System.out.println("the entered no are: ");
		for(int num : arr) {
			System.out.println(num);
		}

	}

}
