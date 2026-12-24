package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ytc implements Runnable {
    public final byte a;
    public final ztc b;
    public final TLObject c;
    public final l91 d;
    public final TLRPC.TL_error e;

    public ytc(ztc ztcVar, TLObject tLObject, l91 l91Var, TLRPC.TL_error tL_error) {
        this.a = (byte) 1;
        this.b = ztcVar;
        this.c = tLObject;
        this.d = l91Var;
        this.e = tL_error;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = true;
        TLRPC.TL_error tL_error = this.e;
        TLObject tLObject = this.c;
        l91 l91Var = this.d;
        ztc ztcVar = this.b;
        switch (b) {
            case 0:
                auc aucVar = ztcVar.i;
                if (!(tLObject instanceof TLRPC.TL_boolTrue) || tL_error != null) {
                    aucVar.getClass();
                    z = false;
                }
                l91Var.a(Boolean.valueOf(z));
                aucVar.getClass();
                return;
            case 1:
                auc aucVar2 = ztcVar.i;
                boolean z2 = tLObject instanceof TLRPC.Updates;
                if (z2) {
                    pq7.v1(aucVar2.a).d4((TLRPC.Updates) tLObject, false);
                }
                y61.a(aucVar2.a).b();
                if (!z2 || tL_error != null) {
                    z = false;
                }
                l91Var.a(Boolean.valueOf(z));
                return;
            default:
                auc aucVar3 = ztcVar.i;
                if (!(tLObject instanceof TLRPC.TL_boolTrue) || tL_error != null) {
                    aucVar3.getClass();
                    z = false;
                }
                l91Var.a(Boolean.valueOf(z));
                aucVar3.getClass();
                return;
        }
    }

    public ytc(ztc ztcVar, l91 l91Var, TLObject tLObject, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = ztcVar;
        this.d = l91Var;
        this.c = tLObject;
        this.e = tL_error;
    }
}
