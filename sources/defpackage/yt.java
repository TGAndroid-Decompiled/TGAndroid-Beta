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
    public final zr7 d;

    public yt(yg7 yg7Var, long j, int i) {
        this.d = yg7Var;
        this.b = j;
        this.c = i;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        zr7 zr7Var = this.d;
        switch (b) {
            case 0:
                ol.d3(new tb7((o) zr7Var, tLObject, this.c, this.b, (byte) 2));
                return;
            default:
                yg7 yg7Var = (yg7) zr7Var;
                HashMap hashMap = yg7Var.i5;
                hashMap.remove(this.b + "_" + this.c);
                if (tL_error == null && tLObject != null) {
                    yg7Var.X3((TLRPC.Updates) tLObject, false);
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
