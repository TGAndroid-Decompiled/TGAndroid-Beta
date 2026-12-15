package defpackage;

import j$.util.Objects;
public final class z3a {
    public static final z3a b;
    public final iv5 a;

    static {
        uz8 uz8Var = new uz8((byte) 10);
        uz8Var.b = iv5.p(2, 1, 5);
        b = new z3a(uz8Var);
    }

    public z3a(uz8 uz8Var) {
        this.a = (iv5) uz8Var.b;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof z3a) && this.a.equals(((z3a) obj).a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        Boolean bool = Boolean.TRUE;
        return Objects.hash(this.a, null, null, bool, bool, bool, bool, bool);
    }
}
