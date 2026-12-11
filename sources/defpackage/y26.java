package defpackage;

import android.os.Bundle;
public final class y26 extends m71 {
    public final am3 f;

    public y26(Bundle bundle, am3 am3Var) {
        super(bundle);
        this.f = am3Var;
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        if (z && !z2) {
            this.f.removeSelfFromStack();
        }
    }
}
