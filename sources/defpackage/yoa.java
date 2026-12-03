package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
public final class yoa extends FrameLayout implements otb {
    public uoa[] a;
    public s87[] b;
    public int[] c;
    public voa d;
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
        uoa uoaVar = this.a[i];
        FrameLayout frameLayout = uoaVar.f;
        di2 di2Var = uoaVar.e;
        if (di2Var.getVisibility() != 0) {
            di2Var.setVisibility(0);
        }
        di2Var.a(z, true);
        AnimatorSet animatorSet = uoaVar.h;
        if (animatorSet != null) {
            animatorSet.cancel();
            uoaVar.h = null;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        uoaVar.h = animatorSet2;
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
        uoaVar.h.setDuration(200L);
        uoaVar.h.addListener(new qb9(uoaVar, (byte) 16));
        uoaVar.h.start();
    }

    public final void c(int i, int i2, s87 s87Var) {
        s87[] s87VarArr = this.b;
        s87VarArr[i] = s87Var;
        this.c[i] = i2;
        uoa[] uoaVarArr = this.a;
        if (s87Var != null) {
            uoaVarArr[i].setVisibility(0);
            uoaVarArr[i].setMessageObject(s87Var);
            return;
        }
        uoaVarArr[i].clearAnimation();
        uoaVarArr[i].setVisibility(4);
        s87VarArr[i] = null;
    }

    public voa getDelegate() {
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

    public void setDelegate(voa voaVar) {
        this.d = voaVar;
    }

    public void setIsFirst(boolean z) {
        this.f = z;
    }

    public void setItemsCount(int i) {
        int i2;
        uoa[] uoaVarArr = this.a;
        for (int i3 = 0; i3 < uoaVarArr.length; i3++) {
            uoaVarArr[i3].clearAnimation();
            uoa uoaVar = uoaVarArr[i3];
            if (i3 < i) {
                i2 = 0;
            } else {
                i2 = 4;
            }
            uoaVar.setVisibility(i2);
        }
        this.e = i;
    }

    @Override
    public final void updateColors() {
        try {
            this.n.setColor(wtb.w0(null, wtb.Ci, false));
            invalidate();
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
