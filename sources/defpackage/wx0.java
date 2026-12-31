package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
public final class wx0 implements RequestDelegate {
    public final byte a;
    public final xx0 b;

    public wx0(xx0 xx0Var, byte b) {
        this.a = b;
        this.b = xx0Var;
    }

    @Override
    public final void run(TLObject tLObject, jxb jxbVar) {
        byte b = this.a;
        xx0 xx0Var = this.b;
        switch (b) {
            case 0:
                cy0 cy0Var = xx0Var.d;
                if (tLObject instanceof l8d) {
                    gg7.w1(cy0Var.L).d4((l8d) tLObject, false);
                }
                pm.h3(new bx0(cy0Var, (byte) 16));
                return;
            default:
                pm.h3(new zv0(xx0Var, tLObject, jxbVar, (byte) 2));
                return;
        }
    }
}
