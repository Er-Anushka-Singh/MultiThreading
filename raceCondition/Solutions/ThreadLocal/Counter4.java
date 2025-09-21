package raceCondition.Solutions.ThreadLocal;


public class Counter4 {
	ThreadLocal<Integer> t1 = ThreadLocal.withInitial(()->0);
	
	
	public void increament() {
		t1.set(t1.get()+1);
	}
	
	public int getCount() {
		return t1.get();
	}
	
	public void removeVar() {
		t1.remove();
	}

}
