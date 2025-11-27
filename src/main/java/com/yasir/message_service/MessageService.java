// MessageService.java
package com.yasir.message_service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class MessageService {
    @Autowired
    private MessageRepository messageRepository;
    @Autowired
    private UserServiceClient userServiceClient;
    // Save message (no validation)
    public Message saveMessage(Message message) {
        return messageRepository.save(message);
    }
    // Get sender username safely
    public String getUsernameById(Integer userId) {
        try {
            UserResponse user = userServiceClient.getUserById(userId);
            if (user == null || user.getUsername() == null) {
                return "Unknown";
            }
            return user.getUsername();
        } catch (Exception e) {
            return "Unknown"; // Feign fallback
        }
    }
    public List<Message> getMessagesBySenderId(Integer senderId) {
        return messageRepository.findBySenderId(senderId);
    }
    public List<Message> getMessagesByReceiverId(Integer receiverId) {
        return messageRepository.findByReceiverId(receiverId);
    }
	public void deleteAllMessages() {
		messageRepository.deleteAll();
	}
}
