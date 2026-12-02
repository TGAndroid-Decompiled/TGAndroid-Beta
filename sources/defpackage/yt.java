package defpackage;

import java.util.HashMap;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.o;
public final class yt implements RequestDelegate {
    public final byte a = 0;
    public final long b;
    public final int c;
    public final as7 d;

    public yt(zg7 zg7Var, long j, int i) {
        this.d = zg7Var;
        this.b = j;
        this.c = i;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        as7 as7Var = this.d;
        switch (b) {
            case 0:
                ol.d3(new ub7((o) as7Var, tLObject, this.c, this.b, (byte) 2));
                return;
            default:
                zg7 zg7Var = (zg7) as7Var;
                HashMap hashMap = zg7Var.i5;
                hashMap.remove(this.b + "_" + this.c);
                if (tL_error == null && tLObject != null) {
                    zg7Var.X3((TLRPC.Updates) tLObject, false);
                    return;
                }
                return;
        }
    }

    public yt(o oVar, int i, long j) {
        this.d = oVar;
        this.c = i;
        this.b = j;
    }
}
