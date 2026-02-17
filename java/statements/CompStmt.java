package statements;
import adt.MyIStack;
import adt.PrgState;
import adt.MyIDictionary;
import types.Type;
import exceptions.MyException;

public class CompStmt implements IStmt {
    private final IStmt first, snd;
    public CompStmt(IStmt f, IStmt s){ first = f; snd = s; }
    @Override public PrgState execute(PrgState state) throws Exception {
        MyIStack<IStmt> stk = state.getStk();
        stk.push(snd);
        stk.push(first);
        return null;
    }

    @Override
    public MyIDictionary<String, Type> typecheck(MyIDictionary<String, Type> typeEnv) throws MyException {
        return snd.typecheck(first.typecheck(typeEnv));
    }

    @Override public String toString(){ return "(" + first + ";" + snd + ")"; }
}