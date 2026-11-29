package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.KeyEvent;
import android.view.View;
public final class z27 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final float c;
    public final KeyEvent.Callback d;

    public z27(KeyEvent.Callback callback, boolean z, float f, byte b) {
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
                px9 px9Var = (px9) callback;
                qrb qrbVar = px9Var.e;
                px9Var.i0 = null;
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                px9Var.j0 = f;
                for (int i = 0; i < qrbVar.getChildCount(); i++) {
                    qrbVar.getChildAt(i).invalidate();
                }
                qrbVar.invalidate();
                px9Var.p();
                if (!z) {
                    float childCount = px9Var.l0 * qrbVar.getChildCount();
                    float f2 = this.c;
                    float scrollX = (px9Var.getScrollX() + f2) / (px9Var.k0 * qrbVar.getChildCount());
                    float measuredWidth = (childCount - px9Var.getMeasuredWidth()) / childCount;
                    if (scrollX > measuredWidth) {
                        f2 = 0.0f;
                        scrollX = measuredWidth;
                    }
                    float f3 = childCount * scrollX;
                    if (f3 - f2 < 0.0f) {
                        f3 = f2;
                    }
                    px9Var.m0 = (px9Var.getScrollX() + f2) - f3;
                    int i2 = (int) (f3 - f2);
                    px9Var.n0 = i2;
                    if (i2 < 0) {
                        px9Var.n0 = 0;
                    }
                    for (int i3 = 0; i3 < qrbVar.getChildCount(); i3++) {
                        View childAt = qrbVar.getChildAt(i3);
                        if (childAt instanceof r6b) {
                            ((r6b) childAt).setExpanded(false);
                        }
                        childAt.getLayoutParams().width = hm.L(33.0f);
                    }
                    px9Var.h0 = false;
                    px9Var.getLayoutParams().height = hm.L(36.0f);
                    qrbVar.requestLayout();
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
                a37 a37Var = ((b37) this.d).E;
                a37Var.setVisibility(0);
                if (this.b) {
                    float f = this.c;
                    a37Var.setScaleX(f);
                    a37Var.setScaleY(f);
                    return;
                }
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
