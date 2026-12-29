package defpackage;
public final class xpf extends u45 {
    public final xh2 H;

    public xpf(xh2 xh2Var, xh2 xh2Var2) {
        super(xh2Var, 1.0f);
        this.H = xh2Var2;
    }

    @Override
    public final void invalidateSelf() {
        super.invalidateSelf();
        this.H.invalidate();
    }
}
