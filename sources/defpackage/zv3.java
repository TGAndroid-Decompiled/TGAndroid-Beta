package defpackage;
public final class zv3 extends i86 {
    public final yv3 e;

    public zv3(yv3 yv3Var) {
        this.e = yv3Var;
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
