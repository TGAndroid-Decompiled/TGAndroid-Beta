package defpackage;
public final class xg2 implements Runnable {
    public final byte a;
    public final dh2 b;

    public xg2(dh2 dh2Var, byte b) {
        this.a = b;
        this.b = dh2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        dh2 dh2Var = this.b;
        switch (b) {
            case 0:
                v28.f(dh2Var.C.a).k(168, Long.valueOf(dh2Var.c), Long.valueOf(dh2Var.b.id), Boolean.FALSE);
                return;
            case 1:
                dh2Var.E = false;
                dh2Var.d();
                v28.f(dh2Var.C.a).k(174, new Object[0]);
                return;
            case 2:
            default:
                dh2Var.e();
                return;
        }
    }
}
