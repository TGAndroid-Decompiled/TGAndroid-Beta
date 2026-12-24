package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class whc extends AnimatorListenerAdapter {
    public final byte a;
    public final aic b;

    public whc(aic aicVar, byte b) {
        this.a = b;
        this.b = aicVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        aic aicVar = this.b;
        switch (b) {
            case 0:
                aicVar.w = 0;
                aicVar.n.setVisibility(8);
                return;
            case 1:
                aicVar.w = 0;
                return;
            default:
                aicVar.J.setVisibility(8);
                return;
        }
    }
}
