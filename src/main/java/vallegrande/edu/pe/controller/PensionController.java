package vallegrande.edu.pe.controller;

import vallegrande.edu.pe.model.Pension;
import vallegrande.edu.pe.service.PensionService;
import java.util.List;

public class PensionController {
    private PensionService pensionService;

    public PensionController() {
        this.pensionService = new PensionService();
    }

    public void createPension(Pension pension) {
        pensionService.createPension(pension);
    }

    public Pension getPensionById(int id) {
        return pensionService.getPensionById(id);
    }

    public List<Pension> getAllPensions() {
        return pensionService.getAllPensions();
    }

    public void updatePension(Pension pension) {
        pensionService.updatePension(pension);
    }

    public void deletePension(int id) {
        pensionService.deletePension(id);
    }
}
