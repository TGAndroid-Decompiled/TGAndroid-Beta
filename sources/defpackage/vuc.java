package defpackage;

import java.util.Arrays;
public final class vuc implements ko {
    public final byte a;

    public vuc(c10 c10Var) {
        this.a = c10Var.a;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof vuc) && p1f.a(Integer.valueOf(this.a), Integer.valueOf(((vuc) obj).a)) && p1f.a(1, 1) && p1f.a(null, null)) {
            Boolean bool = Boolean.TRUE;
            if (p1f.a(bool, bool)) {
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
