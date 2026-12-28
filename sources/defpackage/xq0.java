package defpackage;
public final class xq0 extends l87 {
    public final ar0 p;

    public xq0(ar0 ar0Var) {
        this.p = ar0Var;
    }

    @Override
    public final void invalidateSelf() {
        super.invalidateSelf();
        this.p.invalidate();
    }
}
