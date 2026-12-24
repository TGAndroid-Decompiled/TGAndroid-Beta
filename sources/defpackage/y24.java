package defpackage;

import org.telegram.tgnet.TLRPC;
public final class y24 extends yp {
    public final n54 c;

    public y24(n54 n54Var) {
        this.c = n54Var;
    }

    @Override
    public final int i(int i) {
        n54 n54Var = this.c;
        i54 i54Var = n54Var.A0;
        gi9 adapter = n54Var.E0.getAdapter();
        f54 f54Var = n54Var.z0;
        if (adapter == f54Var) {
            if (i == 0) {
                return f54Var.d;
            }
            if (i == f54Var.s || (f54Var.h.get(i) != null && !(f54Var.h.get(i) instanceof TLRPC.Document))) {
                return f54Var.d;
            }
            return 1;
        } else if (i != i54Var.y && (i54Var.r.get(i) == null || (i54Var.r.get(i) instanceof TLRPC.Document))) {
            return 1;
        } else {
            return f54Var.d;
        }
    }
}
