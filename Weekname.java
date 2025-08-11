package assignment4;

import java.util.Scanner;

public class Weekname {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String [] arr= {"Sunday","Monday","Tuesdat","Wednesday","Thursday","Friday","Saturday"};
		System.out.println("enter the position(0-6)");
		int position = sc.nextInt();
		
		try {
			System.out.println("Enter the position :" + arr[position]);
		} catch (ArrayIndexOutOfBoundsException e) {
			System.out.println("invalid index please enter a correct number");
			
		}
	}

}

//output:
//if i enter correct index
//enter the position(0-6)
//5
//Enter the position :Friday(if i enter correct index)
//if i enter invalid index
//enter the position(0-6)
//8
//Invalid index please enter a correct number
