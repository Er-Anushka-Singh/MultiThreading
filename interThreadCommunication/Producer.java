package interThreadCommunication;

public class Producer extends Thread{
	
	ResourceBuffer rb;
	Producer(ResourceBuffer rb){
		this.rb=rb;
	}
	
	public void run() {
		int val=0;
		try {
			while(true) {
				rb.producer(val++);
				Thread.sleep(1000);
			}
			
		}
		catch(InterruptedException e) {
				System.out.println(e.getMessage());
		}
	}

}
