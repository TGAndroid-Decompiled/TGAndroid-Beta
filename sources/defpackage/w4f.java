package defpackage;

import org.telegram.tgnet.TLRPC;
public final class w4f implements qhe {
    public final byte a;
    public final x4f b;

    public w4f(x4f x4fVar, byte b) {
        this.a = b;
        this.b = x4fVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        x4f x4fVar = this.b;
        z4f z4fVar = (z4f) obj;
        switch (b) {
            case 0:
                x4fVar.l = null;
                x4fVar.i = true;
                TLRPC.TL_webPage tL_webPage = x4fVar.j;
                if (tL_webPage != null) {
                    z4f.o(tL_webPage);
                }
                x4fVar.j = z4fVar.c;
                x4fVar.c();
                return;
            default:
                x4fVar.l = null;
                x4fVar.i = true;
                TLRPC.TL_webPage tL_webPage2 = x4fVar.j;
                if (tL_webPage2 != null) {
                    z4f.o(tL_webPage2);
                }
                x4fVar.j = z4fVar.c;
                x4fVar.c();
                return;
        }
    }
}
