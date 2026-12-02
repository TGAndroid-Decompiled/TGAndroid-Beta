package defpackage;

import java.util.Arrays;
public final class vuc implements jo {
    public final byte a;

    public vuc(b10 b10Var) {
        this.a = b10Var.a;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof vuc) && q1f.a(Integer.valueOf(this.a), Integer.valueOf(((vuc) obj).a)) && q1f.a(1, 1) && q1f.a(null, null)) {
            Boolean bool = Boolean.TRUE;
            if (q1f.a(bool, bool)) {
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
