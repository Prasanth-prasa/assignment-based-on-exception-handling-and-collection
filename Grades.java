package assignment4;

import java.util.HashMap;
import java.util.Scanner;

public class Grades {
	
	HashMap<String, Integer> grade;
	
	public Grades() {
		grade=new HashMap<>();
	}

	public void addStudent(String name, int grades) {
		grade.put(name, grades);
		System.out.println("Student"+name+"grades"+grades);
	}
	
	public void removeStudent(String name) {
		if(grade.containsKey(name)) {
			grade.remove(name);
			System.out.println("student removed successfully");
		}else {
			System.out.println("Student not found");
		}
	}
	
	public void displayGrades(String name) {
		if(grade.containsKey(name)){
		   System.out.println(name + "'s Grade" + grade.get(name));	
		}else {
			System.out.println("student not found");
		}
	}
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Grades student = new Grades();
		
		while(true) {
		
		System.out.println("enter correct choice");
		System.out.println("1.add student");
		System.out.println("2.remove student");
		System.out.println("3.display student");
		System.out.println("4.exit....");
		
		int choice=sc.nextInt();
		sc.nextLine();
		
		switch(choice) {
		case 1:
			System.out.println("enter student name");
			String name=sc.nextLine();
			System.out.println("enter student grade");
			int grade=sc.nextInt();
			student.addStudent(name, grade);
			break;
			
		case 2:
			System.out.println("enter student name");
			String nametoremove=sc.nextLine();
			student.removeStudent(nametoremove);
			break;
			
		case 3:
			System.out.println("enter student name");
			String nametobedisplay=sc.nextLine();
			student.displayGrades(nametobedisplay);;
			break;
		case 4:
			System.out.println("exiting from student grade");
			return;
			
			default:
				System.out.println("invalid choice try again");
		}
		}
	}
}


//output:
//	enter correct choice
//	1.add student
//	2.remove student
//	3.display student
//	4.exit....
//	1
//	enter student name
//	prasanth
//	enter student grade
//	74
//	Studentprasanthgrades74
//	enter correct choice
//	1.add student
//	2.remove student
//	3.display student
//	4.exit....
//	1
//	enter student name
//	subanu
//	enter student grade
//	65
//	Studentsubanugrades65
//	enter correct choice
//	1.add student
//	2.remove student
//	3.display student
//	4.exit....
//	1
//	enter student name
//	ramani
//	enter student grade
//	100
//	Studentramanigrades100
//	enter correct choice
//	1.add student
//	2.remove student
//	3.display student
//	4.exit....
//	1
//	enter student name
//	pandurangan
//	enter student grade
//	100
//	Studentpandurangangrades100
//	enter correct choice
//	1.add student
//	2.remove student
//	3.display student
//	4.exit....
//	2
//	enter student name
//	subanu
//	student removed successfully
//	enter correct choice
//	1.add student
//	2.remove student
//	3.display student
//	4.exit....
//	2
//	enter student name
//	subanu
//	Student not found
//	enter correct choice
//	1.add student
//	2.remove student
//	3.display student
//	4.exit....
//	3
//	enter student name
//	ramani
//	ramani's Grade100
//	enter correct choice
//	1.add student
//	2.remove student
//	3.display student
//	4.exit....
//	4
//	exiting from student grade
//enter correct choice
//1.add student
//2.remove student
//3.display student
//4.exit....
//5
//invalid choice try again
//enter correct choice
//1.add student
//2.remove student
//3.display student
//4.exit....
