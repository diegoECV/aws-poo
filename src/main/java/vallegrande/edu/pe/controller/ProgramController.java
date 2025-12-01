package vallegrande.edu.pe.controller;

import vallegrande.edu.pe.model.Program;
import vallegrande.edu.pe.service.ProgramService;
import java.util.List;

public class ProgramController {
    private ProgramService programService;

    public ProgramController() {
        this.programService = new ProgramService();
    }

    public void createProgram(Program program) throws java.sql.SQLException {
        programService.createProgram(program);
    }

    public Program getProgramById(int id) throws java.sql.SQLException {
        return programService.getProgramById(id);
    }

    public List<Program> getAllPrograms() throws java.sql.SQLException {
        return programService.getAllPrograms();
    }

    public void updateProgram(Program program) throws java.sql.SQLException {
        programService.updateProgram(program);
    }

    public void deleteProgram(int id) throws java.sql.SQLException {
        programService.deleteProgram(id);
    }
}
