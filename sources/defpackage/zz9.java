package defpackage;

import j$.util.Objects;
public final class zz9 {
    public static final zz9 b;
    public final as5 a;

    static {
        ru8 ru8Var = new ru8((byte) 10);
        ru8Var.b = as5.p(2, 1, 5);
        b = new zz9(ru8Var);
    }

    public zz9(ru8 ru8Var) {
        this.a = (as5) ru8Var.b;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof zz9) && this.a.equals(((zz9) obj).a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        Boolean bool = Boolean.TRUE;
        return Objects.hash(this.a, null, null, bool, bool, bool, bool, bool);
    }
}
