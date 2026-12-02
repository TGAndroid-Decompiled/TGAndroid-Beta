package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.KeyEvent;
import android.view.View;
public final class z47 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final float c;
    public final KeyEvent.Callback d;

    public z47(KeyEvent.Callback callback, boolean z, float f, byte b) {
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
                h0a h0aVar = (h0a) callback;
                lub lubVar = h0aVar.e;
                h0aVar.i0 = null;
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                h0aVar.j0 = f;
                for (int i = 0; i < lubVar.getChildCount(); i++) {
                    lubVar.getChildAt(i).invalidate();
                }
                lubVar.invalidate();
                h0aVar.p();
                if (!z) {
                    float childCount = h0aVar.l0 * lubVar.getChildCount();
                    float f2 = this.c;
                    float scrollX = (h0aVar.getScrollX() + f2) / (h0aVar.k0 * lubVar.getChildCount());
                    float measuredWidth = (childCount - h0aVar.getMeasuredWidth()) / childCount;
                    if (scrollX > measuredWidth) {
                        f2 = 0.0f;
                        scrollX = measuredWidth;
                    }
                    float f3 = childCount * scrollX;
                    if (f3 - f2 < 0.0f) {
                        f3 = f2;
                    }
                    h0aVar.m0 = (h0aVar.getScrollX() + f2) - f3;
                    int i2 = (int) (f3 - f2);
                    h0aVar.n0 = i2;
                    if (i2 < 0) {
                        h0aVar.n0 = 0;
                    }
                    for (int i3 = 0; i3 < lubVar.getChildCount(); i3++) {
                        View childAt = lubVar.getChildAt(i3);
                        if (childAt instanceof p9b) {
                            ((p9b) childAt).setExpanded(false);
                        }
                        childAt.getLayoutParams().width = ol.M(33.0f);
                    }
                    h0aVar.h0 = false;
                    h0aVar.getLayoutParams().height = ol.M(36.0f);
                    lubVar.requestLayout();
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
                a57 a57Var = ((b57) this.d).E;
                a57Var.setVisibility(0);
                if (this.b) {
                    float f = this.c;
                    a57Var.setScaleX(f);
                    a57Var.setScaleY(f);
                    return;
                }
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
