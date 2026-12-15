package defpackage;

import org.telegram.tgnet.TLRPC;
public final class z24 extends yp {
    public final p54 c;

    public z24(p54 p54Var) {
        this.c = p54Var;
    }

    @Override
    public final int i(int i) {
        p54 p54Var = this.c;
        k54 k54Var = p54Var.A0;
        jg9 adapter = p54Var.E0.getAdapter();
        h54 h54Var = p54Var.z0;
        if (adapter == h54Var) {
            if (i == 0) {
                return h54Var.d;
            }
            if (i == h54Var.s || (h54Var.h.get(i) != null && !(h54Var.h.get(i) instanceof TLRPC.Document))) {
                return h54Var.d;
            }
            return 1;
        } else if (i != k54Var.y && (k54Var.r.get(i) == null || (k54Var.r.get(i) instanceof TLRPC.Document))) {
            return 1;
        } else {
            return h54Var.d;
        }
    }
}
