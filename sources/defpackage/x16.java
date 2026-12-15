package defpackage;
public final class x16 extends jc1 {
    public final g26 r;

    public x16(qz2 qz2Var, g26 g26Var) {
        super(1, qz2Var);
        this.r = g26Var;
    }

    @Override
    public final Throwable p(g26 g26Var) {
        Throwable c;
        Object v = this.r.v();
        if ((v instanceof z16) && (c = ((z16) v).c()) != null) {
            return c;
        }
        if (v instanceof js2) {
            return ((js2) v).a;
        }
        return g26Var.getCancellationException();
    }

    @Override
    public final String y() {
        return "AwaitContinuation";
    }
}
