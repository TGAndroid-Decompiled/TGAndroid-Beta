package defpackage;
public final class yp1 implements Runnable {
    public final byte a;
    public final a00 b;

    public yp1(a00 a00Var, byte b) {
        this.a = b;
        this.b = a00Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        a00 a00Var = this.b;
        switch (b) {
            case 0:
                bm.H3(a00Var);
                return;
            default:
                yo8 yo8Var = (yo8) a00Var.g2;
                vd2 vd2Var = yo8Var.n;
                if (vd2Var != null && vd2Var.getDelegate() != null) {
                    yo8Var.n.getDelegate().o1(yo8Var.n, false);
                    return;
                }
                return;
        }
    }
}
