package statements;

import adt.PrgState;
import adt.MyStack;
import adt.MyDictionary;
import adt.MyIDictionary;
import values.Value;
import types.Type;
import exceptions.MyException;
import java.util.Map;

public class ForkStmt implements IStmt {
    private final IStmt stmt;
    public ForkStmt(IStmt stmt){ this.stmt = stmt; }

    @Override
    public PrgState execute(PrgState state) throws Exception {
        MyIDictionary<String, Value> newSymTbl = new MyDictionary<>();
        for(Map.Entry<String, Value> entry : state.getSymTable().getContent().entrySet()) {
            newSymTbl.put(entry.getKey(), entry.getValue());
        }

        return new PrgState(
                new MyStack<>(),
                newSymTbl,
                state.getOut(),
                state.getFileTable(),
                state.getHeap(),
                stmt
        );
    }

    @Override
    public MyIDictionary<String, Type> typecheck(MyIDictionary<String, Type> typeEnv) throws MyException {
        stmt.typecheck(typeEnv.clone());
        return typeEnv;
    }

    @Override public String toString(){ return "fork(" + stmt + ")"; }
}