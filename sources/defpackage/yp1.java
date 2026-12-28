package defpackage;
public final class yp1 implements Runnable {
    public final byte a;
    public final p00 b;

    public yp1(p00 p00Var, byte b) {
        this.a = b;
        this.b = p00Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        p00 p00Var = this.b;
        switch (b) {
            case 0:
                nm.J3(p00Var);
                return;
            default:
                jp8 jp8Var = (jp8) p00Var.j2;
                od2 od2Var = jp8Var.n;
                if (od2Var != null && od2Var.getDelegate() != null) {
                    jp8Var.n.getDelegate().s1(jp8Var.n, false);
                    return;
                }
                return;
        }
    }
}
