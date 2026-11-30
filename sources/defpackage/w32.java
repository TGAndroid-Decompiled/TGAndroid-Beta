package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;
public final class w32 implements ViewTreeObserver.OnPreDrawListener {
    public final byte a;
    public final ul4 b;
    public final int c;
    public final Object d;

    public w32(Object obj, ul4 ul4Var, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.b = ul4Var;
        this.c = i;
    }

    @Override
    public final boolean onPreDraw() {
        byte b = this.a;
        int i = this.c;
        ul4 ul4Var = this.b;
        Object obj = this.d;
        int i2 = 2;
        switch (b) {
            case 0:
                y32 y32Var = (y32) obj;
                z32 z32Var = y32Var.Y;
                z32Var.getViewTreeObserver().removeOnPreDrawListener(this);
                int childCount = z32Var.r.getChildCount();
                AnimatorSet animatorSet = new AnimatorSet();
                for (int i3 = 0; i3 < childCount; i3++) {
                    View childAt = z32Var.r.getChildAt(i3);
                    if (ul4Var != null) {
                        z32Var.r.getClass();
                        if (RecyclerView.S(childAt) < i) {
                        }
                    }
                    childAt.setAlpha(0.0f);
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(childAt, View.ALPHA, 0.0f, 1.0f);
                    ofFloat.setStartDelay((int) ((Math.min(z32Var.r.getMeasuredHeight(), Math.max(0, childAt.getTop())) / z32Var.r.getMeasuredHeight()) * 100.0f));
                    ofFloat.setDuration(200L);
                    animatorSet.playTogether(ofFloat);
                }
                animatorSet.addListener(new v32(this));
                y32Var.V.d();
                animatorSet.start();
                if (ul4Var != null && ul4Var.getParent() == null) {
                    z32Var.r.addView(ul4Var);
                    fb9 layoutManager = z32Var.r.getLayoutManager();
                    if (layoutManager != null) {
                        layoutManager.L(ul4Var);
                        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(ul4Var, View.ALPHA, ul4Var.getAlpha(), 0.0f);
                        ofFloat2.addListener(new v32(this, layoutManager));
                        ofFloat2.start();
                    }
                }
                return true;
            case 1:
                lg2 lg2Var = (lg2) obj;
                lg2Var.c.getViewTreeObserver().removeOnPreDrawListener(this);
                int childCount2 = lg2Var.c.getChildCount();
                AnimatorSet animatorSet2 = new AnimatorSet();
                for (int i4 = 0; i4 < childCount2; i4++) {
                    View childAt2 = lg2Var.c.getChildAt(i4);
                    if (childAt2 != ul4Var) {
                        lg2Var.c.getClass();
                        if (RecyclerView.S(childAt2) >= i) {
                            childAt2.setAlpha(0.0f);
                            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(childAt2, View.ALPHA, 0.0f, 1.0f);
                            ofFloat3.setStartDelay((int) ((Math.min(lg2Var.c.getMeasuredHeight(), Math.max(0, childAt2.getTop())) / lg2Var.c.getMeasuredHeight()) * 100.0f));
                            ofFloat3.setDuration(200L);
                            animatorSet2.playTogether(ofFloat3);
                        }
                    }
                }
                if (ul4Var != null && ul4Var.getParent() == null) {
                    lg2Var.c.addView(ul4Var);
                    fb9 layoutManager2 = lg2Var.c.getLayoutManager();
                    if (layoutManager2 != null) {
                        layoutManager2.L(ul4Var);
                        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(ul4Var, View.ALPHA, ul4Var.getAlpha(), 0.0f);
                        ofFloat4.addListener(new lb1(this, layoutManager2));
                        ofFloat4.start();
                    }
                }
                animatorSet2.start();
                return true;
            case 2:
                float f = 0.0f;
                ci4 ci4Var = (ci4) obj;
                ci4Var.getViewTreeObserver().removeOnPreDrawListener(this);
                fu fuVar = ci4Var.b;
                int childCount3 = fuVar.getChildCount();
                AnimatorSet animatorSet3 = new AnimatorSet();
                int i5 = 0;
                while (i5 < childCount3) {
                    View childAt3 = fuVar.getChildAt(i5);
                    if (ul4Var != null) {
                        fuVar.getClass();
                        if (RecyclerView.S(childAt3) < i) {
                            i5++;
                            f = 0.0f;
                        }
                    }
                    childAt3.setAlpha(f);
                    ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(childAt3, View.ALPHA, 0.0f, 1.0f);
                    ofFloat5.setStartDelay((int) ((Math.min(fuVar.getMeasuredHeight(), Math.max(0, childAt3.getTop())) / fuVar.getMeasuredHeight()) * 100.0f));
                    ofFloat5.setDuration(200L);
                    animatorSet3.playTogether(ofFloat5);
                    i5++;
                    f = 0.0f;
                }
                animatorSet3.addListener(new qh4(this));
                ci4Var.m0.d();
                animatorSet3.start();
                if (ul4Var != null && ul4Var.getParent() == null) {
                    fuVar.addView(ul4Var);
                    fb9 layoutManager3 = fuVar.getLayoutManager();
                    if (layoutManager3 != null) {
                        layoutManager3.L(ul4Var);
                        ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(ul4Var, View.ALPHA, ul4Var.getAlpha(), 0.0f);
                        ofFloat6.addListener(new qh4(this, layoutManager3));
                        ofFloat6.start();
                    }
                }
                return true;
            default:
                w99 w99Var = (w99) obj;
                SparseArray sparseArray = w99Var.b;
                ra9 ra9Var = w99Var.a;
                ra9Var.getViewTreeObserver().removeOnPreDrawListener(this);
                w99Var.h.remove(this);
                int childCount4 = ra9Var.getChildCount();
                AnimatorSet animatorSet4 = new AnimatorSet();
                int i6 = 0;
                while (i6 < childCount4) {
                    View childAt4 = ra9Var.getChildAt(i6);
                    ra9Var.getClass();
                    int S = RecyclerView.S(childAt4);
                    if (childAt4 != ul4Var && S >= i - 1 && sparseArray.get(S, null) == null) {
                        sparseArray.put(S, Float.valueOf(0.0f));
                        w99Var.d = true;
                        ra9Var.invalidate();
                        float[] fArr = new float[i2];
                        
                        fArr[0] = 0.0f;
                        fArr[1] = 1.0f;
                        ValueAnimator ofFloat7 = ValueAnimator.ofFloat(fArr);
                        ofFloat7.addUpdateListener(new dx0(this, S, (byte) 3));
                        ofFloat7.addListener(new dn(this, S, (byte) 9));
                        ofFloat7.setStartDelay((int) ((Math.min(ra9Var.getMeasuredHeight(), Math.max(0, childAt4.getTop())) / ra9Var.getMeasuredHeight()) * 100.0f));
                        ofFloat7.setDuration(200L);
                        animatorSet4.playTogether(ofFloat7);
                    }
                    i6++;
                    i2 = 2;
                }
                w99Var.g.add(animatorSet4);
                animatorSet4.start();
                animatorSet4.addListener(new fh8(this, animatorSet4, (byte) 8));
                return false;
        }
    }
}
