package defpackage;

import j$.util.Objects;
public final class vz9 {
    public static final vz9 b;
    public final as5 a;

    static {
        nu8 nu8Var = new nu8((byte) 10);
        nu8Var.b = as5.p(2, 1, 5);
        b = new vz9(nu8Var);
    }

    public vz9(nu8 nu8Var) {
        this.a = (as5) nu8Var.b;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof vz9) && this.a.equals(((vz9) obj).a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        Boolean bool = Boolean.TRUE;
        return Objects.hash(this.a, null, null, bool, bool, bool, bool, bool);
    }
}
