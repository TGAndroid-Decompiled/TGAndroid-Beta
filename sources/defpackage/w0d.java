package defpackage;

import org.telegram.tgnet.TLRPC;
public final class w0d implements rfc {
    public final byte a;
    public final x0d b;

    public w0d(x0d x0dVar, byte b) {
        this.a = b;
        this.b = x0dVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        x0d x0dVar = this.b;
        z0d z0dVar = (z0d) obj;
        switch (b) {
            case 0:
                x0dVar.l = null;
                x0dVar.i = true;
                TLRPC.TL_webPage tL_webPage = x0dVar.j;
                if (tL_webPage != null) {
                    z0d.o(tL_webPage);
                }
                x0dVar.j = z0dVar.c;
                x0dVar.c();
                return;
            default:
                x0dVar.l = null;
                x0dVar.i = true;
                TLRPC.TL_webPage tL_webPage2 = x0dVar.j;
                if (tL_webPage2 != null) {
                    z0d.o(tL_webPage2);
                }
                x0dVar.j = z0dVar.c;
                x0dVar.c();
                return;
        }
    }
}
