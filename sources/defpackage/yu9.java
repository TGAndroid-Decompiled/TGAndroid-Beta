package defpackage;

import j$.util.Objects;
import org.telegram.messenger.a;
public final class yu9 implements Runnable {
    public final byte a;
    public final dv9 b;

    public yu9(dv9 dv9Var, byte b) {
        this.a = b;
        this.b = dv9Var;
    }

    @Override
    public final void run() {
        cv9 cv9Var;
        byte b = this.a;
        dv9 dv9Var = this.b;
        switch (b) {
            case 0:
                dv9Var.Q = null;
                dv9Var.J();
                return;
            default:
                boolean z = dv9Var.w;
                if (!z) {
                    lw9 lw9Var = dv9Var.O;
                    if (lw9Var != null) {
                        if (dv9Var.P) {
                            dv9Var.P = false;
                            j01 j01Var = lw9Var.e;
                            Objects.requireNonNull(j01Var);
                            lw9Var.b.post(new sz0(j01Var, (byte) 7));
                            return;
                        }
                        return;
                    }
                    dv9Var.P = false;
                    if (!z && lw9Var == null) {
                        if (!dv9Var.G) {
                            dv9Var.G = true;
                            gl.d3(new bd6(dv9Var, (byte) 3));
                        }
                        lw9 lw9Var2 = new lw9(dv9Var.e, dv9Var.f, dv9Var.k(), new bv9(dv9Var));
                        dv9Var.O = lw9Var2;
                        kw9 kw9Var = dv9Var.U;
                        if (kw9Var != null) {
                            cv9Var = new cv9(dv9Var, kw9Var);
                        } else {
                            cv9Var = null;
                        }
                        dv9Var.V = cv9Var;
                        lw9Var2.l(cv9Var, null);
                        lw9 lw9Var3 = dv9Var.O;
                        float f = dv9Var.H;
                        lw9Var3.getClass();
                        lw9Var3.b.post(new gt(lw9Var3, f, (byte) 5));
                        dv9Var.O.k(a.o());
                        lw9 lw9Var4 = dv9Var.O;
                        lw9Var4.getClass();
                        lw9Var4.b.post(new av9(lw9Var4, (byte) 3));
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
