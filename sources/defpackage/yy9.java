package defpackage;
public final class yy9 implements Runnable {
    public final byte a;
    public final v87 b;
    public final Exception c;

    public yy9(v87 v87Var, Exception exc, byte b) {
        this.a = b;
        this.b = v87Var;
        this.c = exc;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        v87 v87Var = this.b;
        switch (b) {
            case 0:
                iz9 iz9Var = (iz9) v87Var.b;
                lx9 lx9Var = iz9Var.o;
                int i = iz9Var.l0;
                if (i == 3) {
                    lx9Var.a("recording segment failed", exc);
                    iz9Var.i0 = true;
                    iz9Var.x();
                    return;
                } else if (i == 2 && iz9Var.N > 0) {
                    lx9Var.a("resumed segment failed to start", exc);
                    iz9Var.i0 = true;
                    iz9Var.I = false;
                    iz9Var.F(4);
                    boolean b0 = iz9Var.l.b0();
                    iz9Var.J = b0;
                    if (!b0) {
                        iz9Var.f();
                        return;
                    }
                    return;
                } else if (i == 4 && iz9Var.i0) {
                    lx9Var.a("error while the failed segment stops", exc);
                    return;
                } else {
                    iz9Var.l(exc);
                    return;
                }
            default:
                iz9 iz9Var2 = (iz9) v87Var.b;
                iz9Var2.o.a("recording segment interrupted in state=".concat(y69.B(iz9Var2.l0)), exc);
                int i2 = iz9Var2.l0;
                if (i2 == 3) {
                    iz9Var2.x();
                    return;
                } else if (i2 == 2) {
                    iz9Var2.I = true;
                    return;
                } else {
                    return;
                }
        }
    }
}
