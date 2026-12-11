package defpackage;

import java.util.ArrayList;
public final class z0a implements Runnable {
    public final byte a;
    public final b1a b;

    public z0a(b1a b1aVar, byte b) {
        this.a = b;
        this.b = b1aVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        b1a b1aVar = this.b;
        switch (b) {
            case 0:
                b1aVar.o = false;
                b1aVar.l = false;
                return;
            case 1:
                b1aVar.o = false;
                return;
            case 2:
                b1aVar.k();
                return;
            case 3:
                b1aVar.g(false);
                return;
            default:
                if (!b1aVar.o) {
                    b1aVar.o = true;
                    ArrayList arrayList = new ArrayList(b1aVar.j);
                    zk7 a0 = zk7.a0(b1aVar.a);
                    a0.a.b(new ep9(b1aVar, a0, arrayList, (byte) 9));
                    return;
                }
                return;
        }
    }
}
