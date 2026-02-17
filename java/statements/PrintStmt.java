package statements;
import adt.MyIList;
import adt.PrgState;
import adt.MyIDictionary;
import types.Type;
import values.Value;
import expressions.Exp;
import exceptions.MyException;

public class PrintStmt implements IStmt {
    private final Exp exp;
    public PrintStmt(Exp e){ exp = e; }
    @Override public PrgState execute(PrgState state) throws Exception {
        Value v = exp.eval(state.getSymTable(), state.getHeap());
        MyIList<Value> out = state.getOut();
        out.add(v);
        return null;
    }

    @Override
    public MyIDictionary<String, Type> typecheck(MyIDictionary<String, Type> typeEnv) throws MyException {
        exp.typecheck(typeEnv);
        return typeEnv;
    }

    @Override public String toString(){ return "Print(" + exp + ")"; }
}