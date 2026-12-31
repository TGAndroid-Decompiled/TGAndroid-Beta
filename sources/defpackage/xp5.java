package defpackage;

import java.io.File;
import org.telegram.messenger.Utilities;
public final class xp5 implements Runnable {
    public final byte a;
    public final sq5 b;
    public final String c;

    public xp5(sq5 sq5Var, String str, byte b) {
        this.a = b;
        this.b = sq5Var;
        this.c = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        sq5 sq5Var = this.b;
        switch (b) {
            case 0:
                gq5 gq5Var = (gq5) sq5Var.g.get(str);
                if (gq5Var != null) {
                    nq5 nq5Var = gq5Var.t;
                    if (nq5Var != null) {
                        nq5 nq5Var2 = new nq5(sq5Var, nq5Var.a, nq5Var.c);
                        gq5Var.t = nq5Var2;
                        sq5Var.n.add(nq5Var2);
                    }
                    sq5Var.R(false);
                    return;
                }
                return;
            case 1:
                gq5 gq5Var2 = (gq5) sq5Var.g.get(str);
                if (gq5Var2 != null) {
                    fq5 fq5Var = gq5Var2.s;
                    if (fq5Var != null) {
                        fq5 fq5Var2 = new fq5(sq5Var, fq5Var.a);
                        gq5Var2.s = fq5Var2;
                        sq5Var.o.add(fq5Var2);
                    }
                    sq5Var.Q(false);
                    return;
                }
                return;
            case 2:
                gq5 gq5Var3 = (gq5) sq5Var.g.get(str);
                if (gq5Var3 != null) {
                    gq5Var3.c(null, null);
                    return;
                }
                return;
            case 3:
                sq5Var.w.remove(str);
                return;
            default:
                String x = sq5.x(str, "jpg");
                String str2 = Utilities.a(str) + "." + x;
                File file = new File(le4.B(4), str2);
                if (!file.exists()) {
                    tq5 g = tq5.g(str);
                    gq5 gq5Var4 = new gq5(sq5Var);
                    gq5Var4.m = 1;
                    gq5Var4.d = Utilities.a(str);
                    gq5Var4.f = null;
                    gq5Var4.i = g;
                    gq5Var4.g = x;
                    gq5Var4.j = null;
                    byte b2 = g.p;
                    if (b2 != 0) {
                        gq5Var4.l = b2;
                    }
                    gq5Var4.e = str2;
                    sq5Var.g.put(str2, gq5Var4);
                    gq5Var4.q = new File(le4.B(4), of4.r(Utilities.a(g.g), "_temp.jpg"));
                    gq5Var4.p = file;
                    fq5 fq5Var3 = new fq5(sq5Var, gq5Var4);
                    gq5Var4.s = fq5Var3;
                    sq5Var.o.add(fq5Var3);
                    sq5Var.Q(false);
                    return;
                }
                return;
        }
    }
}
