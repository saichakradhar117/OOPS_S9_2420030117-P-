package control_statements;

import java.util.Scanner;

public class accept_num_till0 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int num;
		
       do {
    	   System.out.println("enter the number:");
    	   num = sc.nextInt();
       }while(num != 0);
       
       System.out.println("Program ended.");
	}

}
