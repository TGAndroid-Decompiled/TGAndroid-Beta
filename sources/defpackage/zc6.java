package defpackage;
public final class zc6 implements Runnable {
    public final byte a;
    public final ad6 b;
    public final ed6 c;

    public zc6(ad6 ad6Var, ed6 ed6Var, byte b) {
        this.a = b;
        this.b = ad6Var;
        this.c = ed6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ed6 ed6Var = this.c;
        ad6 ad6Var = this.b;
        switch (b) {
            case 0:
                ad6Var.l(ed6Var, false);
                return;
            default:
                ad6Var.l(ed6Var, false);
                return;
        }
    }
}
