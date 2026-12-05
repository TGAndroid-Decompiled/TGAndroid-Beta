package defpackage;

import java.util.HashMap;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.o;
public final class zt implements RequestDelegate {
    public final byte a = 1;
    public final long b;
    public final int c;
    public final nt7 d;

    public zt(kh7 kh7Var, long j, int i) {
        this.d = kh7Var;
        this.b = j;
        this.c = i;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        nt7 nt7Var = this.d;
        switch (b) {
            case 0:
                pl.e3(new fc7((o) nt7Var, tLObject, this.c, this.b, (byte) 2));
                return;
            default:
                kh7 kh7Var = (kh7) nt7Var;
                HashMap hashMap = kh7Var.k5;
                hashMap.remove(this.b + "_" + this.c);
                if (tL_error == null && tLObject != null) {
                    kh7Var.Z3((TLRPC.Updates) tLObject, false);
                    return;
                }
                return;
        }
    }

    public zt(o oVar, int i, long j) {
        this.d = oVar;
        this.c = i;
        this.b = j;
    }
}
