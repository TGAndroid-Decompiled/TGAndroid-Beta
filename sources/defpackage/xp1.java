package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class xp1 implements RequestDelegate {
    public final byte a;
    public final yv1 b;
    public final ppb c;
    public final qzc d;

    public xp1(yv1 yv1Var, ppb ppbVar, qzc qzcVar, byte b) {
        this.a = b;
        this.b = yv1Var;
        this.c = ppbVar;
        this.d = qzcVar;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        qzc qzcVar = this.d;
        ppb ppbVar = this.c;
        yv1 yv1Var = this.b;
        switch (b) {
            case 0:
                nm.h3(new dq1(yv1Var, ppbVar, tL_error, qzcVar));
                return;
            default:
                nm.h3(new dq1(yv1Var, tL_error, ppbVar, qzcVar));
                return;
        }
    }
}
