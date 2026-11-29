package defpackage;

import j$.util.Objects;
public final class zv9 extends ka {
    public final bw9 c;
    public final String d;

    public zv9(int i, String str) {
        super(i, false);
        this.d = str;
        this.c = null;
    }

    public final boolean equals(Object obj) {
        bw9 bw9Var;
        if (this == obj) {
            return true;
        }
        if (obj == null || zv9.class != obj.getClass()) {
            return false;
        }
        zv9 zv9Var = (zv9) obj;
        if (this.a != zv9Var.a) {
            return false;
        }
        String str = this.d;
        if (str != null) {
            return Objects.equals(str, zv9Var.d);
        }
        bw9 bw9Var2 = this.c;
        if (bw9Var2 == null || (bw9Var = zv9Var.c) == null || bw9Var2.d == bw9Var.d) {
            return true;
        }
        return false;
    }

    public zv9(bw9 bw9Var) {
        super(2, false);
        this.c = bw9Var;
    }

    public zv9(int i) {
        super(i, false);
        this.c = null;
    }
}
