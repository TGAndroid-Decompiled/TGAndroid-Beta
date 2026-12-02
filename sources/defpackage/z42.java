package defpackage;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;
public final class z42 implements ViewTreeObserver.OnPreDrawListener {
    public final byte a;
    public final ln4 b;
    public final int c;
    public final Object d;

    public z42(Object obj, ln4 ln4Var, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.b = ln4Var;
        this.c = i;
    }

    @Override
    public final boolean onPreDraw() {
        int i;
        byte b = this.a;
        int i2 = this.c;
        ln4 ln4Var = this.b;
        Object obj = this.d;
        int i3 = 2;
        int i4 = 0;
        switch (b) {
            case 0:
                b52 b52Var = (b52) obj;
                c52 c52Var = b52Var.Y;
                c52Var.getViewTreeObserver().removeOnPreDrawListener(this);
                int childCount = c52Var.K.getChildCount();
                AnimatorSet animatorSet = new AnimatorSet();
                for (int i5 = 0; i5 < childCount; i5++) {
                    View childAt = c52Var.K.getChildAt(i5);
                    if (ln4Var != null) {
                        c52Var.K.getClass();
                        if (RecyclerView.S(childAt) < i2) {
                        }
                    }
                    childAt.setAlpha(0.0f);
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(childAt, View.ALPHA, 0.0f, 1.0f);
                    ofFloat.setStartDelay((int) ((Math.min(c52Var.K.getMeasuredHeight(), Math.max(0, childAt.getTop())) / c52Var.K.getMeasuredHeight()) * 100.0f));
                    ofFloat.setDuration(200L);
                    animatorSet.playTogether(ofFloat);
                }
                animatorSet.addListener(new y42(this));
                b52Var.V.d();
                animatorSet.start();
                if (ln4Var != null && ln4Var.getParent() == null) {
                    c52Var.K.addView(ln4Var);
                    ad9 layoutManager = c52Var.K.getLayoutManager();
                    if (layoutManager != null) {
                        layoutManager.L(ln4Var);
                        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(ln4Var, View.ALPHA, ln4Var.getAlpha(), 0.0f);
                        ofFloat2.addListener(new y42(this, layoutManager));
                        ofFloat2.start();
                    }
                }
                return true;
            case 1:
                rh2 rh2Var = (rh2) obj;
                rh2Var.c.getViewTreeObserver().removeOnPreDrawListener(this);
                int childCount2 = rh2Var.c.getChildCount();
                AnimatorSet animatorSet2 = new AnimatorSet();
                for (int i6 = 0; i6 < childCount2; i6++) {
                    View childAt2 = rh2Var.c.getChildAt(i6);
                    if (childAt2 != ln4Var) {
                        rh2Var.c.getClass();
                        if (RecyclerView.S(childAt2) >= i2) {
                            childAt2.setAlpha(0.0f);
                            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(childAt2, View.ALPHA, 0.0f, 1.0f);
                            ofFloat3.setStartDelay((int) ((Math.min(rh2Var.c.getMeasuredHeight(), Math.max(0, childAt2.getTop())) / rh2Var.c.getMeasuredHeight()) * 100.0f));
                            ofFloat3.setDuration(200L);
                            animatorSet2.playTogether(ofFloat3);
                        }
                    }
                }
                if (ln4Var != null && ln4Var.getParent() == null) {
                    rh2Var.c.addView(ln4Var);
                    ad9 layoutManager2 = rh2Var.c.getLayoutManager();
                    if (layoutManager2 != null) {
                        layoutManager2.L(ln4Var);
                        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(ln4Var, View.ALPHA, ln4Var.getAlpha(), 0.0f);
                        ofFloat4.addListener(new z81(this, layoutManager2));
                        ofFloat4.start();
                    }
                }
                animatorSet2.start();
                return true;
            case 2:
                int i7 = 0;
                float f = 0.0f;
                uj4 uj4Var = (uj4) obj;
                uj4Var.getViewTreeObserver().removeOnPreDrawListener(this);
                ru ruVar = uj4Var.b;
                int childCount3 = ruVar.getChildCount();
                AnimatorSet animatorSet3 = new AnimatorSet();
                int i8 = 0;
                while (i8 < childCount3) {
                    View childAt3 = ruVar.getChildAt(i8);
                    if (ln4Var != null) {
                        ruVar.getClass();
                        if (RecyclerView.S(childAt3) < i2) {
                            i8++;
                            f = 0.0f;
                            i7 = 0;
                        }
                    }
                    childAt3.setAlpha(f);
                    ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(childAt3, View.ALPHA, 0.0f, 1.0f);
                    ofFloat5.setStartDelay((int) ((Math.min(ruVar.getMeasuredHeight(), Math.max(i7, childAt3.getTop())) / ruVar.getMeasuredHeight()) * 100.0f));
                    ofFloat5.setDuration(200L);
                    animatorSet3.playTogether(ofFloat5);
                    i8++;
                    f = 0.0f;
                    i7 = 0;
                }
                animatorSet3.addListener(new jj4(this));
                uj4Var.m0.d();
                animatorSet3.start();
                if (ln4Var != null && ln4Var.getParent() == null) {
                    ruVar.addView(ln4Var);
                    ad9 layoutManager3 = ruVar.getLayoutManager();
                    if (layoutManager3 != null) {
                        layoutManager3.L(ln4Var);
                        ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(ln4Var, View.ALPHA, ln4Var.getAlpha(), 0.0f);
                        ofFloat6.addListener(new jj4(this, layoutManager3));
                        ofFloat6.start();
                    }
                }
                return true;
            default:
                qb9 qb9Var = (qb9) obj;
                SparseArray sparseArray = qb9Var.b;
                mc9 mc9Var = qb9Var.a;
                mc9Var.getViewTreeObserver().removeOnPreDrawListener(this);
                qb9Var.h.remove(this);
                int childCount4 = mc9Var.getChildCount();
                AnimatorSet animatorSet4 = new AnimatorSet();
                int i9 = 0;
                while (i9 < childCount4) {
                    View childAt4 = mc9Var.getChildAt(i9);
                    mc9Var.getClass();
                    int S = RecyclerView.S(childAt4);
                    if (childAt4 != ln4Var && S >= i2 - 1 && sparseArray.get(S, null) == null) {
                        sparseArray.put(S, Float.valueOf(0.0f));
                        qb9Var.d = true;
                        mc9Var.invalidate();
                        float[] fArr = new float[i3];
                        
                        fArr[0] = 0.0f;
                        fArr[1] = 1.0f;
                        ValueAnimator ofFloat7 = ValueAnimator.ofFloat(fArr);
                        i = i4;
                        ofFloat7.addUpdateListener(new ay0(this, S, (byte) 3));
                        ofFloat7.addListener(new pn(this, S, (byte) 8));
                        ofFloat7.setStartDelay((int) ((Math.min(mc9Var.getMeasuredHeight(), Math.max(i4, childAt4.getTop())) / mc9Var.getMeasuredHeight()) * 100.0f));
                        ofFloat7.setDuration(200L);
                        Animator[] animatorArr = new Animator[1];
                        animatorArr[i] = ofFloat7;
                        animatorSet4.playTogether(animatorArr);
                    } else {
                        i = i4;
                    }
                    i9++;
                    i4 = i;
                    i3 = 2;
                }
                boolean z = i4;
                qb9Var.g.add(animatorSet4);
                animatorSet4.start();
                animatorSet4.addListener(new aj8(this, animatorSet4, (byte) 8));
                return z;
        }
    }
}
