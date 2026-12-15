package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class zic implements Runnable {
    public final byte a;
    public final ajc b;
    public final TLObject c;
    public final u71 d;
    public final TLRPC.TL_error e;

    public zic(ajc ajcVar, TLObject tLObject, u71 u71Var, TLRPC.TL_error tL_error) {
        this.a = (byte) 1;
        this.b = ajcVar;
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
        ajc ajcVar = this.b;
        switch (b) {
            case 0:
                bjc bjcVar = ajcVar.i;
                if (!(tLObject instanceof TLRPC.TL_boolTrue) || tL_error != null) {
                    bjcVar.getClass();
                    z = false;
                }
                u71Var.a(Boolean.valueOf(z));
                bjcVar.getClass();
                return;
            case 1:
                bjc bjcVar2 = ajcVar.i;
                boolean z2 = tLObject instanceof TLRPC.Updates;
                if (z2) {
                    mj7.s1(bjcVar2.a).Z3((TLRPC.Updates) tLObject, false);
                }
                h51.a(bjcVar2.a).b();
                if (!z2 || tL_error != null) {
                    z = false;
                }
                u71Var.a(Boolean.valueOf(z));
                return;
            default:
                bjc bjcVar3 = ajcVar.i;
                if (!(tLObject instanceof TLRPC.TL_boolTrue) || tL_error != null) {
                    bjcVar3.getClass();
                    z = false;
                }
                u71Var.a(Boolean.valueOf(z));
                bjcVar3.getClass();
                return;
        }
    }

    public zic(ajc ajcVar, u71 u71Var, TLObject tLObject, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = ajcVar;
        this.d = u71Var;
        this.c = tLObject;
        this.e = tL_error;
    }
}
