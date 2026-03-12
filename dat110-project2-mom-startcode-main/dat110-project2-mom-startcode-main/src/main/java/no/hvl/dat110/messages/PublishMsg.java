package no.hvl.dat110.messages;


public class PublishMsg extends Message {
	
	// message sent from client to create publish a message on a topic 

	public PublishMsg(String user, String topic, String message) {
		super(MessageType.PUBLISH, user);
		this.topic = topic;
		this.message = message;
	}

	// Implement object variables - a topic and a message is required
	private String message;
	private String topic;
	// Complete the constructor, get/set-methods, and toString method
	public void setMessage(String message) {
		this.message = message;
	}
	public String getTopic() {
		return topic;
	}
	public void setTopic(String topic) {
		this.topic = topic;
	}
	// as described in the project text
	
	public String getMessage() {
		return message;
	}

	public String toString() {
		    return "{\"type\":\"" + getType() + "\",\"user\":\"" + getUser() + "\",\"topic\":\"" + getTopic() + "\",\"message\":\"" + getMessage() + "\"}";
	}
	
}
