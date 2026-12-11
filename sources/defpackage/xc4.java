package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
public final class xc4 extends AnimatorListenerAdapter {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public xc4(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = obj2;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        Object obj = this.c;
        int i = this.b;
        Object obj2 = this.d;
        switch (b) {
            case 0:
                ed4 ed4Var = (ed4) obj2;
                ed4Var.H = i;
                ed4Var.I = 0.0f;
                ((fy3) obj).run();
                for (int i2 = 0; i2 < ed4Var.getChildCount(); i2++) {
                    ed4Var.getChildAt(i2).setAlpha(0.0f);
                    ed4Var.getChildAt(i2).setTranslationY(am.M(6.0f));
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ed4Var.K = ofFloat;
                ofFloat.addUpdateListener(new wc4(this, (byte) 1));
                ofFloat.addListener(new ni2(this, (byte) 24));
                ofFloat.setDuration(360L);
                ofFloat.setInterpolator(r63.h);
                ofFloat.start();
                return;
            default:
                jq jqVar = (jq) obj2;
                ((ye9) jqVar.d).scrollBy(0, i - ((int[]) obj)[0]);
                jqVar.c = null;
                return;
        }
    }
}
