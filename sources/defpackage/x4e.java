package defpackage;

import java.io.Serializable;
import java.util.Arrays;
public final class x4e implements Serializable {
    public final Object a;

    public x4e(Object obj) {
        this.a = obj;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof x4e) {
            return frf.a(this.a, ((x4e) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }

    public final String toString() {
        return ny6.m("Suppliers.ofInstance(", this.a.toString(), ")");
    }
}
