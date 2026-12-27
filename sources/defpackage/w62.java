package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;
public final class w62 implements ViewTreeObserver.OnPreDrawListener {
    public final byte a;
    public final it4 b;
    public final int c;
    public final Object d;

    public w62(Object obj, it4 it4Var, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.b = it4Var;
        this.c = i;
    }

    @Override
    public final boolean onPreDraw() {
        byte b = this.a;
        int i = this.c;
        it4 it4Var = this.b;
        Object obj = this.d;
        int i2 = 2;
        switch (b) {
            case 0:
                y62 y62Var = (y62) obj;
                z62 z62Var = y62Var.b0;
                z62Var.getViewTreeObserver().removeOnPreDrawListener(this);
                int childCount = z62Var.N.getChildCount();
                AnimatorSet animatorSet = new AnimatorSet();
                for (int i3 = 0; i3 < childCount; i3++) {
                    View childAt = z62Var.N.getChildAt(i3);
                    if (it4Var != null) {
                        z62Var.N.getClass();
                        if (RecyclerView.U(childAt) < i) {
                        }
                    }
                    childAt.setAlpha(0.0f);
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(childAt, View.ALPHA, 0.0f, 1.0f);
                    ofFloat.setStartDelay((int) ((Math.min(z62Var.N.getMeasuredHeight(), Math.max(0, childAt.getTop())) / z62Var.N.getMeasuredHeight()) * 100.0f));
                    ofFloat.setDuration(200L);
                    animatorSet.playTogether(ofFloat);
                }
                animatorSet.addListener(new v62(this));
                y62Var.Y.d();
                animatorSet.start();
                if (it4Var != null && it4Var.getParent() == null) {
                    z62Var.N.addView(it4Var);
                    ap9 layoutManager = z62Var.N.getLayoutManager();
                    if (layoutManager != null) {
                        layoutManager.L(it4Var);
                        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(it4Var, View.ALPHA, it4Var.getAlpha(), 0.0f);
                        ofFloat2.addListener(new v62(this, layoutManager));
                        ofFloat2.start();
                    }
                }
                return true;
            case 1:
                hk2 hk2Var = (hk2) obj;
                hk2Var.c.getViewTreeObserver().removeOnPreDrawListener(this);
                int childCount2 = hk2Var.c.getChildCount();
                AnimatorSet animatorSet2 = new AnimatorSet();
                for (int i4 = 0; i4 < childCount2; i4++) {
                    View childAt2 = hk2Var.c.getChildAt(i4);
                    if (childAt2 != it4Var) {
                        hk2Var.c.getClass();
                        if (RecyclerView.U(childAt2) >= i) {
                            childAt2.setAlpha(0.0f);
                            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(childAt2, View.ALPHA, 0.0f, 1.0f);
                            ofFloat3.setStartDelay((int) ((Math.min(hk2Var.c.getMeasuredHeight(), Math.max(0, childAt2.getTop())) / hk2Var.c.getMeasuredHeight()) * 100.0f));
                            ofFloat3.setDuration(200L);
                            animatorSet2.playTogether(ofFloat3);
                        }
                    }
                }
                if (it4Var != null && it4Var.getParent() == null) {
                    hk2Var.c.addView(it4Var);
                    ap9 layoutManager2 = hk2Var.c.getLayoutManager();
                    if (layoutManager2 != null) {
                        layoutManager2.L(it4Var);
                        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(it4Var, View.ALPHA, it4Var.getAlpha(), 0.0f);
                        ofFloat4.addListener(new qi2(this, layoutManager2));
                        ofFloat4.start();
                    }
                }
                animatorSet2.start();
                return true;
            case 2:
                float f = 0.0f;
                op4 op4Var = (op4) obj;
                op4Var.getViewTreeObserver().removeOnPreDrawListener(this);
                cw cwVar = op4Var.b;
                int childCount3 = cwVar.getChildCount();
                AnimatorSet animatorSet3 = new AnimatorSet();
                int i5 = 0;
                while (i5 < childCount3) {
                    View childAt3 = cwVar.getChildAt(i5);
                    if (it4Var != null) {
                        cwVar.getClass();
                        if (RecyclerView.U(childAt3) < i) {
                            i5++;
                            f = 0.0f;
                        }
                    }
                    childAt3.setAlpha(f);
                    ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(childAt3, View.ALPHA, 0.0f, 1.0f);
                    ofFloat5.setStartDelay((int) ((Math.min(cwVar.getMeasuredHeight(), Math.max(0, childAt3.getTop())) / cwVar.getMeasuredHeight()) * 100.0f));
                    ofFloat5.setDuration(200L);
                    animatorSet3.playTogether(ofFloat5);
                    i5++;
                    f = 0.0f;
                }
                animatorSet3.addListener(new dp4(this));
                op4Var.p0.d();
                animatorSet3.start();
                if (it4Var != null && it4Var.getParent() == null) {
                    cwVar.addView(it4Var);
                    ap9 layoutManager3 = cwVar.getLayoutManager();
                    if (layoutManager3 != null) {
                        layoutManager3.L(it4Var);
                        ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(it4Var, View.ALPHA, it4Var.getAlpha(), 0.0f);
                        ofFloat6.addListener(new dp4(this, layoutManager3));
                        ofFloat6.start();
                    }
                }
                return true;
            default:
                tn9 tn9Var = (tn9) obj;
                SparseArray sparseArray = tn9Var.b;
                oo9 oo9Var = tn9Var.a;
                oo9Var.getViewTreeObserver().removeOnPreDrawListener(this);
                tn9Var.h.remove(this);
                int childCount4 = oo9Var.getChildCount();
                AnimatorSet animatorSet4 = new AnimatorSet();
                int i6 = 0;
                while (i6 < childCount4) {
                    View childAt4 = oo9Var.getChildAt(i6);
                    oo9Var.getClass();
                    int U = RecyclerView.U(childAt4);
                    if (childAt4 != it4Var && U >= i - 1 && sparseArray.get(U, null) == null) {
                        sparseArray.put(U, Float.valueOf(0.0f));
                        tn9Var.d = true;
                        oo9Var.invalidate();
                        float[] fArr = new float[i2];
                        
                        fArr[0] = 0.0f;
                        fArr[1] = 1.0f;
                        ValueAnimator ofFloat7 = ValueAnimator.ofFloat(fArr);
                        ofFloat7.addUpdateListener(new tz0(this, U, i2));
                        ofFloat7.addListener(new dp(this, U, (byte) 8));
                        ofFloat7.setStartDelay((int) ((Math.min(oo9Var.getMeasuredHeight(), Math.max(0, childAt4.getTop())) / oo9Var.getMeasuredHeight()) * 100.0f));
                        ofFloat7.setDuration(200L);
                        animatorSet4.playTogether(ofFloat7);
                    }
                    i6++;
                    i2 = 2;
                }
                tn9Var.g.add(animatorSet4);
                animatorSet4.start();
                animatorSet4.addListener(new ah8(this, animatorSet4, (byte) 10));
                return false;
        }
    }
}
