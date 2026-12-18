package defpackage;
public final class x9d extends r75 {
    public final oj2 H;

    public x9d(oj2 oj2Var, oj2 oj2Var2) {
        super(oj2Var, 1.0f);
        this.H = oj2Var2;
    }

    @Override
    public final void invalidateSelf() {
        super.invalidateSelf();
        this.H.invalidate();
    }
}
