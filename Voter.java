package assignment4;

public class Voter {
       
	int voterID;
	String name;
	int age;
	
	public Voter(int voterID, String name, int age) throws InvalidAgeForVote {
		if(age<18) {
			throw new InvalidAgeForVote("under age not eligible for voting");
		}
		this.voterID=voterID;
		this.name=name;
		this.age=age;
		
		
	}
	
	public void display() {
		System.out.println("voter ID:"+voterID);
		System.out.println("voter name:"+name);
		System.out.println("voter person age:"+age);
	}
}
