package defpackage;
public final class xn1 implements Runnable {
    public final byte a = 1;
    public final zw1 b;
    public final int c;
    public final ug7 d;

    public xn1(zw1 zw1Var, int i, ug7 ug7Var) {
        this.b = zw1Var;
        this.c = i;
        this.d = ug7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ug7 ug7Var = this.d;
        int i = this.c;
        zw1 zw1Var = this.b;
        switch (b) {
            case 0:
                zw1Var.G4 = null;
                ug7Var.k.replies.read_max_id = i;
                return;
            default:
                d51.b0(zw1Var).c(on6.M0(2131754481, null)).j();
                ep7.s1(i).n0(false);
                zw1Var.eb(ug7Var);
                zw1Var.gb(ug7Var);
                return;
        }
    }

    public xn1(zw1 zw1Var, ug7 ug7Var, int i) {
        this.b = zw1Var;
        this.d = ug7Var;
        this.c = i;
    }
}
