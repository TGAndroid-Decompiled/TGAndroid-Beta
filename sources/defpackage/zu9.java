package defpackage;

import j$.util.Objects;
import org.telegram.messenger.a;
public final class zu9 implements Runnable {
    public final byte a;
    public final ev9 b;

    public zu9(ev9 ev9Var, byte b) {
        this.a = b;
        this.b = ev9Var;
    }

    @Override
    public final void run() {
        dv9 dv9Var;
        byte b = this.a;
        ev9 ev9Var = this.b;
        switch (b) {
            case 0:
                ev9Var.Q = null;
                ev9Var.J();
                return;
            default:
                boolean z = ev9Var.w;
                if (!z) {
                    mw9 mw9Var = ev9Var.O;
                    if (mw9Var != null) {
                        if (ev9Var.P) {
                            ev9Var.P = false;
                            j01 j01Var = mw9Var.e;
                            Objects.requireNonNull(j01Var);
                            mw9Var.b.post(new sz0(j01Var, (byte) 7));
                            return;
                        }
                        return;
                    }
                    ev9Var.P = false;
                    if (!z && mw9Var == null) {
                        if (!ev9Var.G) {
                            ev9Var.G = true;
                            gl.d3(new ad6(ev9Var, (byte) 3));
                        }
                        mw9 mw9Var2 = new mw9(ev9Var.e, ev9Var.f, ev9Var.k(), new cv9(ev9Var));
                        ev9Var.O = mw9Var2;
                        lw9 lw9Var = ev9Var.U;
                        if (lw9Var != null) {
                            dv9Var = new dv9(ev9Var, lw9Var);
                        } else {
                            dv9Var = null;
                        }
                        ev9Var.V = dv9Var;
                        mw9Var2.l(dv9Var, null);
                        mw9 mw9Var3 = ev9Var.O;
                        float f = ev9Var.H;
                        mw9Var3.getClass();
                        mw9Var3.b.post(new gt(mw9Var3, f, (byte) 5));
                        ev9Var.O.k(a.o());
                        mw9 mw9Var4 = ev9Var.O;
                        mw9Var4.getClass();
                        mw9Var4.b.post(new bv9(mw9Var4, (byte) 3));
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
