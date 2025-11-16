package deadLock;

public class Driver1 {

	public static void main(String[] args) {
		
		
		String r1="Book"; String r2="Pen";
		
		
		User1 u1= new User1("Mohan", r1,r2);
		User1 u2 = new User1("Sohan",r1,r2);
		
		u1.start();
		u2.start();

	}

}
