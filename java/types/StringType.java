package types;

import values.Value;
import values.StringValue;

public class StringType implements Type {
    @Override public boolean equals(Object another){ return another instanceof StringType; }
    @Override public String toString(){ return "string"; }
    @Override public Value defaultValue(){ return new StringValue(""); }
}
