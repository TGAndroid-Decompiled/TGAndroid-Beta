package defpackage;
public final class zr0 extends df7 {
    public final cs0 p;

    public zr0(cs0 cs0Var) {
        this.p = cs0Var;
    }

    @Override
    public final void invalidateSelf() {
        super.invalidateSelf();
        this.p.invalidate();
    }
}
