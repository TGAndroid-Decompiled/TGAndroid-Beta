package defpackage;

import j$.util.Objects;
import org.telegram.messenger.a;
public final class wt9 implements Runnable {
    public final byte a;
    public final bu9 b;

    public wt9(bu9 bu9Var, byte b) {
        this.a = b;
        this.b = bu9Var;
    }

    @Override
    public final void run() {
        au9 au9Var;
        byte b = this.a;
        bu9 bu9Var = this.b;
        switch (b) {
            case 0:
                bu9Var.Q = null;
                bu9Var.J();
                return;
            default:
                boolean z = bu9Var.w;
                if (!z) {
                    jv9 jv9Var = bu9Var.O;
                    if (jv9Var != null) {
                        if (bu9Var.P) {
                            bu9Var.P = false;
                            yz0 yz0Var = jv9Var.e;
                            Objects.requireNonNull(yz0Var);
                            jv9Var.b.post(new hz0(yz0Var, (byte) 7));
                            return;
                        }
                        return;
                    }
                    bu9Var.P = false;
                    if (!z && jv9Var == null) {
                        if (!bu9Var.G) {
                            bu9Var.G = true;
                            hl.d3(new dc6(bu9Var, (byte) 3));
                        }
                        jv9 jv9Var2 = new jv9(bu9Var.e, bu9Var.f, bu9Var.k(), new zt9(bu9Var));
                        bu9Var.O = jv9Var2;
                        iv9 iv9Var = bu9Var.U;
                        if (iv9Var != null) {
                            au9Var = new au9(bu9Var, iv9Var);
                        } else {
                            au9Var = null;
                        }
                        bu9Var.V = au9Var;
                        jv9Var2.l(au9Var, null);
                        jv9 jv9Var3 = bu9Var.O;
                        float f = bu9Var.H;
                        jv9Var3.getClass();
                        jv9Var3.b.post(new ht(jv9Var3, f, (byte) 5));
                        bu9Var.O.k(a.o());
                        jv9 jv9Var4 = bu9Var.O;
                        jv9Var4.getClass();
                        jv9Var4.b.post(new yt9(jv9Var4, (byte) 3));
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
