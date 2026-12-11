package defpackage;
public final class y06 extends gc1 {
    public final h16 r;

    public y06(dz2 dz2Var, h16 h16Var) {
        super(1, dz2Var);
        this.r = h16Var;
    }

    @Override
    public final Throwable p(h16 h16Var) {
        Throwable c;
        Object v = this.r.v();
        if ((v instanceof a16) && (c = ((a16) v).c()) != null) {
            return c;
        }
        if (v instanceof xr2) {
            return ((xr2) v).a;
        }
        return h16Var.getCancellationException();
    }

    @Override
    public final String y() {
        return "AwaitContinuation";
    }
}
