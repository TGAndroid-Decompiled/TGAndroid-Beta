package defpackage;
public final class wv9 extends d86 {
    public final td1 e;

    public wv9(td1 td1Var) {
        this.e = td1Var;
    }

    @Override
    public final boolean k() {
        return false;
    }

    @Override
    public final void l(Throwable th) {
        this.e.resumeWith(rde.a);
    }
}
