package defpackage;

import org.telegram.messenger.a;
public final class ze4 implements Runnable {
    public final byte a;
    public final ef4 b;
    public final boolean c;

    public ze4(ef4 ef4Var, boolean z, byte b) {
        this.a = b;
        this.b = ef4Var;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        ef4 ef4Var = this.b;
        switch (b) {
            case 0:
                try {
                    ef4Var.i(0, z, false);
                    return;
                } catch (Exception unused) {
                    ef4Var.h(0, false);
                    return;
                }
            case 1:
                String str = ef4Var.Q0;
                if (l21.a) {
                    zf4.b("finished downloading file to " + ef4Var.M0 + " time = " + (System.currentTimeMillis() - ef4Var.e1) + " dc = " + ef4Var.U + " size = " + bm.j0(ef4Var.c0, false, false));
                }
                if (z) {
                    int i = ef4Var.c1;
                    if (i == 50331648) {
                        tdb.c(ef4Var.S).g(a.f(), 3, 1);
                    } else if (i == 33554432) {
                        tdb.c(ef4Var.S).g(a.f(), 2, 1);
                    } else if (i == 16777216) {
                        tdb.c(ef4Var.S).g(a.f(), 4, 1);
                    } else if (i == 67108864) {
                        if (str != null && (str.toLowerCase().endsWith("mp3") || str.toLowerCase().endsWith("m4a"))) {
                            tdb.c(ef4Var.S).g(a.f(), 7, 1);
                        } else {
                            tdb.c(ef4Var.S).g(a.f(), 5, 1);
                        }
                    }
                }
                ef4Var.h0.c(ef4Var, ef4Var.M0);
                return;
            default:
                ef4Var.R = 0L;
                ef4Var.c(null, true, true);
                ef4Var.z = z;
                if (ef4Var.k0 != 0 && !ef4Var.e && !ef4Var.j && !ef4Var.s0) {
                    ef4Var.r();
                }
                ef4Var.q(-1);
                return;
        }
    }
}
