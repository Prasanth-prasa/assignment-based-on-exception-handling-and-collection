package assignment4;

import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		try {
			System.out.println("enter roll no:");
			int rollno = sc.nextInt();
			sc.nextLine();
			System.out.println("enter name:");
			String name=sc.nextLine();
			System.out.println("enter age:");
			int age=sc.nextInt();
			sc.nextLine();
			System.out.println("enter course:");
			String course=sc.nextLine();
			
			Student student = new Student(rollno, name, age, course);
			student.display();
			
		} catch (AgeNotWithRangeException | NameNotValidException e) {
			
			System.out.println("Exception :" +e.getMessage());
			
		} 
	}

}
