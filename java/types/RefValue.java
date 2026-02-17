package values;
import types.RefType;
import types.Type;

public class RefValue implements Value {
    private final int address;
    private final Type locationType;

    public RefValue(int address, Type locationType) {
        this.address = address;
        this.locationType = locationType;
    }

    public int getAddr() { return address; }
    public Type getLocationType() { return locationType; }

    @Override
    public Type getType() { return new RefType(locationType); }

    @Override
    public String toString() { return "(" + address + ", " + locationType.toString() + ")"; }

    @Override
    public boolean equals(Object another) {
        if (!(another instanceof RefValue)) return false;
        RefValue cast = (RefValue) another;
        return address == cast.getAddr() && locationType.equals(cast.getLocationType());
    }
}