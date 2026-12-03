package defpackage;
public final class zj9 extends gz5 {
    public final wb1 e;

    public zj9(wb1 wb1Var) {
        this.e = wb1Var;
    }

    @Override
    public final boolean k() {
        return false;
    }

    @Override
    public final void l(Throwable th) {
        this.e.resumeWith(gfc.a);
    }
}
