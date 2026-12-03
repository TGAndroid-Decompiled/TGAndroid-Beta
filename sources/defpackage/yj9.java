package defpackage;
public final class yj9 extends ez5 {
    public final vb1 e;

    public yj9(vb1 vb1Var) {
        this.e = vb1Var;
    }

    @Override
    public final boolean k() {
        return false;
    }

    @Override
    public final void l(Throwable th) {
        this.e.resumeWith(ffc.a);
    }
}
