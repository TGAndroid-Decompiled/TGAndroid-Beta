package defpackage;
public final class yx9 implements Runnable {
    public final byte a;
    public final u89 b;
    public final Exception c;

    public yx9(u89 u89Var, Exception exc, byte b) {
        this.a = b;
        this.b = u89Var;
        this.c = exc;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        u89 u89Var = this.b;
        switch (b) {
            case 0:
                ((iy9) u89Var.b).h(exc);
                return;
            default:
                iy9 iy9Var = (iy9) u89Var.b;
                iy9Var.m.a("recording segment interrupted in state=".concat(ss9.A(iy9Var.b0)), exc);
                int i = iy9Var.b0;
                if (i == 3) {
                    iy9Var.q();
                    return;
                } else if (i == 2) {
                    iy9Var.E = true;
                    return;
                } else {
                    return;
                }
        }
    }
}
