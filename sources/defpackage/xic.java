package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class xic implements Runnable {
    public final byte a;
    public final yic b;
    public final TLObject c;
    public final u71 d;
    public final TLRPC.TL_error e;

    public xic(yic yicVar, TLObject tLObject, u71 u71Var, TLRPC.TL_error tL_error) {
        this.a = (byte) 1;
        this.b = yicVar;
        this.c = tLObject;
        this.d = u71Var;
        this.e = tL_error;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = true;
        TLRPC.TL_error tL_error = this.e;
        TLObject tLObject = this.c;
        u71 u71Var = this.d;
        yic yicVar = this.b;
        switch (b) {
            case 0:
                zic zicVar = yicVar.i;
                if (!(tLObject instanceof TLRPC.TL_boolTrue) || tL_error != null) {
                    zicVar.getClass();
                    z = false;
                }
                u71Var.a(Boolean.valueOf(z));
                zicVar.getClass();
                return;
            case 1:
                zic zicVar2 = yicVar.i;
                boolean z2 = tLObject instanceof TLRPC.Updates;
                if (z2) {
                    lj7.s1(zicVar2.a).Z3((TLRPC.Updates) tLObject, false);
                }
                h51.a(zicVar2.a).b();
                if (!z2 || tL_error != null) {
                    z = false;
                }
                u71Var.a(Boolean.valueOf(z));
                return;
            default:
                zic zicVar3 = yicVar.i;
                if (!(tLObject instanceof TLRPC.TL_boolTrue) || tL_error != null) {
                    zicVar3.getClass();
                    z = false;
                }
                u71Var.a(Boolean.valueOf(z));
                zicVar3.getClass();
                return;
        }
    }

    public xic(yic yicVar, u71 u71Var, TLObject tLObject, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = yicVar;
        this.d = u71Var;
        this.c = tLObject;
        this.e = tL_error;
    }
}
