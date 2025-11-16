package interThreadCommunication;

public class Consumer extends Thread{

	ResourceBuffer rb;
	
	Consumer(ResourceBuffer rb){
		this.rb=rb;
	}
	 public void run() {
		 try {
			 while(true) {
				 rb.consumer();
				 Thread.sleep(700);
			 }
		 }catch(InterruptedException e) {
			 System.out.println(e.getMessage());
		 }
	 }
	
}
