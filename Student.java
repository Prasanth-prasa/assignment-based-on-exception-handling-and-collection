package assignment4;

public class Student {
	
	int rollno;
	String name;
	int age;
	String course;
	
	public Student(int rollno, String name, int age, String course )
	throws AgeNotWithRangeException ,NameNotValidException {
		
		if(age < 15 || age>21) {
			throw new AgeNotWithRangeException("age is not between 15 and 21");
		}
		if(!name.matches("[a-zA-Z\\s]+")) {
			throw new NameNotValidException("Name contains number or special charater");
			
		}
		
		this.rollno=rollno;
		this.name=name;
		this.age=age;
		this.course=course;
		
		
	
	}
	public void display() {
		System.out.println("Roll no:"+rollno);
		System.out.println("student name:"+name);
		System.out.println("student age:"+age);
		System.out.println("course:"+course);
	}

	

}