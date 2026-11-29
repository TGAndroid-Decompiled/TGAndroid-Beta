package defpackage;

import j$.util.Objects;
public final class xx9 {
    public static final xx9 b;
    public final wq5 a;

    static {
        e29 e29Var = new e29((byte) 8);
        e29Var.b = wq5.p(2, 1, 5);
        b = new xx9(e29Var);
    }

    public xx9(e29 e29Var) {
        this.a = (wq5) e29Var.b;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof xx9) && this.a.equals(((xx9) obj).a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        Boolean bool = Boolean.TRUE;
        return Objects.hash(this.a, null, null, bool, bool, bool, bool, bool);
    }
}
