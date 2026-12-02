package defpackage;
public final class xvb extends nwb {
    public final bw1 m2;
    public final boolean n2;

    public xvb(Object obj, bw1 bw1Var, boolean z) {
        super(obj, null, true);
        this.m2 = bw1Var;
        this.n2 = z;
    }

    @Override
    public final void onFragmentClosed() {
        super.onFragmentClosed();
        zv1 zv1Var = this.m2.Da;
        zv1Var.q(zv1Var.f, zv1Var.g, false, Boolean.valueOf(this.n2), false);
    }
}
