package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class zue extends AnimatorListenerAdapter {
    public final byte a;
    public final ave b;

    public zue(ave aveVar, byte b) {
        this.a = b;
        this.b = aveVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ave aveVar = this.b;
        switch (b) {
            case 0:
                aveVar.b.s.setVisibility(8);
                return;
            default:
                aveVar.b.a.setVisibility(8);
                return;
        }
    }
}
