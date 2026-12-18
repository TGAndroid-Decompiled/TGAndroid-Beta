package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import org.telegram.ui.ActionBar.e;
public final class whc extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final lic c;

    public whc(lic licVar, boolean z, byte b) {
        this.a = b;
        this.c = licVar;
        this.b = z;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        float f;
        int i;
        byte b = this.a;
        lic licVar = this.c;
        boolean z = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                licVar.e1(f);
                if (z) {
                    licVar.u0.setVisibility(8);
                    return;
                }
                Activity parentActivity = licVar.getParentActivity();
                i = ((e) licVar).classGuid;
                cm.j3(parentActivity, i);
                licVar.v0.setVisibility(8);
                licVar.c1(true);
                return;
            default:
                if (!z) {
                    licVar.s0.setVisibility(8);
                    return;
                }
                return;
        }
    }
}
