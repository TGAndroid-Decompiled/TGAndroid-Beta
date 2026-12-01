package defpackage;

import org.telegram.messenger.a;
public final class zc4 implements Runnable {
    public final byte a;
    public final ed4 b;
    public final boolean c;

    public zc4(ed4 ed4Var, boolean z, byte b) {
        this.a = b;
        this.b = ed4Var;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        ed4 ed4Var = this.b;
        switch (b) {
            case 0:
                try {
                    ed4Var.i(0, z, false);
                    return;
                } catch (Exception unused) {
                    ed4Var.h(0, false);
                    return;
                }
            case 1:
                String str = ed4Var.P0;
                if (r11.a) {
                    zd4.b("finished downloading file to " + ed4Var.L0 + " time = " + (System.currentTimeMillis() - ed4Var.d1) + " dc = " + ed4Var.T + " size = " + gl.j0(ed4Var.b0, false, false));
                }
                if (z) {
                    int i = ed4Var.b1;
                    if (i == 50331648) {
                        a7b.c(ed4Var.R).g(a.f(), 3, 1);
                    } else if (i == 33554432) {
                        a7b.c(ed4Var.R).g(a.f(), 2, 1);
                    } else if (i == 16777216) {
                        a7b.c(ed4Var.R).g(a.f(), 4, 1);
                    } else if (i == 67108864) {
                        if (str != null && (str.toLowerCase().endsWith("mp3") || str.toLowerCase().endsWith("m4a"))) {
                            a7b.c(ed4Var.R).g(a.f(), 7, 1);
                        } else {
                            a7b.c(ed4Var.R).g(a.f(), 5, 1);
                        }
                    }
                }
                ed4Var.g0.c(ed4Var, ed4Var.L0);
                return;
            default:
                ed4Var.Q = 0L;
                ed4Var.c(null, true, true);
                ed4Var.y = z;
                if (ed4Var.j0 != 0 && !ed4Var.e && !ed4Var.j && !ed4Var.r0) {
                    ed4Var.r();
                }
                ed4Var.q(-1);
                return;
        }
    }
}
