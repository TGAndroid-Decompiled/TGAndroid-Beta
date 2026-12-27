package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class xia extends AnimatorListenerAdapter {
    public final byte a;
    public final zia b;

    public xia(zia ziaVar, byte b) {
        this.a = b;
        this.b = ziaVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        zia ziaVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                ziaVar.K = null;
                return;
            case 1:
                super.onAnimationEnd(animator);
                ziaVar.K = null;
                return;
            default:
                super.onAnimationEnd(animator);
                ziaVar.P = 0.0f;
                ziaVar.K = null;
                ziaVar.O = false;
                ziaVar.d(true, false);
                return;
        }
    }
}
