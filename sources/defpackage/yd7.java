package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.KeyEvent;
import android.view.View;
public final class yd7 extends AnimatorListenerAdapter {
    public final byte a;
    public final boolean b;
    public final float c;
    public final KeyEvent.Callback d;

    public yd7(KeyEvent.Callback callback, boolean z, float f, byte b) {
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
                bca bcaVar = (bca) callback;
                r7c r7cVar = bcaVar.e;
                bcaVar.l0 = null;
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                bcaVar.m0 = f;
                for (int i = 0; i < r7cVar.getChildCount(); i++) {
                    r7cVar.getChildAt(i).invalidate();
                }
                r7cVar.invalidate();
                bcaVar.p();
                if (!z) {
                    float childCount = bcaVar.o0 * r7cVar.getChildCount();
                    float f2 = this.c;
                    float scrollX = (bcaVar.getScrollX() + f2) / (bcaVar.n0 * r7cVar.getChildCount());
                    float measuredWidth = (childCount - bcaVar.getMeasuredWidth()) / childCount;
                    if (scrollX > measuredWidth) {
                        f2 = 0.0f;
                        scrollX = measuredWidth;
                    }
                    float f3 = childCount * scrollX;
                    if (f3 - f2 < 0.0f) {
                        f3 = f2;
                    }
                    bcaVar.p0 = (bcaVar.getScrollX() + f2) - f3;
                    int i2 = (int) (f3 - f2);
                    bcaVar.q0 = i2;
                    if (i2 < 0) {
                        bcaVar.q0 = 0;
                    }
                    for (int i3 = 0; i3 < r7cVar.getChildCount(); i3++) {
                        View childAt = r7cVar.getChildAt(i3);
                        if (childAt instanceof mmb) {
                            ((mmb) childAt).setExpanded(false);
                        }
                        childAt.getLayoutParams().width = cn.M(33.0f);
                    }
                    bcaVar.k0 = false;
                    bcaVar.getLayoutParams().height = cn.M(36.0f);
                    r7cVar.requestLayout();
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
                zd7 zd7Var = ((ae7) this.d).H;
                zd7Var.setVisibility(0);
                if (this.b) {
                    float f = this.c;
                    zd7Var.setScaleX(f);
                    zd7Var.setScaleY(f);
                    return;
                }
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
