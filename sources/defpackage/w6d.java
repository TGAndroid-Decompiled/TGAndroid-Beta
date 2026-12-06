package defpackage;

import org.telegram.tgnet.ConnectionsManager;
public final class w6d implements Runnable {
    public final byte a;
    public final z6d b;
    public final y6d c;

    public w6d(z6d z6dVar, y6d y6dVar, byte b) {
        this.a = b;
        this.b = z6dVar;
        this.c = y6dVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        y6d y6dVar = this.c;
        z6d z6dVar = this.b;
        switch (b) {
            case 0:
                if (((y6d) z6dVar.c) == y6dVar) {
                    z6dVar.d = null;
                    z6dVar.m(y6dVar);
                    return;
                }
                return;
            case 1:
                if (((y6d) z6dVar.c) == y6dVar) {
                    w6d w6dVar = (w6d) z6dVar.d;
                    if (w6dVar != null) {
                        ul.r(w6dVar);
                        z6dVar.d = null;
                    }
                    int i = y6dVar.d;
                    if (i == 0) {
                        z6dVar.m(y6dVar);
                        return;
                    }
                    w6d w6dVar2 = new w6d(z6dVar, y6dVar, (byte) 2);
                    z6dVar.e = w6dVar2;
                    ul.f3(w6dVar2, 20000L);
                    gf1 gf1Var = y6dVar.a;
                    ((ConnectionsManager) gf1Var.b).checkWebProxyInternal(y6dVar.b, i, new x6d(z6dVar, y6dVar));
                    return;
                }
                return;
            default:
                if (((y6d) z6dVar.c) == y6dVar) {
                    z6dVar.e = null;
                    z6dVar.m(y6dVar);
                    return;
                }
                return;
        }
    }
}
