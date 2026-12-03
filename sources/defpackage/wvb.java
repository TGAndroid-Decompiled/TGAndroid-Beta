package defpackage;
public final class wvb extends mwb {
    public final cw1 m2;
    public final boolean n2;

    public wvb(Object obj, cw1 cw1Var, boolean z) {
        super(obj, null, true);
        this.m2 = cw1Var;
        this.n2 = z;
    }

    @Override
    public final void onFragmentClosed() {
        super.onFragmentClosed();
        aw1 aw1Var = this.m2.Da;
        aw1Var.q(aw1Var.f, aw1Var.g, false, Boolean.valueOf(this.n2), false);
    }
}
