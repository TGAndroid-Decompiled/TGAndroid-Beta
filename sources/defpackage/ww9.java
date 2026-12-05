package defpackage;

import j$.util.Objects;
import org.telegram.messenger.a;
public final class ww9 implements Runnable {
    public final byte a;
    public final cx9 b;

    public ww9(cx9 cx9Var, byte b) {
        this.a = b;
        this.b = cx9Var;
    }

    @Override
    public final void run() {
        bx9 bx9Var;
        byte b = this.a;
        cx9 cx9Var = this.b;
        switch (b) {
            case 0:
                cx9Var.Q = null;
                cx9Var.J();
                return;
            default:
                boolean z = cx9Var.w;
                if (!z) {
                    jy9 jy9Var = cx9Var.O;
                    if (jy9Var != null) {
                        if (cx9Var.P) {
                            cx9Var.P = false;
                            w01 w01Var = jy9Var.e;
                            Objects.requireNonNull(w01Var);
                            jy9Var.b.post(new f01(w01Var, (byte) 7));
                            return;
                        }
                        return;
                    }
                    cx9Var.P = false;
                    if (!z && jy9Var == null) {
                        if (!cx9Var.G) {
                            cx9Var.G = true;
                            pl.e3(new ge6(cx9Var, (byte) 3));
                        }
                        jy9 jy9Var2 = new jy9(cx9Var.e, cx9Var.f, cx9Var.k(), new zw9(cx9Var));
                        cx9Var.O = jy9Var2;
                        iy9 iy9Var = cx9Var.U;
                        if (iy9Var != null) {
                            bx9Var = new bx9(cx9Var, iy9Var);
                        } else {
                            bx9Var = null;
                        }
                        cx9Var.V = bx9Var;
                        jy9Var2.l(bx9Var, null);
                        jy9 jy9Var3 = cx9Var.O;
                        float f = cx9Var.H;
                        jy9Var3.getClass();
                        jy9Var3.b.post(new vt(jy9Var3, f, (byte) 5));
                        cx9Var.O.k(a.o());
                        jy9 jy9Var4 = cx9Var.O;
                        jy9Var4.getClass();
                        jy9Var4.b.post(new yw9(jy9Var4, (byte) 3));
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
