package defpackage;
public final class xh1 implements yjf {
    public final byte a;
    public final ti1 b;

    public xh1(ti1 ti1Var, byte b) {
        this.a = b;
        this.b = ti1Var;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        ti1 ti1Var = this.b;
        switch (b) {
            case 0:
                ti1Var.f1((vh1) obj);
                return;
            case 1:
                ti1Var.l1((osd) obj);
                return;
            default:
                ibd ibdVar = (ibd) obj;
                ti1Var.I = ibdVar;
                ti1Var.J = ibdVar;
                ti1Var.K = ibdVar;
                ti1Var.m1(false);
                ti1Var.p1(false);
                pm.i3(new yh1(ti1Var, (byte) 0), 350L);
                return;
        }
    }
}
