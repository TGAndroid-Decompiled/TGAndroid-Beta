package defpackage;
public final class y34 extends yv1 {
    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        rs1 rs1Var;
        super.onTransitionAnimationEnd(z, z2);
        if (z && (rs1Var = this.e0) != null) {
            rs1Var.n2();
            this.e0.postDelayed(new wy3(this, (byte) 10), 100L);
        }
    }
}
