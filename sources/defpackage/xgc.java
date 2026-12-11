package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class xgc implements Runnable {
    public final byte a;
    public final ygc b;
    public final TLObject c;
    public final r71 d;
    public final TLRPC.TL_error e;

    public xgc(ygc ygcVar, TLObject tLObject, r71 r71Var, TLRPC.TL_error tL_error) {
        this.a = (byte) 1;
        this.b = ygcVar;
        this.c = tLObject;
        this.d = r71Var;
        this.e = tL_error;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = true;
        TLRPC.TL_error tL_error = this.e;
        TLObject tLObject = this.c;
        r71 r71Var = this.d;
        ygc ygcVar = this.b;
        switch (b) {
            case 0:
                zgc zgcVar = ygcVar.i;
                if (!(tLObject instanceof TLRPC.TL_boolTrue) || tL_error != null) {
                    zgcVar.getClass();
                    z = false;
                }
                r71Var.a(Boolean.valueOf(z));
                zgcVar.getClass();
                return;
            case 1:
                zgc zgcVar2 = ygcVar.i;
                boolean z2 = tLObject instanceof TLRPC.Updates;
                if (z2) {
                    li7.s1(zgcVar2.a).Z3((TLRPC.Updates) tLObject, false);
                }
                h51.a(zgcVar2.a).b();
                if (!z2 || tL_error != null) {
                    z = false;
                }
                r71Var.a(Boolean.valueOf(z));
                return;
            default:
                zgc zgcVar3 = ygcVar.i;
                if (!(tLObject instanceof TLRPC.TL_boolTrue) || tL_error != null) {
                    zgcVar3.getClass();
                    z = false;
                }
                r71Var.a(Boolean.valueOf(z));
                zgcVar3.getClass();
                return;
        }
    }

    public xgc(ygc ygcVar, r71 r71Var, TLObject tLObject, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = ygcVar;
        this.d = r71Var;
        this.c = tLObject;
        this.e = tL_error;
    }
}
