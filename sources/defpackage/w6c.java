package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import org.telegram.ui.ActionBar.e;
public final class w6c extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final l7c c;

    public w6c(l7c l7cVar, boolean z, byte b) {
        this.a = b;
        this.c = l7cVar;
        this.b = z;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        float f;
        int i;
        byte b = this.a;
        l7c l7cVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                l7cVar.W0(f);
                if (z) {
                    l7cVar.r0.setVisibility(8);
                    return;
                }
                Activity parentActivity = l7cVar.getParentActivity();
                i = ((e) l7cVar).classGuid;
                ul.i3(parentActivity, i);
                l7cVar.s0.setVisibility(8);
                l7cVar.U0(true);
                return;
            default:
                if (!z) {
                    l7cVar.p0.setVisibility(8);
                    return;
                }
                return;
        }
    }
}
