package defpackage;
public final class zad extends y85 {
    public final qk2 H;

    public zad(qk2 qk2Var, qk2 qk2Var2) {
        super(qk2Var, 1.0f);
        this.H = qk2Var2;
    }

    @Override
    public final void invalidateSelf() {
        super.invalidateSelf();
        this.H.invalidate();
    }
}
