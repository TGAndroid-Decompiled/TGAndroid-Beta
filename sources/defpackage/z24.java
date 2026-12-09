package defpackage;
public final class z24 extends kw1 {
    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        ys1 ys1Var;
        super.onTransitionAnimationEnd(z, z2);
        if (z && (ys1Var = this.a0) != null) {
            ys1Var.g2();
            this.a0.postDelayed(new ux3(this, (byte) 8), 100L);
        }
    }
}
