package statements;
import adt.PrgState;
import adt.MyIDictionary;
import values.Value;
import values.BoolValue;
import expressions.Exp;
import exceptions.MyException;
import types.BoolType;
import types.Type;

public class WhileStmt implements IStmt {
    private final Exp exp;
    private final IStmt stmt;
    public WhileStmt(Exp exp, IStmt stmt) { this.exp = exp; this.stmt = stmt; }
    @Override
    public PrgState execute(PrgState state) throws MyException {
        Value val = exp.eval(state.getSymTable(), state.getHeap());
        if (!val.getType().equals(new BoolType())) throw new MyException("While condition is not boolean");
        if (((BoolValue)val).getVal()) {
            state.getStk().push(this);
            state.getStk().push(stmt);
        }
        return null;
    }

    @Override
    public MyIDictionary<String, Type> typecheck(MyIDictionary<String, Type> typeEnv) throws MyException {
        Type typexp = exp.typecheck(typeEnv);
        if (typexp.equals(new BoolType())) {
            stmt.typecheck(typeEnv.clone());
            return typeEnv;
        } else {
            throw new MyException("The condition of WHILE has not the type bool");
        }
    }

    @Override public String toString() { return "while(" + exp + ") " + stmt; }
}