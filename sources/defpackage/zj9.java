package defpackage;
public final class zj9 extends fz5 {
    public final vb1 e;

    public zj9(vb1 vb1Var) {
        this.e = vb1Var;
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
