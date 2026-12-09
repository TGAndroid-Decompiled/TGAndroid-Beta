package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
public final class yc4 extends AnimatorListenerAdapter {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public yc4(Object obj, int i, Object obj2, byte b) {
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
                fd4 fd4Var = (fd4) obj2;
                fd4Var.H = i;
                fd4Var.I = 0.0f;
                ((ux3) obj).run();
                for (int i2 = 0; i2 < fd4Var.getChildCount(); i2++) {
                    fd4Var.getChildAt(i2).setAlpha(0.0f);
                    fd4Var.getChildAt(i2).setTranslationY(bm.M(6.0f));
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                fd4Var.K = ofFloat;
                ofFloat.addUpdateListener(new gc4(this, (byte) 3));
                ofFloat.addListener(new ni2(this, (byte) 24));
                ofFloat.setDuration(360L);
                ofFloat.setInterpolator(t63.h);
                ofFloat.start();
                return;
            default:
                jq jqVar = (jq) obj2;
                ((hf9) jqVar.d).scrollBy(0, i - ((int[]) obj)[0]);
                jqVar.c = null;
                return;
        }
    }
}
