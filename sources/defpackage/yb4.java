package defpackage;

import java.util.ArrayList;
public final class yb4 implements Runnable {
    public final byte a;
    public final af b;

    public yb4(af afVar, byte b) {
        this.a = b;
        this.b = afVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        af afVar = this.b;
        switch (b) {
            case 0:
                ((gc4) afVar.c).a(afVar.b, -4, (ArrayList) afVar.d);
                return;
            case 1:
                ((gc4) afVar.c).a(afVar.b, -3, (ArrayList) afVar.d);
                return;
            default:
                ((gc4) afVar.c).a(afVar.b, -4, (ArrayList) afVar.d);
                return;
        }
    }
}
