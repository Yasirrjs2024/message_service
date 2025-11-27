// MessageController.java
package com.yasir.message_service;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/messages")
public class MessageController {
    private final MessageService messageService;
    public MessageController(MessageService messageService) {
        this.messageService = messageService;
    }
    // Create a new message (NO validation)
    @PostMapping("/sendReply")
    public ResponseEntity<Message> createMessage(@RequestBody Message message) {
        message.setDateSent(LocalDateTime.now());
        Message savedMessage = messageService.saveMessage(message);
        return ResponseEntity.ok(savedMessage);
    }
    // Get messages where user is receiver
    @GetMapping("/all/receiver/{receiverId}")
    public ResponseEntity<List<Message>> getMessagesByReceiver(@PathVariable Integer receiverId) {
        List<Message> messages = messageService.getMessagesByReceiverId(receiverId);
        return ResponseEntity.ok(messages);
    }
    // Get messages where user is sender
    @GetMapping("/all/sender/{senderId}")
    public ResponseEntity<List<Message>> getMessagesBySender(@PathVariable Integer senderId) {
        List<Message> messages = messageService.getMessagesBySenderId(senderId);
        return ResponseEntity.ok(messages);
    }
    // Get username for UI
    @GetMapping("/username/{userId}")
    public ResponseEntity<String> getUsername(@PathVariable Integer userId) {
        String username = messageService.getUsernameById(userId);
        return ResponseEntity.ok(username);
    }
	// Delete all messages
	@DeleteMapping("/delete-all")
	public ResponseEntity<?> deleteAllMessages() {
    messageService.deleteAllMessages();
    return ResponseEntity.ok("All messages deleted successfully.");
	}
}
