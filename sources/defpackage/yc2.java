package defpackage;
public final class yc2 implements Runnable {
    public final byte a;
    public final ed2 b;

    public yc2(ed2 ed2Var, byte b) {
        this.a = b;
        this.b = ed2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ed2 ed2Var = this.b;
        switch (b) {
            case 0:
                lq7.f(ed2Var.C.a).k(166, Long.valueOf(ed2Var.c), Long.valueOf(ed2Var.b.id), Boolean.FALSE);
                return;
            case 1:
                ed2Var.E = false;
                ed2Var.d();
                lq7.f(ed2Var.C.a).k(172, new Object[0]);
                return;
            case 2:
            default:
                ed2Var.e();
                return;
        }
    }
}
