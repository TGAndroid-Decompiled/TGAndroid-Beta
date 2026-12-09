package defpackage;

import java.util.AbstractList;
import java.util.ArrayList;
public final class xt6 {
    public final int a;
    public final boolean b;
    public final String c;
    public final hu6 d;
    public final AbstractList e;
    public final uw4 f;
    public final tm4 g;

    public xt6(uw4 uw4Var, tm4 tm4Var) {
        boolean z;
        hu6 hu6Var;
        this.a = uw4Var.b;
        this.c = uw4Var.c;
        if (uw4Var.a == 2) {
            z = true;
        } else {
            z = false;
        }
        this.b = z;
        xw4 xw4Var = uw4Var.d;
        if (xw4Var != null) {
            hu6Var = tm4Var.S(xw4Var);
        } else {
            hu6Var = null;
        }
        this.d = hu6Var;
        this.e = new ox4(uw4Var.e, tm4Var);
        this.f = uw4Var;
        this.g = tm4Var;
    }

    public xt6() {
        this.a = -1;
        this.c = null;
        this.d = null;
        this.e = new ArrayList();
        this.f = null;
        this.g = null;
    }
}
