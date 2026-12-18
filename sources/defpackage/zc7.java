package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.KeyEvent;
import android.view.View;
public final class zc7 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final float c;
    public final KeyEvent.Callback d;

    public zc7(KeyEvent.Callback callback, boolean z, float f, byte b) {
        this.a = b;
        this.d = callback;
        this.b = z;
        this.c = f;
    }

    @Override
    public final void onAnimationEnd(Animator animator) {
        float f;
        byte b = this.a;
        boolean z = this.b;
        KeyEvent.Callback callback = this.d;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                if (!z) {
                    super/*android.app.Dialog*/.dismiss();
                    return;
                }
                return;
            default:
                nba nbaVar = (nba) callback;
                y6c y6cVar = nbaVar.e;
                nbaVar.l0 = null;
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                nbaVar.m0 = f;
                for (int i = 0; i < y6cVar.getChildCount(); i++) {
                    y6cVar.getChildAt(i).invalidate();
                }
                y6cVar.invalidate();
                nbaVar.p();
                if (!z) {
                    float childCount = nbaVar.o0 * y6cVar.getChildCount();
                    float f2 = this.c;
                    float scrollX = (nbaVar.getScrollX() + f2) / (nbaVar.n0 * y6cVar.getChildCount());
                    float measuredWidth = (childCount - nbaVar.getMeasuredWidth()) / childCount;
                    if (scrollX > measuredWidth) {
                        f2 = 0.0f;
                        scrollX = measuredWidth;
                    }
                    float f3 = childCount * scrollX;
                    if (f3 - f2 < 0.0f) {
                        f3 = f2;
                    }
                    nbaVar.p0 = (nbaVar.getScrollX() + f2) - f3;
                    int i2 = (int) (f3 - f2);
                    nbaVar.q0 = i2;
                    if (i2 < 0) {
                        nbaVar.q0 = 0;
                    }
                    for (int i3 = 0; i3 < y6cVar.getChildCount(); i3++) {
                        View childAt = y6cVar.getChildAt(i3);
                        if (childAt instanceof nlb) {
                            ((nlb) childAt).setExpanded(false);
                        }
                        childAt.getLayoutParams().width = cm.M(33.0f);
                    }
                    nbaVar.k0 = false;
                    nbaVar.getLayoutParams().height = cm.M(36.0f);
                    y6cVar.requestLayout();
                    return;
                }
                return;
        }
    }

    @Override
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                super.onAnimationStart(animator);
                ad7 ad7Var = ((bd7) this.d).H;
                ad7Var.setVisibility(0);
                if (this.b) {
                    float f = this.c;
                    ad7Var.setScaleX(f);
                    ad7Var.setScaleY(f);
                    return;
                }
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
