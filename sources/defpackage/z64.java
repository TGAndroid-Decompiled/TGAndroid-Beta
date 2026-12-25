package defpackage;

import org.telegram.tgnet.TLRPC;
public final class z64 extends zq {
    public final n94 c;

    public z64(n94 n94Var) {
        this.c = n94Var;
    }

    @Override
    public final int i(int i) {
        n94 n94Var = this.c;
        i94 i94Var = n94Var.D0;
        zn9 adapter = n94Var.H0.getAdapter();
        f94 f94Var = n94Var.C0;
        if (adapter == f94Var) {
            if (i == 0) {
                return f94Var.d;
            }
            if (i == f94Var.s || (f94Var.h.get(i) != null && !(f94Var.h.get(i) instanceof TLRPC.Document))) {
                return f94Var.d;
            }
            return 1;
        } else if (i != i94Var.y && (i94Var.r.get(i) == null || (i94Var.r.get(i) instanceof TLRPC.Document))) {
            return 1;
        } else {
            return f94Var.d;
        }
    }
}
