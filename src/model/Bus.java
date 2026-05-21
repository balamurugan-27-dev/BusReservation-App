package model;

public class Bus {
	
	private int  number;
	private boolean ac;
	private int capacity;
	
	public Bus(int num,boolean ac,int cap) {
		
		number=num;
		this.ac=ac;
		capacity=cap;
		
	}
	
	
	
	public int getaCapacity() {
		return capacity;
	}
	
	public int getNumber() {
		return number;
		
	}
	
	public boolean getAC() {
		return ac;
	}
}
