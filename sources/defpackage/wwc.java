package defpackage;
public final class wwc extends t15 {
    public final km1 E;

    public wwc(km1 km1Var, km1 km1Var2) {
        super(km1Var, 1.0f);
        this.E = km1Var2;
    }

    @Override
    public final void invalidateSelf() {
        super.invalidateSelf();
        this.E.invalidate();
    }
}
