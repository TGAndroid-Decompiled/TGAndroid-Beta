package defpackage;

import java.io.File;
import org.telegram.messenger.Utilities;
public final class wy5 implements Runnable {
    public final byte a;
    public final sz5 b;
    public final String c;

    public wy5(sz5 sz5Var, String str, byte b) {
        this.a = b;
        this.b = sz5Var;
        this.c = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        sz5 sz5Var = this.b;
        switch (b) {
            case 0:
                gz5 gz5Var = (gz5) sz5Var.g.get(str);
                if (gz5Var != null) {
                    nz5 nz5Var = gz5Var.t;
                    if (nz5Var != null) {
                        nz5 nz5Var2 = new nz5(sz5Var, nz5Var.a, nz5Var.c);
                        gz5Var.t = nz5Var2;
                        sz5Var.n.add(nz5Var2);
                    }
                    sz5Var.R(false);
                    return;
                }
                return;
            case 1:
                gz5 gz5Var2 = (gz5) sz5Var.g.get(str);
                if (gz5Var2 != null) {
                    fz5 fz5Var = gz5Var2.s;
                    if (fz5Var != null) {
                        fz5 fz5Var2 = new fz5(sz5Var, fz5Var.a);
                        gz5Var2.s = fz5Var2;
                        sz5Var.o.add(fz5Var2);
                    }
                    sz5Var.Q(false);
                    return;
                }
                return;
            case 2:
                gz5 gz5Var3 = (gz5) sz5Var.g.get(str);
                if (gz5Var3 != null) {
                    gz5Var3.c(null, null);
                    return;
                }
                return;
            case 3:
                sz5Var.w.remove(str);
                return;
            default:
                String x = sz5.x(str, "jpg");
                String str2 = Utilities.a(str) + "." + x;
                File file = new File(mk4.B(4), str2);
                if (!file.exists()) {
                    tz5 g = tz5.g(str);
                    gz5 gz5Var4 = new gz5(sz5Var);
                    gz5Var4.m = 1;
                    gz5Var4.d = Utilities.a(str);
                    gz5Var4.f = null;
                    gz5Var4.i = g;
                    gz5Var4.g = x;
                    gz5Var4.j = null;
                    byte b2 = g.p;
                    if (b2 != 0) {
                        gz5Var4.l = b2;
                    }
                    gz5Var4.e = str2;
                    sz5Var.g.put(str2, gz5Var4);
                    gz5Var4.q = new File(mk4.B(4), pl4.q(Utilities.a(g.g), "_temp.jpg"));
                    gz5Var4.p = file;
                    fz5 fz5Var3 = new fz5(sz5Var, gz5Var4);
                    gz5Var4.s = fz5Var3;
                    sz5Var.o.add(fz5Var3);
                    sz5Var.Q(false);
                    return;
                }
                return;
        }
    }
}
