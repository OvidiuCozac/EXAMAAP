package statements;
import adt.PrgState;
import values.Value;
import adt.MyIDictionary;
import types.Type;
import expressions.Exp;
import exceptions.MyException;

public class AssignStmt implements IStmt {
    private final String id;
    private final Exp exp;
    public AssignStmt(String id, Exp e){ this.id = id; this.exp = e; }
    @Override
    public PrgState execute(PrgState state) throws Exception {
        MyIDictionary<String, Value> symTbl = state.getSymTable();
        if(!symTbl.isDefined(id)) throw new Exception("Variable " + id + " is not declared");
        Value val = exp.eval(symTbl, state.getHeap());
        Value existing = symTbl.lookup(id);
        if(!val.getType().equals(existing.getType())) throw new Exception("Type mismatch for " + id);
        symTbl.update(id, val);
        return null;
    }

    @Override
    public MyIDictionary<String, Type> typecheck(MyIDictionary<String, Type> typeEnv) throws MyException {
        Type typevar;
        try {
            typevar = typeEnv.lookup(id);
        } catch (Exception e) {
            throw new MyException(e.getMessage());
        }
        Type typexp = exp.typecheck(typeEnv);
        if (typevar.equals(typexp))
            return typeEnv;
        else
            throw new MyException("Assignment: right hand side and left hand side have different types");
    }

    @Override public String toString(){ return id + " = " + exp; }
}