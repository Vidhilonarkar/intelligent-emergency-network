package main;

import java.time.LocalDateTime;

public class Message implements Comparable<Message>
{
    public Message(int messageId, EmergencyType sender, EmergencyType receiver, String messageContent,
			Priority priority, LocalDateTime timestamp) {
		super();
		this.messageId = messageId;
		this.sender = sender;
		this.receiver = receiver;
		this.messageContent = messageContent;
		this.priority = priority;
		this.timestamp = timestamp;
	}
	private int messageId;
    private EmergencyType sender;
    private EmergencyType receiver;
    private String messageContent;
    private Priority priority;
    private LocalDateTime timestamp;
	public int getMessageId() {
		return messageId;
	}
	public void setMessageId(int messageId) {
		this.messageId = messageId;
	}
	public EmergencyType getSender() {
		return sender;
	}
	public void setSender(EmergencyType sender) {
		this.sender = sender;
	}
	public EmergencyType getReceiver() {
		return receiver;
	}
	public void setReceiver(EmergencyType receiver) {
		this.receiver = receiver;
	}
	public String getMessageContent() {
		return messageContent;
	}
	public void setMessageContent(String messageContent) {
		this.messageContent = messageContent;
	}
	public Priority getPriority() {
		return priority;
	}
	public void setPriority(Priority priority) {
		this.priority = priority;
	}
	public LocalDateTime getTimestamp() {
		return timestamp;
	}
	public void setTimestamp(LocalDateTime timestamp) {
		this.timestamp = timestamp;
	}
	@Override
	public String toString() {
	    return "Message {" +
	            "messageId=" + messageId +
	            ", sender=" + sender +
	            ", receiver=" + receiver +
	            ", messageContent='" + messageContent + '\'' +
	            ", priority=" + priority +
	            ", timestamp=" + timestamp +
	            '}';
	}
	
	@Override
	public int compareTo(Message other) {
	    return other.priority.ordinal() - this.priority.ordinal();
	}

	} // <-- This closes the Message class
	
