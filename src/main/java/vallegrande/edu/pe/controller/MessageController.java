package vallegrande.edu.pe.controller;

import vallegrande.edu.pe.model.Message;
import vallegrande.edu.pe.service.MessageService;
import java.util.List;

public class MessageController {
    private MessageService messageService;

    public MessageController() {
        this.messageService = new MessageService();
    }

    public void createMessage(Message message) {
        messageService.createMessage(message);
    }

    public Message getMessageById(int id) {
        return messageService.getMessageById(id);
    }

    public List<Message> getAllMessages() {
        return messageService.getAllMessages();
    }

    public void updateMessage(Message message) {
        messageService.updateMessage(message);
    }

    public void deleteMessage(int id) {
        messageService.deleteMessage(id);
    }
}
