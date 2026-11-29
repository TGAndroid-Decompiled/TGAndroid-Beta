package defpackage;

import j$.util.Objects;
import org.telegram.messenger.a;
public final class xs9 implements Runnable {
    public final byte a;
    public final ct9 b;

    public xs9(ct9 ct9Var, byte b) {
        this.a = b;
        this.b = ct9Var;
    }

    @Override
    public final void run() {
        bt9 bt9Var;
        byte b = this.a;
        ct9 ct9Var = this.b;
        switch (b) {
            case 0:
                ct9Var.Q = null;
                ct9Var.J();
                return;
            default:
                boolean z = ct9Var.w;
                if (!z) {
                    ku9 ku9Var = ct9Var.O;
                    if (ku9Var != null) {
                        if (ct9Var.P) {
                            ct9Var.P = false;
                            x01 x01Var = ku9Var.e;
                            Objects.requireNonNull(x01Var);
                            ku9Var.b.post(new g01(x01Var, (byte) 7));
                            return;
                        }
                        return;
                    }
                    ct9Var.P = false;
                    if (!z && ku9Var == null) {
                        if (!ct9Var.G) {
                            ct9Var.G = true;
                            hm.c3(new ub6(ct9Var, (byte) 3));
                        }
                        ku9 ku9Var2 = new ku9(ct9Var.e, ct9Var.f, ct9Var.k(), new at9(ct9Var));
                        ct9Var.O = ku9Var2;
                        ju9 ju9Var = ct9Var.U;
                        if (ju9Var != null) {
                            bt9Var = new bt9(ct9Var, ju9Var);
                        } else {
                            bt9Var = null;
                        }
                        ct9Var.V = bt9Var;
                        ku9Var2.l(bt9Var, null);
                        ku9 ku9Var3 = ct9Var.O;
                        float f = ct9Var.H;
                        ku9Var3.getClass();
                        ku9Var3.b.post(new iu(ku9Var3, f, (byte) 5));
                        ct9Var.O.k(a.o());
                        ku9 ku9Var4 = ct9Var.O;
                        ku9Var4.getClass();
                        ku9Var4.b.post(new zs9(ku9Var4, (byte) 3));
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
