package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class zoa extends FrameLayout implements ptb {
    public voa[] a;
    public t87[] b;
    public int[] c;
    public woa d;
    public int e;
    public boolean f;
    public boolean h;
    public Paint n;
    public boolean r;
    public int s;

    public static int a(int i) {
        if (ol.P1()) {
            return (ol.M(490.0f) - (ol.M(2.0f) * (i - 1))) / i;
        }
        return (ol.q.x - (ol.M(2.0f) * (i - 1))) / i;
    }

    public final void b(int i, boolean z, boolean z2) {
        float f;
        voa voaVar = this.a[i];
        FrameLayout frameLayout = voaVar.f;
        di2 di2Var = voaVar.e;
        if (di2Var.getVisibility() != 0) {
            di2Var.setVisibility(0);
        }
        di2Var.a(z, true);
        AnimatorSet animatorSet = voaVar.h;
        if (animatorSet != null) {
            animatorSet.cancel();
            voaVar.h = null;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        voaVar.h = animatorSet2;
        float f2 = 0.81f;
        if (z) {
            f = 0.81f;
        } else {
            f = 1.0f;
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(frameLayout, View.SCALE_X, f);
        if (!z) {
            f2 = 1.0f;
        }
        animatorSet2.playTogether(ofFloat, ObjectAnimator.ofFloat(frameLayout, View.SCALE_Y, f2));
        voaVar.h.setDuration(200L);
        voaVar.h.addListener(new rb9(voaVar, (byte) 16));
        voaVar.h.start();
    }

    public final void c(int i, int i2, t87 t87Var) {
        t87[] t87VarArr = this.b;
        t87VarArr[i] = t87Var;
        this.c[i] = i2;
        voa[] voaVarArr = this.a;
        if (t87Var != null) {
            voaVarArr[i].setVisibility(0);
            voaVarArr[i].setMessageObject(t87Var);
            return;
        }
        voaVarArr[i].clearAnimation();
        voaVarArr[i].setVisibility(4);
        t87VarArr[i] = null;
    }

    public woa getDelegate() {
        return this.d;
    }

    @Override
    public final void invalidate() {
        for (int i = 0; i < 6; i++) {
            this.a[i].invalidate();
        }
        super.invalidate();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int a;
        int M;
        View[] viewArr = this.a;
        if (this.r) {
            a = (View.MeasureSpec.getSize(i) - (ol.M(2.0f) * (this.e - 1))) / this.e;
        } else {
            a = a(this.e);
        }
        this.h = true;
        int i3 = 0;
        for (int i4 = 0; i4 < this.e; i4++) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewArr[i4].getLayoutParams();
            if (this.f) {
                M = 0;
            } else {
                M = ol.M(2.0f);
            }
            layoutParams.topMargin = M;
            layoutParams.leftMargin = (ol.M(2.0f) + a) * i4;
            if (i4 == this.e - 1) {
                if (ol.P1()) {
                    layoutParams.width = ol.M(490.0f) - ((ol.M(2.0f) + a) * (this.e - 1));
                } else {
                    layoutParams.width = ol.q.x - ((ol.M(2.0f) + a) * (this.e - 1));
                }
            } else {
                layoutParams.width = a;
            }
            layoutParams.height = a;
            layoutParams.gravity = 51;
            viewArr[i4].setLayoutParams(layoutParams);
        }
        this.h = false;
        if (!this.f) {
            i3 = ol.M(2.0f);
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i3 + a, 1073741824));
    }

    @Override
    public final void requestLayout() {
        if (this.h) {
            return;
        }
        super.requestLayout();
    }

    public void setDelegate(woa woaVar) {
        this.d = woaVar;
    }

    public void setIsFirst(boolean z) {
        this.f = z;
    }

    public void setItemsCount(int i) {
        int i2;
        voa[] voaVarArr = this.a;
        for (int i3 = 0; i3 < voaVarArr.length; i3++) {
            voaVarArr[i3].clearAnimation();
            voa voaVar = voaVarArr[i3];
            if (i3 < i) {
                i2 = 0;
            } else {
                i2 = 4;
            }
            voaVar.setVisibility(i2);
        }
        this.e = i;
    }

    @Override
    public final void updateColors() {
        try {
            this.n.setColor(xtb.w0(null, xtb.Ci, false));
            invalidate();
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
