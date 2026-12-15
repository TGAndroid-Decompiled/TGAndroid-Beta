package defpackage;

import java.io.File;
import org.telegram.messenger.Utilities;
public final class ys5 implements Runnable {
    public final byte a;
    public final ut5 b;
    public final String c;

    public ys5(ut5 ut5Var, String str, byte b) {
        this.a = b;
        this.b = ut5Var;
        this.c = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        ut5 ut5Var = this.b;
        switch (b) {
            case 0:
                it5 it5Var = (it5) ut5Var.g.get(str);
                if (it5Var != null) {
                    pt5 pt5Var = it5Var.t;
                    if (pt5Var != null) {
                        pt5 pt5Var2 = new pt5(ut5Var, pt5Var.a, pt5Var.c);
                        it5Var.t = pt5Var2;
                        ut5Var.n.add(pt5Var2);
                    }
                    ut5Var.R(false);
                    return;
                }
                return;
            case 1:
                it5 it5Var2 = (it5) ut5Var.g.get(str);
                if (it5Var2 != null) {
                    ht5 ht5Var = it5Var2.s;
                    if (ht5Var != null) {
                        ht5 ht5Var2 = new ht5(ut5Var, ht5Var.a);
                        it5Var2.s = ht5Var2;
                        ut5Var.o.add(ht5Var2);
                    }
                    ut5Var.Q(false);
                    return;
                }
                return;
            case 2:
                it5 it5Var3 = (it5) ut5Var.g.get(str);
                if (it5Var3 != null) {
                    it5Var3.c(null, null);
                    return;
                }
                return;
            case 3:
                ut5Var.w.remove(str);
                return;
            default:
                String x = ut5.x(str, "jpg");
                String str2 = Utilities.a(str) + "." + x;
                File file = new File(xf4.A(4), str2);
                if (!file.exists()) {
                    vt5 g = vt5.g(str);
                    it5 it5Var4 = new it5(ut5Var);
                    it5Var4.m = 1;
                    it5Var4.d = Utilities.a(str);
                    it5Var4.f = null;
                    it5Var4.i = g;
                    it5Var4.g = x;
                    it5Var4.j = null;
                    byte b2 = g.p;
                    if (b2 != 0) {
                        it5Var4.l = b2;
                    }
                    it5Var4.e = str2;
                    ut5Var.g.put(str2, it5Var4);
                    it5Var4.q = new File(xf4.A(4), jo4.o(Utilities.a(g.g), "_temp.jpg"));
                    it5Var4.p = file;
                    ht5 ht5Var3 = new ht5(ut5Var, it5Var4);
                    it5Var4.s = ht5Var3;
                    ut5Var.o.add(ht5Var3);
                    ut5Var.Q(false);
                    return;
                }
                return;
        }
    }
}
