package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;
public final class y42 implements ViewTreeObserver.OnPreDrawListener {
    public final byte a;
    public final po4 b;
    public final int c;
    public final Object d;

    public y42(Object obj, po4 po4Var, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.b = po4Var;
        this.c = i;
    }

    @Override
    public final boolean onPreDraw() {
        byte b = this.a;
        int i = this.c;
        po4 po4Var = this.b;
        Object obj = this.d;
        int i2 = 2;
        switch (b) {
            case 0:
                a52 a52Var = (a52) obj;
                b52 b52Var = a52Var.Y;
                b52Var.getViewTreeObserver().removeOnPreDrawListener(this);
                int childCount = b52Var.K.getChildCount();
                AnimatorSet animatorSet = new AnimatorSet();
                for (int i3 = 0; i3 < childCount; i3++) {
                    View childAt = b52Var.K.getChildAt(i3);
                    if (po4Var != null) {
                        b52Var.K.getClass();
                        if (RecyclerView.U(childAt) < i) {
                        }
                    }
                    childAt.setAlpha(0.0f);
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(childAt, View.ALPHA, 0.0f, 1.0f);
                    ofFloat.setStartDelay((int) ((Math.min(b52Var.K.getMeasuredHeight(), Math.max(0, childAt.getTop())) / b52Var.K.getMeasuredHeight()) * 100.0f));
                    ofFloat.setDuration(200L);
                    animatorSet.playTogether(ofFloat);
                }
                animatorSet.addListener(new x42(this));
                a52Var.V.d();
                animatorSet.start();
                if (po4Var != null && po4Var.getParent() == null) {
                    b52Var.K.addView(po4Var);
                    ni9 layoutManager = b52Var.K.getLayoutManager();
                    if (layoutManager != null) {
                        layoutManager.L(po4Var);
                        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(po4Var, View.ALPHA, po4Var.getAlpha(), 0.0f);
                        ofFloat2.addListener(new x42(this, layoutManager));
                        ofFloat2.start();
                    }
                }
                return true;
            case 1:
                ji2 ji2Var = (ji2) obj;
                ji2Var.c.getViewTreeObserver().removeOnPreDrawListener(this);
                int childCount2 = ji2Var.c.getChildCount();
                AnimatorSet animatorSet2 = new AnimatorSet();
                for (int i4 = 0; i4 < childCount2; i4++) {
                    View childAt2 = ji2Var.c.getChildAt(i4);
                    if (childAt2 != po4Var) {
                        ji2Var.c.getClass();
                        if (RecyclerView.U(childAt2) >= i) {
                            childAt2.setAlpha(0.0f);
                            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(childAt2, View.ALPHA, 0.0f, 1.0f);
                            ofFloat3.setStartDelay((int) ((Math.min(ji2Var.c.getMeasuredHeight(), Math.max(0, childAt2.getTop())) / ji2Var.c.getMeasuredHeight()) * 100.0f));
                            ofFloat3.setDuration(200L);
                            animatorSet2.playTogether(ofFloat3);
                        }
                    }
                }
                if (po4Var != null && po4Var.getParent() == null) {
                    ji2Var.c.addView(po4Var);
                    ni9 layoutManager2 = ji2Var.c.getLayoutManager();
                    if (layoutManager2 != null) {
                        layoutManager2.L(po4Var);
                        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(po4Var, View.ALPHA, po4Var.getAlpha(), 0.0f);
                        ofFloat4.addListener(new l91(this, layoutManager2));
                        ofFloat4.start();
                    }
                }
                animatorSet2.start();
                return true;
            case 2:
                float f = 0.0f;
                vk4 vk4Var = (vk4) obj;
                vk4Var.getViewTreeObserver().removeOnPreDrawListener(this);
                cv cvVar = vk4Var.b;
                int childCount3 = cvVar.getChildCount();
                AnimatorSet animatorSet3 = new AnimatorSet();
                int i5 = 0;
                while (i5 < childCount3) {
                    View childAt3 = cvVar.getChildAt(i5);
                    if (po4Var != null) {
                        cvVar.getClass();
                        if (RecyclerView.U(childAt3) < i) {
                            i5++;
                            f = 0.0f;
                        }
                    }
                    childAt3.setAlpha(f);
                    ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(childAt3, View.ALPHA, 0.0f, 1.0f);
                    ofFloat5.setStartDelay((int) ((Math.min(cvVar.getMeasuredHeight(), Math.max(0, childAt3.getTop())) / cvVar.getMeasuredHeight()) * 100.0f));
                    ofFloat5.setDuration(200L);
                    animatorSet3.playTogether(ofFloat5);
                    i5++;
                    f = 0.0f;
                }
                animatorSet3.addListener(new kk4(this));
                vk4Var.m0.d();
                animatorSet3.start();
                if (po4Var != null && po4Var.getParent() == null) {
                    cvVar.addView(po4Var);
                    ni9 layoutManager3 = cvVar.getLayoutManager();
                    if (layoutManager3 != null) {
                        layoutManager3.L(po4Var);
                        ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(po4Var, View.ALPHA, po4Var.getAlpha(), 0.0f);
                        ofFloat6.addListener(new kk4(this, layoutManager3));
                        ofFloat6.start();
                    }
                }
                return true;
            default:
                fh9 fh9Var = (fh9) obj;
                SparseArray sparseArray = fh9Var.b;
                bi9 bi9Var = fh9Var.a;
                bi9Var.getViewTreeObserver().removeOnPreDrawListener(this);
                fh9Var.h.remove(this);
                int childCount4 = bi9Var.getChildCount();
                AnimatorSet animatorSet4 = new AnimatorSet();
                int i6 = 0;
                while (i6 < childCount4) {
                    View childAt4 = bi9Var.getChildAt(i6);
                    bi9Var.getClass();
                    int U = RecyclerView.U(childAt4);
                    if (childAt4 != po4Var && U >= i - 1 && sparseArray.get(U, null) == null) {
                        sparseArray.put(U, Float.valueOf(0.0f));
                        fh9Var.d = true;
                        bi9Var.invalidate();
                        float[] fArr = new float[i2];
                        
                        fArr[0] = 0.0f;
                        fArr[1] = 1.0f;
                        ValueAnimator ofFloat7 = ValueAnimator.ofFloat(fArr);
                        ofFloat7.addUpdateListener(new hy0(this, U, (byte) 3));
                        ofFloat7.addListener(new eo(this, U, (byte) 8));
                        ofFloat7.setStartDelay((int) ((Math.min(bi9Var.getMeasuredHeight(), Math.max(0, childAt4.getTop())) / bi9Var.getMeasuredHeight()) * 100.0f));
                        ofFloat7.setDuration(200L);
                        animatorSet4.playTogether(ofFloat7);
                    }
                    i6++;
                    i2 = 2;
                }
                fh9Var.g.add(animatorSet4);
                animatorSet4.start();
                animatorSet4.addListener(new sa8(this, animatorSet4, (byte) 10));
                return false;
        }
    }
}
