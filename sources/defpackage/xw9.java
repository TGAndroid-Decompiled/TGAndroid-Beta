package defpackage;

import j$.util.Objects;
public final class xw9 extends ka {
    public final zw9 c;
    public final String d;

    public xw9(int i, String str) {
        super(i, false);
        this.d = str;
        this.c = null;
    }

    public final boolean equals(Object obj) {
        zw9 zw9Var;
        if (this == obj) {
            return true;
        }
        if (obj == null || xw9.class != obj.getClass()) {
            return false;
        }
        xw9 xw9Var = (xw9) obj;
        if (this.a != xw9Var.a) {
            return false;
        }
        String str = this.d;
        if (str != null) {
            return Objects.equals(str, xw9Var.d);
        }
        zw9 zw9Var2 = this.c;
        if (zw9Var2 == null || (zw9Var = xw9Var.c) == null || zw9Var2.d == zw9Var.d) {
            return true;
        }
        return false;
    }

    public xw9(zw9 zw9Var) {
        super(2, false);
        this.c = zw9Var;
    }

    public xw9(int i) {
        super(i, false);
        this.c = null;
    }
}
