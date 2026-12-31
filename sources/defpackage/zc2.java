package defpackage;
public final class zc2 implements Runnable {
    public final byte a;
    public final ed2 b;

    public zc2(ed2 ed2Var, byte b) {
        this.a = b;
        this.b = ed2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ed2 ed2Var = this.b;
        switch (b) {
            case 0:
                ws7.f(ed2Var.C.a).k(168, Long.valueOf(ed2Var.c), Long.valueOf(ed2Var.b.id), Boolean.FALSE);
                return;
            case 1:
                ed2Var.E = false;
                ed2Var.d();
                ws7.f(ed2Var.C.a).k(174, new Object[0]);
                return;
            case 2:
            default:
                ed2Var.e();
                return;
        }
    }
}
