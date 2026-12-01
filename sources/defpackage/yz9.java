package defpackage;

import j$.util.Objects;
public final class yz9 {
    public static final yz9 b;
    public final bs5 a;

    static {
        qu8 qu8Var = new qu8((byte) 10);
        qu8Var.b = bs5.p(2, 1, 5);
        b = new yz9(qu8Var);
    }

    public yz9(qu8 qu8Var) {
        this.a = (bs5) qu8Var.b;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof yz9) && this.a.equals(((yz9) obj).a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        Boolean bool = Boolean.TRUE;
        return Objects.hash(this.a, null, null, bool, bool, bool, bool, bool);
    }
}
