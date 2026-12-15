package defpackage;
public final class wx9 implements Runnable {
    public final byte a;
    public final s89 b;
    public final Exception c;

    public wx9(s89 s89Var, Exception exc, byte b) {
        this.a = b;
        this.b = s89Var;
        this.c = exc;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Exception exc = this.c;
        s89 s89Var = this.b;
        switch (b) {
            case 0:
                ((gy9) s89Var.b).h(exc);
                return;
            default:
                gy9 gy9Var = (gy9) s89Var.b;
                gy9Var.m.a("recording segment interrupted in state=".concat(qs9.A(gy9Var.b0)), exc);
                int i = gy9Var.b0;
                if (i == 3) {
                    gy9Var.q();
                    return;
                } else if (i == 2) {
                    gy9Var.E = true;
                    return;
                } else {
                    return;
                }
        }
    }
}
