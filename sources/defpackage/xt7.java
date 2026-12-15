package defpackage;

import android.animation.ValueAnimator;
import android.view.ViewTreeObserver;
import android.widget.LinearLayout;
public final class xt7 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final LinearLayout a;
    public final int[] b;
    public final int c;
    public final int d;
    public final ValueAnimator[] e;
    public final float[] f;
    public final v06 h;

    public xt7(LinearLayout linearLayout, int[] iArr, int i, int i2, ValueAnimator[] valueAnimatorArr, float[] fArr, v06 v06Var) {
        this.a = linearLayout;
        this.b = iArr;
        this.c = i;
        this.d = i2;
        this.e = valueAnimatorArr;
        this.f = fArr;
        this.h = v06Var;
    }

    @Override
    public final void onGlobalLayout() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xt7.onGlobalLayout():void");
    }
}
