package interThreadCommunication;

public class ProducerConsumerDriver {

	public static void main(String[] args) {
		
		ResourceBuffer rb = new ResourceBuffer();
		Producer p1= new Producer(rb);
		Consumer c1= new Consumer(rb);
		
		p1.start();
		c1.start();

	}

}
