package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
public final class yaa extends AnimatorListenerAdapter {
    public final byte a;
    public final aba b;

    public yaa(aba abaVar, byte b) {
        this.a = b;
        this.b = abaVar;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        aba abaVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                abaVar.K = null;
                return;
            case 1:
                super.onAnimationEnd(animator);
                abaVar.K = null;
                return;
            default:
                super.onAnimationEnd(animator);
                abaVar.P = 0.0f;
                abaVar.K = null;
                abaVar.O = false;
                abaVar.d(true, false);
                return;
        }
    }
}
