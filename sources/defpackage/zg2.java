package defpackage;
public final class zg2 implements Runnable {
    public final byte a;
    public final fh2 b;

    public zg2(fh2 fh2Var, byte b) {
        this.a = b;
        this.b = fh2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        fh2 fh2Var = this.b;
        switch (b) {
            case 0:
                j38.f(fh2Var.C.a).k(168, Long.valueOf(fh2Var.c), Long.valueOf(fh2Var.b.id), Boolean.FALSE);
                return;
            case 1:
                fh2Var.E = false;
                fh2Var.d();
                j38.f(fh2Var.C.a).k(174, new Object[0]);
                return;
            case 2:
            default:
                fh2Var.e();
                return;
        }
    }
}
