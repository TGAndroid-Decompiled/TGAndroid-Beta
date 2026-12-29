package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class zp1 implements RequestDelegate {
    public final byte a;
    public final yv1 b;
    public final wrb c;
    public final k2d d;

    public zp1(yv1 yv1Var, wrb wrbVar, k2d k2dVar, byte b) {
        this.a = b;
        this.b = yv1Var;
        this.c = wrbVar;
        this.d = k2dVar;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        k2d k2dVar = this.d;
        wrb wrbVar = this.c;
        yv1 yv1Var = this.b;
        switch (b) {
            case 0:
                nm.h3(new eq1(yv1Var, wrbVar, tL_error, k2dVar));
                return;
            default:
                nm.h3(new eq1(yv1Var, tL_error, wrbVar, k2dVar));
                return;
        }
    }
}
