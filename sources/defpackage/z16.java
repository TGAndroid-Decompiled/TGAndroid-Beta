package defpackage;
public final class z16 extends jc1 {
    public final i26 r;

    public z16(qz2 qz2Var, i26 i26Var) {
        super(1, qz2Var);
        this.r = i26Var;
    }

    @Override
    public final Throwable p(i26 i26Var) {
        Throwable c;
        Object v = this.r.v();
        if ((v instanceof b26) && (c = ((b26) v).c()) != null) {
            return c;
        }
        if (v instanceof js2) {
            return ((js2) v).a;
        }
        return i26Var.getCancellationException();
    }

    @Override
    public final String y() {
        return "AwaitContinuation";
    }
}
