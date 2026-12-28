package defpackage;

import java.util.Arrays;
public final class ylf implements jp {
    public final byte a;

    public ylf(z10 z10Var) {
        this.a = z10Var.a;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof ylf) && tth.a(Integer.valueOf(this.a), Integer.valueOf(((ylf) obj).a)) && tth.a(1, 1) && tth.a(null, null)) {
            Boolean bool = Boolean.TRUE;
            if (tth.a(bool, bool)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.a), 1, null, Boolean.TRUE});
    }
}
