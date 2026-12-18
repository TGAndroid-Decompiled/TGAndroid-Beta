package defpackage;

import java.util.ArrayList;
public final class z9a implements Runnable {
    public final byte a;
    public final caa b;

    public z9a(caa caaVar, byte b) {
        this.a = b;
        this.b = caaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        caa caaVar = this.b;
        switch (b) {
            case 0:
                caaVar.o = false;
                caaVar.l = false;
                return;
            case 1:
                caaVar.o = false;
                return;
            case 2:
                caaVar.k();
                return;
            case 3:
                caaVar.g(false);
                return;
            default:
                if (!caaVar.o) {
                    caaVar.o = true;
                    ArrayList arrayList = new ArrayList(caaVar.j);
                    sr7 a0 = sr7.a0(caaVar.a);
                    a0.a.b(new es9(caaVar, a0, arrayList, (byte) 14));
                    return;
                }
                return;
        }
    }
}
