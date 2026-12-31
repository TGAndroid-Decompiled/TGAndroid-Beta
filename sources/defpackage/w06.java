package defpackage;

import android.os.Bundle;
public final class w06 extends k71 {
    public final jl3 f;

    public w06(Bundle bundle, jl3 jl3Var) {
        super(bundle);
        this.f = jl3Var;
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        super.onTransitionAnimationEnd(z, z2);
        if (z && !z2) {
            this.f.removeSelfFromStack();
        }
    }
}
