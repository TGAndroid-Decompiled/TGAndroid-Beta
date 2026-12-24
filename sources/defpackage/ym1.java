package defpackage;
public final class ym1 implements Runnable {
    public final byte a = 1;
    public final zv1 b;
    public final int c;
    public final fc7 d;

    public ym1(zv1 zv1Var, int i, fc7 fc7Var) {
        this.b = zv1Var;
        this.c = i;
        this.d = fc7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        fc7 fc7Var = this.d;
        int i = this.c;
        zv1 zv1Var = this.b;
        switch (b) {
            case 0:
                zv1Var.E4 = null;
                fc7Var.k.replies.read_max_id = i;
                return;
            default:
                j41.b0(zv1Var).c(wi6.M0(2131754481, null)).j();
                pk7.u1(i).n0(false);
                zv1Var.Za(fc7Var);
                zv1Var.bb(fc7Var);
                return;
        }
    }

    public ym1(zv1 zv1Var, fc7 fc7Var, int i) {
        this.b = zv1Var;
        this.d = fc7Var;
        this.c = i;
    }
}
