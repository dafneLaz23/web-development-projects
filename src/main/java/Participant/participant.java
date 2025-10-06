package Participant;

public class participant {
    int pid;
    String name;
    String phone;
    String email;
    int bid;

    public participant() {
    	
    	
    }

    public participant(int pid, String name, String phone, String email, int bid) {
        this.pid = pid;
        this.name = name;
        this.phone = phone;
        this.email = email;
        this.bid = bid;
    }

    public void setPid(int pid) {
        this.pid = pid;
    }
    
    public int getPid() {
        return pid;
    }

    public void setName(String name) {
        this.name = name;
    } 
    
    public String getName() {
        return name;
    }
    
    public void setPhone(String phone) {
    	this.phone = phone;
    }
    
    public String getPhone() {
    	return phone;
    }
    
    public void setEmail(String email) {
    	this.email = email;
    }
    
    public String getEmail() {
    	return email;
    }
    
    public void setBid(int bid) {
    	this.bid = bid;
    }
    
    public int getBid() {
    	return bid;
    }
    
    
}

