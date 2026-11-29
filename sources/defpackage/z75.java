package defpackage;

import org.telegram.tgnet.TLRPC;
public final class z75 implements kfc {
    public final byte a;
    public final db5 b;

    public z75(db5 db5Var, byte b) {
        this.a = b;
        this.b = db5Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        db5 db5Var = this.b;
        TLRPC.Updates updates = (TLRPC.Updates) obj;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
        switch (b) {
            case 0:
                if (updates != null) {
                    ye7.t1(db5Var.n1.a).Z3(updates, false);
                } else {
                    db5Var.getClass();
                }
                hm.c3(new r75(db5Var, (byte) 8));
                return;
            default:
                if (updates != null) {
                    ye7.t1(db5Var.n1.a).Z3(updates, false);
                    return;
                }
                return;
        }
    }
}
