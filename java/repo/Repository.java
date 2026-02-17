package repo;

import adt.PrgState;
import java.io.PrintWriter;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import exceptions.MyException;
import java.util.ArrayList;
import java.util.List;

public class Repository implements IRepo {
    private List<PrgState> prgList;
    private final String logFilePath;

    public Repository(PrgState p, String logFilePath){
        this.prgList = new ArrayList<>();
        this.prgList.add(p);
        this.logFilePath = logFilePath;
    }

    @Override
    public List<PrgState> getPrgList() {
        return prgList;
    }

    @Override
    public void setPrgList(List<PrgState> prgList) {
        this.prgList = prgList;
    }

    @Override
    public void logPrgStateExec(PrgState prgState) throws MyException {
        try(PrintWriter logFile = new PrintWriter(new BufferedWriter(new FileWriter(logFilePath, true)))) {
            logFile.println("Id: " + prgState.getId());
            logFile.println("ExeStack:");
            logFile.println(prgState.getStk().toString());
            logFile.println("SymTable:");
            logFile.println(prgState.getSymTable().toString());
            logFile.println("Out:");
            logFile.println(prgState.getOut().toString());
            logFile.println("FileTable:");
            logFile.println(prgState.getFileTable().toString());
            logFile.println("Heap:");
            logFile.println(prgState.getHeap().toString());
            logFile.println("--------------------------------------------------");
        } catch (IOException e) {
            throw new MyException("Logging failed: " + e.getMessage());
        }
    }
}