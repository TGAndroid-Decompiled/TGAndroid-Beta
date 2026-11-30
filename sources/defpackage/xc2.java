package defpackage;
public final class xc2 implements Runnable {
    public final byte a;
    public final dd2 b;

    public xc2(dd2 dd2Var, byte b) {
        this.a = b;
        this.b = dd2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        dd2 dd2Var = this.b;
        switch (b) {
            case 0:
                ep7.f(dd2Var.C.a).k(167, Long.valueOf(dd2Var.c), Long.valueOf(dd2Var.b.id), Boolean.FALSE);
                return;
            case 1:
                dd2Var.E = false;
                dd2Var.d();
                ep7.f(dd2Var.C.a).k(173, new Object[0]);
                return;
            case 2:
            default:
                dd2Var.e();
                return;
        }
    }
}
