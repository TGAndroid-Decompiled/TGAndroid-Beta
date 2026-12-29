package defpackage;
public final class z34 extends yv1 {
    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        ts1 ts1Var;
        super.onTransitionAnimationEnd(z, z2);
        if (z && (ts1Var = this.e0) != null) {
            ts1Var.n2();
            this.e0.postDelayed(new xy3(this, (byte) 10), 100L);
        }
    }
}
