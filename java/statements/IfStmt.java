package statements;
import adt.PrgState;
import values.Value;
import values.BoolValue;
import adt.MyIStack;
import adt.MyIDictionary;
import types.Type;
import types.BoolType;
import expressions.Exp;
import exceptions.MyException;

public class IfStmt implements IStmt {
    private final Exp exp;
    private final IStmt thenS, elseS;
    public IfStmt(Exp e, IStmt t, IStmt el){ exp = e; thenS = t; elseS = el; }
    @Override public PrgState execute(PrgState state) throws Exception {
        Value cond = exp.eval(state.getSymTable(), state.getHeap());
        if(!cond.getType().toString().equals("bool")) throw new Exception("conditional expr is not a boolean");
        boolean b = ((BoolValue)cond).getVal();
        MyIStack<IStmt> stk = state.getStk();
        if(b) stk.push(thenS); else stk.push(elseS);
        return null;
    }

    @Override
    public MyIDictionary<String, Type> typecheck(MyIDictionary<String, Type> typeEnv) throws MyException {
        Type typexp = exp.typecheck(typeEnv);
        if (typexp.equals(new BoolType())) {
            thenS.typecheck(typeEnv.clone());
            elseS.typecheck(typeEnv.clone());
            return typeEnv;
        } else {
            throw new MyException("The condition of IF has not the type bool");
        }
    }

    @Override public String toString(){ return "(IF(" + exp + ") THEN(" + thenS + ") ELSE(" + elseS + "))"; }
}