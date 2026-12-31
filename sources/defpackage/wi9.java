package defpackage;
public final class wi9 extends bz5 {
    public final xb1 e;

    public wi9(xb1 xb1Var) {
        this.e = xb1Var;
    }

    @Override
    public final boolean k() {
        return false;
    }

    @Override
    public final void l(Throwable th) {
        this.e.resumeWith(fgf.a);
    }
}
