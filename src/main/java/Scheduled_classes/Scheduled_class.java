package Scheduled_classes;

public class Scheduled_class {
	int participantID;
	String participantName;
	
	
	
	public Scheduled_class(int int1, String string) {
		this.participantID = int1;
		this.participantName = string;

	}
	public int getParticipantID() {
		return participantID;
	}
	public void setParticipantID(int participantID) {
		this.participantID = participantID;
	}
	public String getParticipantName() {
		return participantName;
	}
	public void setParticipantName(String participantName) {
		this.participantName = participantName;
	}
	
	
}
