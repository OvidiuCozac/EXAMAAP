package statements;
import adt.PrgState;
import values.Value;
import values.RefValue;
import types.RefType;
import types.Type;
import expressions.Exp;
import adt.MyIDictionary;
import adt.MyIHeap;
import exceptions.MyException;

public class NewStmt implements IStmt {
    private final String varName;
    private final Exp exp;
    public NewStmt(String varName, Exp exp) { this.varName = varName; this.exp = exp; }
    @Override
    public PrgState execute(PrgState state) throws Exception {
        MyIDictionary<String, Value> symTbl = state.getSymTable();
        MyIHeap<Value> heap = state.getHeap();
        if (!symTbl.isDefined(varName)) throw new MyException("Variable " + varName + " not in symTable");
        Value varVal = symTbl.lookup(varName);
        if (!(varVal.getType() instanceof RefType)) throw new MyException("Variable " + varName + " is not of RefType");
        Value evaluated = exp.eval(symTbl, heap);
        Type locationType = ((RefValue)varVal).getLocationType();
        if (!evaluated.getType().equals(locationType)) throw new MyException("Type mismatch");
        int newPosition = heap.allocate(evaluated);
        symTbl.update(varName, new RefValue(newPosition, locationType));
        return null;
    }

    @Override
    public MyIDictionary<String, Type> typecheck(MyIDictionary<String, Type> typeEnv) throws MyException {
        Type typevar;
        try {
            typevar = typeEnv.lookup(varName);
        } catch (Exception e) {
            throw new MyException(e.getMessage());
        }
        Type typexp = exp.typecheck(typeEnv);
        if (typevar.equals(new RefType(typexp)))
            return typeEnv;
        else
            throw new MyException("NEW stmt: right hand side and left hand side have different types");
    }

    @Override public String toString() { return "new(" + varName + ", " + exp + ")"; }
}