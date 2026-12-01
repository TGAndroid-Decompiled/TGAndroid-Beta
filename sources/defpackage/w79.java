package defpackage;

import org.telegram.tgnet.TLObject;
public final class w79 implements Runnable {
    public final byte a;
    public final g89 b;
    public final TLObject c;

    public w79(g89 g89Var, TLObject tLObject, byte b) {
        this.a = b;
        this.b = g89Var;
        this.c = tLObject;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.c;
        g89 g89Var = this.b;
        switch (b) {
            case 0:
                or7.f(g89Var.b).d(new w79(g89Var, tLObject, (byte) 1));
                return;
            default:
                g89Var.b(tLObject);
                return;
        }
    }
}
