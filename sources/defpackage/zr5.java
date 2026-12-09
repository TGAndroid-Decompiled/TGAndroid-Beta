package defpackage;

import java.io.File;
import org.telegram.messenger.Utilities;
public final class zr5 implements Runnable {
    public final byte a;
    public final vs5 b;
    public final String c;

    public zr5(vs5 vs5Var, String str, byte b) {
        this.a = b;
        this.b = vs5Var;
        this.c = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        vs5 vs5Var = this.b;
        switch (b) {
            case 0:
                js5 js5Var = (js5) vs5Var.g.get(str);
                if (js5Var != null) {
                    qs5 qs5Var = js5Var.t;
                    if (qs5Var != null) {
                        qs5 qs5Var2 = new qs5(vs5Var, qs5Var.a, qs5Var.c);
                        js5Var.t = qs5Var2;
                        vs5Var.n.add(qs5Var2);
                    }
                    vs5Var.R(false);
                    return;
                }
                return;
            case 1:
                js5 js5Var2 = (js5) vs5Var.g.get(str);
                if (js5Var2 != null) {
                    is5 is5Var = js5Var2.s;
                    if (is5Var != null) {
                        is5 is5Var2 = new is5(vs5Var, is5Var.a);
                        js5Var2.s = is5Var2;
                        vs5Var.o.add(is5Var2);
                    }
                    vs5Var.Q(false);
                    return;
                }
                return;
            case 2:
                js5 js5Var3 = (js5) vs5Var.g.get(str);
                if (js5Var3 != null) {
                    js5Var3.c(null, null);
                    return;
                }
                return;
            case 3:
                vs5Var.w.remove(str);
                return;
            default:
                String x = vs5.x(str, "jpg");
                String str2 = Utilities.a(str) + "." + x;
                File file = new File(hf4.A(4), str2);
                if (!file.exists()) {
                    ws5 g = ws5.g(str);
                    js5 js5Var4 = new js5(vs5Var);
                    js5Var4.m = 1;
                    js5Var4.d = Utilities.a(str);
                    js5Var4.f = null;
                    js5Var4.i = g;
                    js5Var4.g = x;
                    js5Var4.j = null;
                    byte b2 = g.p;
                    if (b2 != 0) {
                        js5Var4.l = b2;
                    }
                    js5Var4.e = str2;
                    vs5Var.g.put(str2, js5Var4);
                    js5Var4.q = new File(hf4.A(4), bh4.o(Utilities.a(g.g), "_temp.jpg"));
                    js5Var4.p = file;
                    is5 is5Var3 = new is5(vs5Var, js5Var4);
                    js5Var4.s = is5Var3;
                    vs5Var.o.add(is5Var3);
                    vs5Var.Q(false);
                    return;
                }
                return;
        }
    }
}
