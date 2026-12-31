package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
public final class wi1 implements RequestDelegate {
    public final byte a;
    public final ej1 b;

    public wi1(ej1 ej1Var, byte b) {
        this.a = b;
        this.b = ej1Var;
    }

    @Override
    public final void run(TLObject tLObject, jxb jxbVar) {
        byte b = this.a;
        ej1 ej1Var = this.b;
        switch (b) {
            case 0:
                pm.h3(new xi1(ej1Var, tLObject, (byte) 0));
                return;
            case 1:
                if (loa.d(flb.boolTrue, tLObject)) {
                    pm.h3(new vi1(ej1Var, (byte) 5));
                    return;
                }
                return;
            case 2:
                pm.h3(new p11(ej1Var, jxbVar, (byte) 28));
                return;
            default:
                pm.h3(new zv0(ej1Var, jxbVar, tLObject, (byte) 20));
                return;
        }
    }
}
