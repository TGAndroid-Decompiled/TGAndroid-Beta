package defpackage;
public final class w14 extends ov1 {
    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        as1 as1Var;
        super.onTransitionAnimationEnd(z, z2);
        if (z && (as1Var = this.a0) != null) {
            as1Var.h2();
            this.a0.postDelayed(new px3(this, (byte) 5), 100L);
        }
    }
}
