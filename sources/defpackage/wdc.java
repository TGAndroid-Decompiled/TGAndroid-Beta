package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class wdc implements Runnable {
    public final byte a;
    public final xdc b;
    public final TLObject c;
    public final u61 d;
    public final TLRPC.TL_error e;

    public wdc(xdc xdcVar, TLObject tLObject, u61 u61Var, TLRPC.TL_error tL_error) {
        this.a = (byte) 1;
        this.b = xdcVar;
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
        xdc xdcVar = this.b;
        switch (b) {
            case 0:
                ydc ydcVar = xdcVar.i;
                if (!(tLObject instanceof TLRPC.TL_boolTrue) || tL_error != null) {
                    ydcVar.getClass();
                    z = false;
                }
                u61Var.a(Boolean.valueOf(z));
                ydcVar.getClass();
                return;
            case 1:
                ydc ydcVar2 = xdcVar.i;
                boolean z2 = tLObject instanceof TLRPC.Updates;
                if (z2) {
                    fg7.s1(ydcVar2.a).Y3((TLRPC.Updates) tLObject, false);
                }
                k41.a(ydcVar2.a).b();
                if (!z2 || tL_error != null) {
                    z = false;
                }
                u61Var.a(Boolean.valueOf(z));
                return;
            default:
                ydc ydcVar3 = xdcVar.i;
                if (!(tLObject instanceof TLRPC.TL_boolTrue) || tL_error != null) {
                    ydcVar3.getClass();
                    z = false;
                }
                u61Var.a(Boolean.valueOf(z));
                ydcVar3.getClass();
                return;
        }
    }

    public wdc(xdc xdcVar, u61 u61Var, TLObject tLObject, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = xdcVar;
        this.d = u61Var;
        this.c = tLObject;
        this.e = tL_error;
    }
}
