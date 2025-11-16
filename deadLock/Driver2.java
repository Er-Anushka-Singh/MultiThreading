package deadLock;

public class Driver2 {

	public static void main(String[] args) {
		
		
		String r1="Book"; String r2= "Pen";
		
		User2 u1 = new User2("Mohan",r1,r2);
		User2 u2 = new User2("Ram",r2,r1);
		
		u1.start();
		u2.start();

	}

}
