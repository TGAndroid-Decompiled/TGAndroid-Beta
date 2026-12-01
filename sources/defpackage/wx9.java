package defpackage;

import j$.util.Objects;
public final class wx9 extends ja {
    public final yx9 c;
    public final String d;

    public wx9(int i, String str) {
        super(i, false);
        this.d = str;
        this.c = null;
    }

    public final boolean equals(Object obj) {
        yx9 yx9Var;
        if (this == obj) {
            return true;
        }
        if (obj == null || wx9.class != obj.getClass()) {
            return false;
        }
        wx9 wx9Var = (wx9) obj;
        if (this.a != wx9Var.a) {
            return false;
        }
        String str = this.d;
        if (str != null) {
            return Objects.equals(str, wx9Var.d);
        }
        yx9 yx9Var2 = this.c;
        if (yx9Var2 == null || (yx9Var = wx9Var.c) == null || yx9Var2.d == yx9Var.d) {
            return true;
        }
        return false;
    }

    public wx9(yx9 yx9Var) {
        super(2, false);
        this.c = yx9Var;
    }

    public wx9(int i) {
        super(i, false);
        this.c = null;
    }
}
