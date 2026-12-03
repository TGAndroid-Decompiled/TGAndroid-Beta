package defpackage;
public final class yp0 extends e67 {
    public final bq0 p;

    public yp0(bq0 bq0Var) {
        this.p = bq0Var;
    }

    @Override
    public final void invalidateSelf() {
        super.invalidateSelf();
        this.p.invalidate();
    }
}
