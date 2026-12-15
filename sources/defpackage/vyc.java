package defpackage;

import java.util.Arrays;
public final class vyc implements xo {
    public final byte a;

    public vyc(l10 l10Var) {
        this.a = l10Var.a;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof vyc) && x5f.a(Integer.valueOf(this.a), Integer.valueOf(((vyc) obj).a)) && x5f.a(1, 1) && x5f.a(null, null)) {
            Boolean bool = Boolean.TRUE;
            if (x5f.a(bool, bool)) {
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
