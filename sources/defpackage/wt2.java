package defpackage;

import java.util.ArrayList;
public final class wt2 extends e2d {
    public final byte b;

    public wt2(String str, y1d y1dVar, int i, byte b) {
        super(str, y1dVar, i);
        this.b = b;
    }

    @Override
    public final void a() {
        byte b = this.b;
        y1d y1dVar = this.a;
        switch (b) {
            case 0:
                try {
                    y1dVar.b();
                    return;
                } catch (z1d e) {
                    bj4 bj4Var = y1dVar.d;
                    bj4Var.d(e);
                    ArrayList arrayList = (ArrayList) bj4Var.u();
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        l55 l55Var = (l55) obj;
                        try {
                            try {
                                hm.c3(new er6(l55Var.c, (y1d) bj4Var.b, l55Var.a, "connect error: ".concat(m55.b(e)), (byte) 25));
                            } catch (Throwable unused) {
                            }
                        } catch (Throwable unused2) {
                            l55Var.getClass();
                        }
                    }
                    return;
                }
            default:
                y1dVar.d();
                return;
        }
    }
}
