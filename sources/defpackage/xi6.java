package defpackage;
public final class xi6 implements nd {
    public final byte a;
    public final dm6 b;

    public xi6(dm6 dm6Var, byte b) {
        this.a = b;
        this.b = dm6Var;
    }

    @Override
    public final void n(qd qdVar, int i) {
        byte b = this.a;
        dm6 dm6Var = this.b;
        switch (b) {
            case 0:
                dm6Var.b[dm6Var.a].e();
                dm6Var.y1(true, true);
                return;
            default:
                dm6Var.m0 = true;
                if (dm6Var.a != 0) {
                    dm6Var.J1(0, true, null, true);
                    return;
                }
                return;
        }
    }
}
