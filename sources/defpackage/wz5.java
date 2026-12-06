package defpackage;
public final class wz5 extends bc1 {
    public final f06 r;

    public wz5(bz2 bz2Var, f06 f06Var) {
        super(1, bz2Var);
        this.r = f06Var;
    }

    @Override
    public final Throwable p(f06 f06Var) {
        Throwable c;
        Object v = this.r.v();
        if ((v instanceof yz5) && (c = ((yz5) v).c()) != null) {
            return c;
        }
        if (v instanceof tr2) {
            return ((tr2) v).a;
        }
        return f06Var.getCancellationException();
    }

    @Override
    public final String y() {
        return "AwaitContinuation";
    }
}
