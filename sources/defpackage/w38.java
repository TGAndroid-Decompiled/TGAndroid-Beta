package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.graphics.Point;
import android.util.Property;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.animation.DecelerateInterpolator;
import java.util.ArrayList;
public final class w38 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final int a;
    public final int b;
    public final nk5 c;
    public final d48 d;

    public w38(d48 d48Var, int i, int i2, nk5 nk5Var) {
        this.d = d48Var;
        this.a = i;
        this.b = i2;
        this.c = nk5Var;
    }

    @Override
    public final void onGlobalLayout() {
        float f;
        int M;
        float f2;
        b6 b6Var;
        int[] iArr;
        double d;
        View view;
        AnimatorSet animatorSet;
        float f3;
        float f4;
        float f5;
        float f6;
        long j;
        d48 d48Var = this.d;
        b6 b6Var2 = d48Var.e;
        ArrayList arrayList = d48Var.a0;
        int[] iArr2 = d48Var.i0;
        n79 n79Var = d48Var.N;
        d48Var.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        if (!d48Var.Q && d48Var.isAttachedToWindow()) {
            d48Var.setAlpha(1.0f);
            n79Var.getAnimatedDrawable().J(0, false, false);
            n79Var.getAnimatedDrawable().L(37);
            n79Var.d();
            d48Var.o(true);
            ol.e3(new nf7(this, (byte) 25), 350L);
            AnimatorSet animatorSet2 = new AnimatorSet();
            d48Var.R = animatorSet2;
            ArrayList arrayList2 = new ArrayList();
            Point point = ol.q;
            int i = point.x;
            int i2 = point.y + ol.m;
            int i3 = this.a;
            int i4 = i - i3;
            int i5 = i4 * i4;
            int i6 = this.b;
            int i7 = i2 - i6;
            int i8 = i7 * i7;
            int i9 = i3 * i3;
            int i10 = 1;
            int i11 = i6 * i6;
            double max = Math.max(Math.max(Math.max(Math.sqrt(i8 + i5), Math.sqrt(i8 + i9)), Math.sqrt(i9 + i11)), Math.sqrt(i11 + i5));
            arrayList.clear();
            int childCount = b6Var2.getChildCount();
            int i12 = 0;
            while (i12 < childCount) {
                View childAt = b6Var2.getChildAt(i12);
                childAt.setScaleX(0.7f);
                childAt.setScaleY(0.7f);
                childAt.setAlpha(0.0f);
                ?? obj = new Object();
                childAt.getLocationInWindow(iArr2);
                int measuredWidth = i3 - ((childAt.getMeasuredWidth() / 2) + iArr2[0]);
                int measuredHeight = i6 - ((childAt.getMeasuredHeight() / 2) + iArr2[i10]);
                obj.b = ((float) Math.sqrt((measuredHeight * measuredHeight) + (measuredWidth * measuredWidth))) - ol.M(40.0f);
                if (i12 != -1) {
                    animatorSet = new AnimatorSet();
                    Property property = View.SCALE_X;
                    b6Var = b6Var2;
                    float[] fArr = new float[i10];
                    fArr[0] = 1.0f;
                    view = childAt;
                    iArr = iArr2;
                    animatorSet.playTogether(ObjectAnimator.ofFloat(view, property, fArr), ObjectAnimator.ofFloat(view, View.SCALE_Y, 1.0f));
                    d = max;
                    animatorSet.setDuration(140L);
                    animatorSet.setInterpolator(new DecelerateInterpolator());
                } else {
                    b6Var = b6Var2;
                    iArr = iArr2;
                    d = max;
                    view = childAt;
                    animatorSet = null;
                }
                AnimatorSet animatorSet3 = new AnimatorSet();
                obj.a = animatorSet3;
                Property property2 = View.SCALE_X;
                if (i12 == -1) {
                    f3 = 1.0f;
                    f4 = 0.9f;
                } else {
                    f3 = 1.04f;
                    f4 = 0.6f;
                }
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, property2, f4, f3);
                Property property3 = View.SCALE_Y;
                if (i12 == -1) {
                    f5 = 1.0f;
                    f6 = 0.9f;
                } else {
                    f5 = 1.04f;
                    f6 = 0.6f;
                }
                animatorSet3.playTogether(ofFloat, ObjectAnimator.ofFloat(view, property3, f6, f5), ObjectAnimator.ofFloat(view, View.ALPHA, 0.0f, 1.0f));
                obj.a.addListener(new zd5(animatorSet, (byte) 26));
                AnimatorSet animatorSet4 = obj.a;
                if (i12 == -1) {
                    j = 232;
                } else {
                    j = 200;
                }
                animatorSet4.setDuration(j);
                obj.a.setInterpolator(new DecelerateInterpolator());
                arrayList.add(obj);
                i12++;
                b6Var2 = b6Var;
                iArr2 = iArr;
                max = d;
                i10 = 1;
            }
            final double d2 = max;
            arrayList2.add(ObjectAnimator.ofFloat(d48Var.w, View.ALPHA, 0.0f, 1.0f));
            ValueAnimator ofFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
            arrayList2.add(ofFloat2);
            ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                @Override
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    d48 d48Var2 = w38.this.d;
                    double animatedFraction = d2 * valueAnimator.getAnimatedFraction();
                    int i13 = 0;
                    while (true) {
                        ArrayList arrayList3 = d48Var2.a0;
                        if (i13 < arrayList3.size()) {
                            z38 z38Var = (z38) arrayList3.get(i13);
                            if (z38Var.b <= animatedFraction) {
                                z38Var.a.start();
                                arrayList3.remove(i13);
                                i13--;
                            }
                            i13++;
                        } else {
                            return;
                        }
                    }
                }
            });
            j63 j63Var = j63.h;
            animatorSet2.setInterpolator(j63Var);
            animatorSet2.setDuration(500L);
            ValueAnimator ofFloat3 = ValueAnimator.ofFloat(d48Var.b0, 1.0f);
            ofFloat3.addUpdateListener(new lt7(this, (byte) 4));
            ofFloat3.addListener(new v38(this, (byte) 0));
            ofFloat3.setDuration(420L);
            ofFloat3.setInterpolator(j63Var);
            arrayList2.add(ofFloat3);
            animatorSet2.playTogether(arrayList2);
            animatorSet2.addListener(new v38(this, (byte) 1));
            animatorSet2.start();
            AnimatorSet animatorSet5 = new AnimatorSet();
            d48Var.S = animatorSet5;
            animatorSet5.setDuration(332L);
            if (!ol.P1() && d48Var.getContext().getResources().getConfiguration().orientation == 2) {
                if (lka.p == 0) {
                    f2 = i / 2.0f;
                } else {
                    f2 = i;
                }
                f = f2 / 2.0f;
                M = ol.M(30.0f);
            } else {
                f = i / 2.0f;
                M = ol.M(29.0f);
            }
            animatorSet5.playTogether(ObjectAnimator.ofFloat(n79Var, View.TRANSLATION_X, i3 - ol.M(29.0f), f - M), ObjectAnimator.ofFloat(n79Var, View.TRANSLATION_Y, i6 - ol.M(29.0f), d48Var.M), ObjectAnimator.ofFloat(n79Var, View.SCALE_X, 0.5f, 1.0f), ObjectAnimator.ofFloat(n79Var, View.SCALE_Y, 0.5f, 1.0f));
            animatorSet5.setInterpolator(j63.g);
            animatorSet5.start();
        }
    }
}
