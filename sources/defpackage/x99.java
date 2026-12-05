package defpackage;

import org.telegram.tgnet.TLObject;
public final class x99 implements Runnable {
    public final byte a;
    public final ga9 b;
    public final TLObject c;

    public x99(ga9 ga9Var, TLObject tLObject, byte b) {
        this.a = b;
        this.b = ga9Var;
        this.c = tLObject;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.c;
        ga9 ga9Var = this.b;
        switch (b) {
            case 0:
                rt7.f(ga9Var.b).d(new x99(ga9Var, tLObject, (byte) 1));
                return;
            default:
                ga9Var.b(tLObject);
                return;
        }
    }
}
