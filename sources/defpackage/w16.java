package defpackage;
public final class w16 extends jc1 {
    public final f26 r;

    public w16(qz2 qz2Var, f26 f26Var) {
        super(1, qz2Var);
        this.r = f26Var;
    }

    @Override
    public final Throwable p(f26 f26Var) {
        Throwable c;
        Object v = this.r.v();
        if ((v instanceof y16) && (c = ((y16) v).c()) != null) {
            return c;
        }
        if (v instanceof js2) {
            return ((js2) v).a;
        }
        return f26Var.getCancellationException();
    }

    @Override
    public final String y() {
        return "AwaitContinuation";
    }
}
