package repo;

import adt.PrgState;
import exceptions.MyException;
import java.util.List;

public interface IRepo {
    List<PrgState> getPrgList();
    void setPrgList(List<PrgState> prgList);
    void logPrgStateExec(PrgState prgState) throws MyException;
}