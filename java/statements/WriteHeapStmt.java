package statements;
import adt.PrgState;
import values.Value;
import values.RefValue;
import expressions.Exp;
import adt.MyIDictionary;
import adt.MyIHeap;
import types.Type;
import types.RefType;
import exceptions.MyException;

public class WriteHeapStmt implements IStmt {
    private final String varName;
    private final Exp exp;
    public WriteHeapStmt(String varName, Exp exp) { this.varName = varName; this.exp = exp; }
    @Override
    public PrgState execute(PrgState state) throws MyException {
        MyIDictionary<String, Value> symTbl = state.getSymTable();
        MyIHeap<Value> heap = state.getHeap();
        if (!symTbl.isDefined(varName)) throw new MyException("Variable " + varName + " not defined");
        Value varVal;
        try { varVal = symTbl.lookup(varName); } catch (Exception e) { throw new MyException(e.getMessage()); }
        if (!(varVal instanceof RefValue)) throw new MyException("Variable " + varName + " not a RefType");
        int address = ((RefValue)varVal).getAddr();
        if (!heap.containsKey(address)) throw new MyException("Address " + address + " not in Heap");
        Value evaluated = exp.eval(symTbl, heap);
        if (!evaluated.getType().equals(((RefValue)varVal).getLocationType())) throw new MyException("Type mismatch for Heap Write");
        heap.update(address, evaluated);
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
        if (typevar instanceof RefType) {
            RefType reft = (RefType) typevar;
            if (typexp.equals(reft.getInner())) {
                return typeEnv;
            } else throw new MyException("WriteHeap: Type mismatch");
        } else throw new MyException("WriteHeap: Variable not of RefType");
    }

    @Override public String toString() { return "wH(" + varName + ", " + exp + ")"; }
}