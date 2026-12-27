package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class w1b extends FrameLayout implements hrd {
    public t1b[] a;
    public vh7[] b;
    public int[] c;
    public u1b d;
    public int e;
    public boolean f;
    public boolean h;
    public Paint n;
    public boolean r;
    public int s;

    public static int a(int i) {
        if (an.S1()) {
            return (an.M(490.0f) - (an.M(2.0f) * (i - 1))) / i;
        }
        return (an.q.x - (an.M(2.0f) * (i - 1))) / i;
    }

    public final void b(int i, boolean z, boolean z2) {
        float f;
        t1b t1bVar = this.a[i];
        FrameLayout frameLayout = t1bVar.f;
        wk2 wk2Var = t1bVar.e;
        if (wk2Var.getVisibility() != 0) {
            wk2Var.setVisibility(0);
        }
        wk2Var.a(z, true);
        AnimatorSet animatorSet = t1bVar.h;
        if (animatorSet != null) {
            animatorSet.cancel();
            t1bVar.h = null;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        t1bVar.h = animatorSet2;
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
        t1bVar.h.setDuration(200L);
        t1bVar.h.addListener(new e59(t1bVar, (byte) 26));
        t1bVar.h.start();
    }

    public final void c(int i, int i2, vh7 vh7Var) {
        vh7[] vh7VarArr = this.b;
        vh7VarArr[i] = vh7Var;
        this.c[i] = i2;
        t1b[] t1bVarArr = this.a;
        if (vh7Var != null) {
            t1bVarArr[i].setVisibility(0);
            t1bVarArr[i].setMessageObject(vh7Var);
            return;
        }
        t1bVarArr[i].clearAnimation();
        t1bVarArr[i].setVisibility(4);
        vh7VarArr[i] = null;
    }

    public u1b getDelegate() {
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
            a = (View.MeasureSpec.getSize(i) - (an.M(2.0f) * (this.e - 1))) / this.e;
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
                M = an.M(2.0f);
            }
            layoutParams.topMargin = M;
            layoutParams.leftMargin = (an.M(2.0f) + a) * i4;
            if (i4 == this.e - 1) {
                if (an.S1()) {
                    layoutParams.width = an.M(490.0f) - ((an.M(2.0f) + a) * (this.e - 1));
                } else {
                    layoutParams.width = an.q.x - ((an.M(2.0f) + a) * (this.e - 1));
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
            i3 = an.M(2.0f);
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

    public void setDelegate(u1b u1bVar) {
        this.d = u1bVar;
    }

    public void setIsFirst(boolean z) {
        this.f = z;
    }

    public void setItemsCount(int i) {
        int i2;
        t1b[] t1bVarArr = this.a;
        for (int i3 = 0; i3 < t1bVarArr.length; i3++) {
            t1bVarArr[i3].clearAnimation();
            t1b t1bVar = t1bVarArr[i3];
            if (i3 < i) {
                i2 = 0;
            } else {
                i2 = 4;
            }
            t1bVar.setVisibility(i2);
        }
        this.e = i;
    }

    @Override
    public final void updateColors() {
        try {
            this.n.setColor(ord.v0(null, ord.ui, false));
            invalidate();
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
