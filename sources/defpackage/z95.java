package defpackage;

import org.telegram.tgnet.TLRPC;
public final class z95 implements iic {
    public final byte a;
    public final dd5 b;

    public z95(dd5 dd5Var, byte b) {
        this.a = b;
        this.b = dd5Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        dd5 dd5Var = this.b;
        TLRPC.Updates updates = (TLRPC.Updates) obj;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
        switch (b) {
            case 0:
                if (updates != null) {
                    yg7.s1(dd5Var.j1.a).X3(updates, false);
                } else {
                    dd5Var.getClass();
                }
                ol.d3(new q95(dd5Var, (byte) 8));
                return;
            default:
                if (updates != null) {
                    yg7.s1(dd5Var.j1.a).X3(updates, false);
                    return;
                }
                return;
        }
    }
}
