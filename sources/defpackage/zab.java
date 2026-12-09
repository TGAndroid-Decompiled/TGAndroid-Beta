package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class zab extends AnimatorListenerAdapter {
    public final byte a;
    public final abb b;

    public zab(abb abbVar, byte b) {
        this.a = b;
        this.b = abbVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        abb abbVar = this.b;
        switch (b) {
            case 0:
                abbVar.E = 1.0f;
                abbVar.invalidate();
                abbVar.H = null;
                return;
            case 1:
                abbVar.m(((Float) abbVar.w.getAnimatedValue()).floatValue());
                abbVar.w = null;
                return;
            default:
                super.onAnimationEnd(animator);
                abbVar.G = null;
                return;
        }
    }
}
