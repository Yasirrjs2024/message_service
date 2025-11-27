// MessageServiceTest.java
package com.yasir.message_service;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

class MessageServiceTest {
    @Mock
    private MessageRepository messageRepository;
    @Mock
    private UserServiceClient userServiceClient;
    @InjectMocks
    private MessageService messageService;
    MessageServiceTest() {
        MockitoAnnotations.openMocks(this);
    }
    @Test
    void testSaveMessage() {
        Message msg = new Message(1,2,"Hello");
        when(messageRepository.save(msg)).thenReturn(msg);
        Message saved = messageService.saveMessage(msg);
        assertNotNull(saved);
        assertEquals("Hello", saved.getContent());
    }
}
