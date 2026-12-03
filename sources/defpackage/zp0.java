package defpackage;
public final class zp0 extends g67 {
    public final cq0 p;

    public zp0(cq0 cq0Var) {
        this.p = cq0Var;
    }

    @Override
    public final void invalidateSelf() {
        super.invalidateSelf();
        this.p.invalidate();
    }
}
