package defpackage;
public final class w04 extends cv1 {
    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        pr1 pr1Var;
        super.onTransitionAnimationEnd(z, z2);
        if (z && (pr1Var = this.a0) != null) {
            pr1Var.h2();
            this.a0.postDelayed(new uw3(this, (byte) 4), 100L);
        }
    }
}
