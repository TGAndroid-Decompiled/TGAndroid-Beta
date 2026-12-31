package defpackage;

import java.util.HashMap;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.l;
public final class xu implements RequestDelegate {
    public final byte a = 1;
    public final long b;
    public final int c;
    public final ss7 d;

    public xu(gg7 gg7Var, long j, int i) {
        this.d = gg7Var;
        this.b = j;
        this.c = i;
    }

    @Override
    public final void run(TLObject tLObject, jxb jxbVar) {
        byte b = this.a;
        ss7 ss7Var = this.d;
        switch (b) {
            case 0:
                pm.h3(new bb7((l) ss7Var, tLObject, this.c, this.b, (byte) 2));
                return;
            default:
                gg7 gg7Var = (gg7) ss7Var;
                HashMap hashMap = gg7Var.q5;
                hashMap.remove(this.b + "_" + this.c);
                if (jxbVar == null && tLObject != null) {
                    gg7Var.d4((g8d) tLObject, false);
                    return;
                }
                return;
        }
    }

    public xu(l lVar, int i, long j) {
        this.d = lVar;
        this.c = i;
        this.b = j;
    }
}
