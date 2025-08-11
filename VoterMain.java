package assignment4;

public class VoterMain {
	public static void main(String[] args) {
		
		try {
			Voter vote = new Voter(187,"prasanth",23);
			vote.display();
			System.out.println("eligible to vote");
			
		} catch (Exception e) {
			System.out.println("Exception:"+e.getMessage());
		}
		try {
			Voter vote1= new Voter(453,"subanu",16);
			vote1.display();
		} catch (Exception e) {
			System.out.println("Exception:"+e.getMessage());
			System.out.println("try when your 18 and above");
		}
	}

}
