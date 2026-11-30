package defpackage;

import java.io.Serializable;
public final class wp2 extends hx7 implements Serializable {
    public final p03 a;

    public wp2(p03 p03Var) {
        this.a = p03Var;
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        return this.a.compare(obj, obj2);
    }

    @Override
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof wp2) && this.a == ((wp2) obj).a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return this.a.toString();
    }
}
