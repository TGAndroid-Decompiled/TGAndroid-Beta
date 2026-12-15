package defpackage;

import android.os.Bundle;
public final class x36 extends p71 {
    public final om3 f;

    public x36(Bundle bundle, om3 om3Var) {
        super(bundle);
        this.f = om3Var;
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        if (z && !z2) {
            this.f.removeSelfFromStack();
        }
    }
}
