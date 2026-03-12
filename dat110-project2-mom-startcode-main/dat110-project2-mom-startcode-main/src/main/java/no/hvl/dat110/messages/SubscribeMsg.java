package no.hvl.dat110.messages;

public class SubscribeMsg extends Message {

	// message sent from client to subscribe on a topic
	private String topic;

    public SubscribeMsg(String user, String topic) {
		super(MessageType.SUBSCRIBE, user);
		this.topic = topic;
    }

	// Implement object variables - a topic is required
	// Complete the constructor, get/set-methods, and toString method
	// as described in the project text
	public void setTopic(String topic) {
		this.topic = topic;
	}
	public String getTopic() {
		return topic;
	}
	public String toString() {
		return "{\"type\":\"" + getType() + "\",\"user\":\"" + getUser() + "\",\"topic\":\"" + getTopic() + "\"}";

	}
		
}
