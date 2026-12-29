package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;
public final class z42 implements ViewTreeObserver.OnPreDrawListener {
    public final byte a;
    public final lp4 b;
    public final int c;
    public final Object d;

    public z42(Object obj, lp4 lp4Var, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.b = lp4Var;
        this.c = i;
    }

    @Override
    public final boolean onPreDraw() {
        byte b = this.a;
        int i = this.c;
        lp4 lp4Var = this.b;
        Object obj = this.d;
        int i2 = 2;
        switch (b) {
            case 0:
                b52 b52Var = (b52) obj;
                c52 c52Var = b52Var.b0;
                c52Var.getViewTreeObserver().removeOnPreDrawListener(this);
                int childCount = c52Var.N.getChildCount();
                AnimatorSet animatorSet = new AnimatorSet();
                for (int i3 = 0; i3 < childCount; i3++) {
                    View childAt = c52Var.N.getChildAt(i3);
                    if (lp4Var != null) {
                        c52Var.N.getClass();
                        if (RecyclerView.U(childAt) < i) {
                        }
                    }
                    childAt.setAlpha(0.0f);
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(childAt, View.ALPHA, 0.0f, 1.0f);
                    ofFloat.setStartDelay((int) ((Math.min(c52Var.N.getMeasuredHeight(), Math.max(0, childAt.getTop())) / c52Var.N.getMeasuredHeight()) * 100.0f));
                    ofFloat.setDuration(200L);
                    animatorSet.playTogether(ofFloat);
                }
                animatorSet.addListener(new y42(this));
                b52Var.Y.d();
                animatorSet.start();
                if (lp4Var != null && lp4Var.getParent() == null) {
                    c52Var.N.addView(lp4Var);
                    nh9 layoutManager = c52Var.N.getLayoutManager();
                    if (layoutManager != null) {
                        layoutManager.L(lp4Var);
                        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(lp4Var, View.ALPHA, lp4Var.getAlpha(), 0.0f);
                        ofFloat2.addListener(new y42(this, layoutManager));
                        ofFloat2.start();
                    }
                }
                return true;
            case 1:
                vh2 vh2Var = (vh2) obj;
                vh2Var.c.getViewTreeObserver().removeOnPreDrawListener(this);
                int childCount2 = vh2Var.c.getChildCount();
                AnimatorSet animatorSet2 = new AnimatorSet();
                for (int i4 = 0; i4 < childCount2; i4++) {
                    View childAt2 = vh2Var.c.getChildAt(i4);
                    if (childAt2 != lp4Var) {
                        vh2Var.c.getClass();
                        if (RecyclerView.U(childAt2) >= i) {
                            childAt2.setAlpha(0.0f);
                            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(childAt2, View.ALPHA, 0.0f, 1.0f);
                            ofFloat3.setStartDelay((int) ((Math.min(vh2Var.c.getMeasuredHeight(), Math.max(0, childAt2.getTop())) / vh2Var.c.getMeasuredHeight()) * 100.0f));
                            ofFloat3.setDuration(200L);
                            animatorSet2.playTogether(ofFloat3);
                        }
                    }
                }
                if (lp4Var != null && lp4Var.getParent() == null) {
                    vh2Var.c.addView(lp4Var);
                    nh9 layoutManager2 = vh2Var.c.getLayoutManager();
                    if (layoutManager2 != null) {
                        layoutManager2.L(lp4Var);
                        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(lp4Var, View.ALPHA, lp4Var.getAlpha(), 0.0f);
                        ofFloat4.addListener(new dh2(this, layoutManager2));
                        ofFloat4.start();
                    }
                }
                animatorSet2.start();
                return true;
            case 2:
                float f = 0.0f;
                vl4 vl4Var = (vl4) obj;
                vl4Var.getViewTreeObserver().removeOnPreDrawListener(this);
                ov ovVar = vl4Var.b;
                int childCount3 = ovVar.getChildCount();
                AnimatorSet animatorSet3 = new AnimatorSet();
                int i5 = 0;
                while (i5 < childCount3) {
                    View childAt3 = ovVar.getChildAt(i5);
                    if (lp4Var != null) {
                        ovVar.getClass();
                        if (RecyclerView.U(childAt3) < i) {
                            i5++;
                            f = 0.0f;
                        }
                    }
                    childAt3.setAlpha(f);
                    ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(childAt3, View.ALPHA, 0.0f, 1.0f);
                    ofFloat5.setStartDelay((int) ((Math.min(ovVar.getMeasuredHeight(), Math.max(0, childAt3.getTop())) / ovVar.getMeasuredHeight()) * 100.0f));
                    ofFloat5.setDuration(200L);
                    animatorSet3.playTogether(ofFloat5);
                    i5++;
                    f = 0.0f;
                }
                animatorSet3.addListener(new ll4(this));
                vl4Var.p0.d();
                animatorSet3.start();
                if (lp4Var != null && lp4Var.getParent() == null) {
                    ovVar.addView(lp4Var);
                    nh9 layoutManager3 = ovVar.getLayoutManager();
                    if (layoutManager3 != null) {
                        layoutManager3.L(lp4Var);
                        ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(lp4Var, View.ALPHA, lp4Var.getAlpha(), 0.0f);
                        ofFloat6.addListener(new ll4(this, layoutManager3));
                        ofFloat6.start();
                    }
                }
                return true;
            default:
                hg9 hg9Var = (hg9) obj;
                SparseArray sparseArray = hg9Var.b;
                ch9 ch9Var = hg9Var.a;
                ch9Var.getViewTreeObserver().removeOnPreDrawListener(this);
                hg9Var.h.remove(this);
                int childCount4 = ch9Var.getChildCount();
                AnimatorSet animatorSet4 = new AnimatorSet();
                int i6 = 0;
                while (i6 < childCount4) {
                    View childAt4 = ch9Var.getChildAt(i6);
                    ch9Var.getClass();
                    int U = RecyclerView.U(childAt4);
                    if (childAt4 != lp4Var && U >= i - 1 && sparseArray.get(U, null) == null) {
                        sparseArray.put(U, Float.valueOf(0.0f));
                        hg9Var.d = true;
                        ch9Var.invalidate();
                        float[] fArr = new float[i2];
                        
                        fArr[0] = 0.0f;
                        fArr[1] = 1.0f;
                        ValueAnimator ofFloat7 = ValueAnimator.ofFloat(fArr);
                        ofFloat7.addUpdateListener(new ty0(this, U, i2));
                        ofFloat7.addListener(new qo(this, U, (byte) 8));
                        ofFloat7.setStartDelay((int) ((Math.min(ch9Var.getMeasuredHeight(), Math.max(0, childAt4.getTop())) / ch9Var.getMeasuredHeight()) * 100.0f));
                        ofFloat7.setDuration(200L);
                        animatorSet4.playTogether(ofFloat7);
                    }
                    i6++;
                    i2 = 2;
                }
                hg9Var.g.add(animatorSet4);
                animatorSet4.start();
                animatorSet4.addListener(new wa8(this, animatorSet4, (byte) 11));
                return false;
        }
    }
}
