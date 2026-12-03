package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.KeyEvent;
import android.view.View;
public final class y47 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final float c;
    public final KeyEvent.Callback d;

    public y47(KeyEvent.Callback callback, boolean z, float f, byte b) {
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
                g0a g0aVar = (g0a) callback;
                kub kubVar = g0aVar.e;
                g0aVar.i0 = null;
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                g0aVar.j0 = f;
                for (int i = 0; i < kubVar.getChildCount(); i++) {
                    kubVar.getChildAt(i).invalidate();
                }
                kubVar.invalidate();
                g0aVar.p();
                if (!z) {
                    float childCount = g0aVar.l0 * kubVar.getChildCount();
                    float f2 = this.c;
                    float scrollX = (g0aVar.getScrollX() + f2) / (g0aVar.k0 * kubVar.getChildCount());
                    float measuredWidth = (childCount - g0aVar.getMeasuredWidth()) / childCount;
                    if (scrollX > measuredWidth) {
                        f2 = 0.0f;
                        scrollX = measuredWidth;
                    }
                    float f3 = childCount * scrollX;
                    if (f3 - f2 < 0.0f) {
                        f3 = f2;
                    }
                    g0aVar.m0 = (g0aVar.getScrollX() + f2) - f3;
                    int i2 = (int) (f3 - f2);
                    g0aVar.n0 = i2;
                    if (i2 < 0) {
                        g0aVar.n0 = 0;
                    }
                    for (int i3 = 0; i3 < kubVar.getChildCount(); i3++) {
                        View childAt = kubVar.getChildAt(i3);
                        if (childAt instanceof o9b) {
                            ((o9b) childAt).setExpanded(false);
                        }
                        childAt.getLayoutParams().width = ol.M(33.0f);
                    }
                    g0aVar.h0 = false;
                    g0aVar.getLayoutParams().height = ol.M(36.0f);
                    kubVar.requestLayout();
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
                z47 z47Var = ((a57) this.d).E;
                z47Var.setVisibility(0);
                if (this.b) {
                    float f = this.c;
                    z47Var.setScaleX(f);
                    z47Var.setScaleY(f);
                    return;
                }
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
