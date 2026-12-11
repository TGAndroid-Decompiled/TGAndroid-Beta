package defpackage;

import java.io.File;
import org.telegram.messenger.Utilities;
public final class yr5 implements Runnable {
    public final byte a;
    public final us5 b;
    public final String c;

    public yr5(us5 us5Var, String str, byte b) {
        this.a = b;
        this.b = us5Var;
        this.c = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        us5 us5Var = this.b;
        switch (b) {
            case 0:
                is5 is5Var = (is5) us5Var.g.get(str);
                if (is5Var != null) {
                    ps5 ps5Var = is5Var.t;
                    if (ps5Var != null) {
                        ps5 ps5Var2 = new ps5(us5Var, ps5Var.a, ps5Var.c);
                        is5Var.t = ps5Var2;
                        us5Var.n.add(ps5Var2);
                    }
                    us5Var.R(false);
                    return;
                }
                return;
            case 1:
                is5 is5Var2 = (is5) us5Var.g.get(str);
                if (is5Var2 != null) {
                    hs5 hs5Var = is5Var2.s;
                    if (hs5Var != null) {
                        hs5 hs5Var2 = new hs5(us5Var, hs5Var.a);
                        is5Var2.s = hs5Var2;
                        us5Var.o.add(hs5Var2);
                    }
                    us5Var.Q(false);
                    return;
                }
                return;
            case 2:
                is5 is5Var3 = (is5) us5Var.g.get(str);
                if (is5Var3 != null) {
                    is5Var3.c(null, null);
                    return;
                }
                return;
            case 3:
                us5Var.w.remove(str);
                return;
            default:
                String x = us5.x(str, "jpg");
                String str2 = Utilities.a(str) + "." + x;
                File file = new File(gf4.A(4), str2);
                if (!file.exists()) {
                    vs5 g = vs5.g(str);
                    is5 is5Var4 = new is5(us5Var);
                    is5Var4.m = 1;
                    is5Var4.d = Utilities.a(str);
                    is5Var4.f = null;
                    is5Var4.i = g;
                    is5Var4.g = x;
                    is5Var4.j = null;
                    byte b2 = g.p;
                    if (b2 != 0) {
                        is5Var4.l = b2;
                    }
                    is5Var4.e = str2;
                    us5Var.g.put(str2, is5Var4);
                    is5Var4.q = new File(gf4.A(4), ah4.o(Utilities.a(g.g), "_temp.jpg"));
                    is5Var4.p = file;
                    hs5 hs5Var3 = new hs5(us5Var, is5Var4);
                    is5Var4.s = hs5Var3;
                    us5Var.o.add(hs5Var3);
                    us5Var.Q(false);
                    return;
                }
                return;
        }
    }
}
