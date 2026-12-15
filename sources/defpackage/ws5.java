package defpackage;

import java.io.File;
import org.telegram.messenger.Utilities;
public final class ws5 implements Runnable {
    public final byte a;
    public final st5 b;
    public final String c;

    public ws5(st5 st5Var, String str, byte b) {
        this.a = b;
        this.b = st5Var;
        this.c = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        st5 st5Var = this.b;
        switch (b) {
            case 0:
                gt5 gt5Var = (gt5) st5Var.g.get(str);
                if (gt5Var != null) {
                    nt5 nt5Var = gt5Var.t;
                    if (nt5Var != null) {
                        nt5 nt5Var2 = new nt5(st5Var, nt5Var.a, nt5Var.c);
                        gt5Var.t = nt5Var2;
                        st5Var.n.add(nt5Var2);
                    }
                    st5Var.R(false);
                    return;
                }
                return;
            case 1:
                gt5 gt5Var2 = (gt5) st5Var.g.get(str);
                if (gt5Var2 != null) {
                    ft5 ft5Var = gt5Var2.s;
                    if (ft5Var != null) {
                        ft5 ft5Var2 = new ft5(st5Var, ft5Var.a);
                        gt5Var2.s = ft5Var2;
                        st5Var.o.add(ft5Var2);
                    }
                    st5Var.Q(false);
                    return;
                }
                return;
            case 2:
                gt5 gt5Var3 = (gt5) st5Var.g.get(str);
                if (gt5Var3 != null) {
                    gt5Var3.c(null, null);
                    return;
                }
                return;
            case 3:
                st5Var.w.remove(str);
                return;
            default:
                String x = st5.x(str, "jpg");
                String str2 = Utilities.a(str) + "." + x;
                File file = new File(xf4.A(4), str2);
                if (!file.exists()) {
                    tt5 g = tt5.g(str);
                    gt5 gt5Var4 = new gt5(st5Var);
                    gt5Var4.m = 1;
                    gt5Var4.d = Utilities.a(str);
                    gt5Var4.f = null;
                    gt5Var4.i = g;
                    gt5Var4.g = x;
                    gt5Var4.j = null;
                    byte b2 = g.p;
                    if (b2 != 0) {
                        gt5Var4.l = b2;
                    }
                    gt5Var4.e = str2;
                    st5Var.g.put(str2, gt5Var4);
                    gt5Var4.q = new File(xf4.A(4), jo4.o(Utilities.a(g.g), "_temp.jpg"));
                    gt5Var4.p = file;
                    ft5 ft5Var3 = new ft5(st5Var, gt5Var4);
                    gt5Var4.s = ft5Var3;
                    st5Var.o.add(ft5Var3);
                    st5Var.Q(false);
                    return;
                }
                return;
        }
    }
}
