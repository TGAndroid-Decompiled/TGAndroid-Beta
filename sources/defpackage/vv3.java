package defpackage;
public final class vv3 extends d86 {
    public final uv3 e;

    public vv3(uv3 uv3Var) {
        this.e = uv3Var;
    }

    @Override
    public final boolean k() {
        return false;
    }

    @Override
    public final void l(Throwable th) {
        this.e.dispose();
    }
}
