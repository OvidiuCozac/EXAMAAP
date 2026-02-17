package types;

import values.Value;

public interface Type {
    boolean equals(Object another);
    String toString();
    Value defaultValue(); // new
}
