package defpackage;

import org.telegram.tgnet.TLRPC;
public final class y24 extends yp {
    public final o54 c;

    public y24(o54 o54Var) {
        this.c = o54Var;
    }

    @Override
    public final int i(int i) {
        o54 o54Var = this.c;
        j54 j54Var = o54Var.A0;
        ig9 adapter = o54Var.E0.getAdapter();
        g54 g54Var = o54Var.z0;
        if (adapter == g54Var) {
            if (i == 0) {
                return g54Var.d;
            }
            if (i == g54Var.s || (g54Var.h.get(i) != null && !(g54Var.h.get(i) instanceof TLRPC.Document))) {
                return g54Var.d;
            }
            return 1;
        } else if (i != j54Var.y && (j54Var.r.get(i) == null || (j54Var.r.get(i) instanceof TLRPC.Document))) {
            return 1;
        } else {
            return g54Var.d;
        }
    }
}
