package VendMachine;

public class Money {
	
	private int value;
	private int count;
	
	public Money(int value, int count) {
		this.value = value;
		this.count = count;
	}
	
	public int getValue() {
		return value;
	}
	
	public int getCount() {
		return count;
	}
	
	public void setCount(int count) {
		this.count = count;
	}


}
