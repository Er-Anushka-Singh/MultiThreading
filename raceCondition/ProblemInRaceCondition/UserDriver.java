package raceCondition.ProblemInRaceCondition;


public class UserDriver {

	public static void main(String[] args) throws InterruptedException {
		
		
	Counter c1= new Counter();
	
	User u1= new User("Mohan",c1,2000);
	User u2= new User("Sohan", c1, 800);
	User u3 = new User("Ram",c1,1000);
	
	u1.start();
	u2.start();
	u3.start();
	
	u1.join();
	u2.join();
	u3.join();
	
// Here we get Fluctuated value . All 3 user can read the value accoding to there own information.
//	 Ex:-   if U1 = 0 ,U2 = 1,U3= 1:   count++    then  U1=> 1, U2=>2 but U3 also update value 2 U3=>2.
//	 This create consistancy problem.
	
	System.out.println("Final count is : "+c1.getCount());

	}

}
