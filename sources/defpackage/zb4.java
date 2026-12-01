package defpackage;

import java.util.ArrayList;
public final class zb4 implements Runnable {
    public final byte a;
    public final af b;

    public zb4(af afVar, byte b) {
        this.a = b;
        this.b = afVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        af afVar = this.b;
        switch (b) {
            case 0:
                ((hc4) afVar.c).a(afVar.b, -4, (ArrayList) afVar.d);
                return;
            case 1:
                ((hc4) afVar.c).a(afVar.b, -3, (ArrayList) afVar.d);
                return;
            default:
                ((hc4) afVar.c).a(afVar.b, -4, (ArrayList) afVar.d);
                return;
        }
    }
}
