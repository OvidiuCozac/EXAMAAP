package statements;

import adt.PrgState;
import adt.MyIDictionary;
import types.Type;
import exceptions.MyException;

public interface IStmt {
    PrgState execute(PrgState state) throws Exception;
    MyIDictionary<String, Type> typecheck(MyIDictionary<String, Type> typeEnv) throws MyException;
    String toString();
}