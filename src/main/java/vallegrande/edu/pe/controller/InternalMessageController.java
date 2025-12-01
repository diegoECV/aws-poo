package vallegrande.edu.pe.controller;

import vallegrande.edu.pe.model.InternalMessage;
import vallegrande.edu.pe.service.InternalMessageService;
import java.util.List;

public class InternalMessageController {
    private InternalMessageService internalMessageService;

    public InternalMessageController() {
        this.internalMessageService = new InternalMessageService();
    }

    public void createInternalMessage(InternalMessage message) {
        internalMessageService.createInternalMessage(message);
    }

    public InternalMessage getInternalMessageById(int id) {
        return internalMessageService.getInternalMessageById(id);
    }

    public List<InternalMessage> getAllInternalMessages() {
        return internalMessageService.getAllInternalMessages();
    }

    public void updateInternalMessage(InternalMessage message) {
        internalMessageService.updateInternalMessage(message);
    }

    public void deleteInternalMessage(int id) {
        internalMessageService.deleteInternalMessage(id);
    }
}
