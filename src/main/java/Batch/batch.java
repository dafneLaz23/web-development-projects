package Batch;

public class batch {
	int bid;
	String name;
	String time;

	
	
	
	public batch(int bid, String name, String time) {
		
		this.bid = bid;
		this.name = name;
		this.time = time;
	}
	
	
	public void setBid(int bid) {
		
		this.bid = bid;
	}
	
	public int getBid() {
		return bid;
	}
	
	
	public void setTime(String time) {
		
		this.time = time;
	}
	
	public String getTime() {
		
		return time;
	}
	
	public void setName(String name ) {
		
		this.name = name;
	}
	
	public String getName() {
		return name;
	}
}
