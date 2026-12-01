package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ydc implements Runnable {
    public final byte a;
    public final zdc b;
    public final TLObject c;
    public final u61 d;
    public final TLRPC.TL_error e;

    public ydc(zdc zdcVar, TLObject tLObject, u61 u61Var, TLRPC.TL_error tL_error) {
        this.a = (byte) 1;
        this.b = zdcVar;
        this.c = tLObject;
        this.d = u61Var;
        this.e = tL_error;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = true;
        TLRPC.TL_error tL_error = this.e;
        TLObject tLObject = this.c;
        u61 u61Var = this.d;
        zdc zdcVar = this.b;
        switch (b) {
            case 0:
                aec aecVar = zdcVar.i;
                if (!(tLObject instanceof TLRPC.TL_boolTrue) || tL_error != null) {
                    aecVar.getClass();
                    z = false;
                }
                u61Var.a(Boolean.valueOf(z));
                aecVar.getClass();
                return;
            case 1:
                aec aecVar2 = zdcVar.i;
                boolean z2 = tLObject instanceof TLRPC.Updates;
                if (z2) {
                    fg7.s1(aecVar2.a).Y3((TLRPC.Updates) tLObject, false);
                }
                k41.a(aecVar2.a).b();
                if (!z2 || tL_error != null) {
                    z = false;
                }
                u61Var.a(Boolean.valueOf(z));
                return;
            default:
                aec aecVar3 = zdcVar.i;
                if (!(tLObject instanceof TLRPC.TL_boolTrue) || tL_error != null) {
                    aecVar3.getClass();
                    z = false;
                }
                u61Var.a(Boolean.valueOf(z));
                aecVar3.getClass();
                return;
        }
    }

    public ydc(zdc zdcVar, u61 u61Var, TLObject tLObject, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = zdcVar;
        this.d = u61Var;
        this.c = tLObject;
        this.e = tL_error;
    }
}
