package defpackage;

import j$.util.Objects;
public final class zx9 extends ja {
    public final by9 c;
    public final String d;

    public zx9(int i, String str) {
        super(i, false);
        this.d = str;
        this.c = null;
    }

    public final boolean equals(Object obj) {
        by9 by9Var;
        if (this == obj) {
            return true;
        }
        if (obj == null || zx9.class != obj.getClass()) {
            return false;
        }
        zx9 zx9Var = (zx9) obj;
        if (this.a != zx9Var.a) {
            return false;
        }
        String str = this.d;
        if (str != null) {
            return Objects.equals(str, zx9Var.d);
        }
        by9 by9Var2 = this.c;
        if (by9Var2 == null || (by9Var = zx9Var.c) == null || by9Var2.d == by9Var.d) {
            return true;
        }
        return false;
    }

    public zx9(by9 by9Var) {
        super(2, false);
        this.c = by9Var;
    }

    public zx9(int i) {
        super(i, false);
        this.c = null;
    }
}
