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
    public final kp4 b;
    public final int c;
    public final Object d;

    public y42(Object obj, kp4 kp4Var, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.b = kp4Var;
        this.c = i;
    }

    @Override
    public final boolean onPreDraw() {
        byte b = this.a;
        int i = this.c;
        kp4 kp4Var = this.b;
        Object obj = this.d;
        int i2 = 2;
        switch (b) {
            case 0:
                a52 a52Var = (a52) obj;
                b52 b52Var = a52Var.b0;
                b52Var.getViewTreeObserver().removeOnPreDrawListener(this);
                int childCount = b52Var.N.getChildCount();
                AnimatorSet animatorSet = new AnimatorSet();
                for (int i3 = 0; i3 < childCount; i3++) {
                    View childAt = b52Var.N.getChildAt(i3);
                    if (kp4Var != null) {
                        b52Var.N.getClass();
                        if (RecyclerView.U(childAt) < i) {
                        }
                    }
                    childAt.setAlpha(0.0f);
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(childAt, View.ALPHA, 0.0f, 1.0f);
                    ofFloat.setStartDelay((int) ((Math.min(b52Var.N.getMeasuredHeight(), Math.max(0, childAt.getTop())) / b52Var.N.getMeasuredHeight()) * 100.0f));
                    ofFloat.setDuration(200L);
                    animatorSet.playTogether(ofFloat);
                }
                animatorSet.addListener(new x42(this));
                a52Var.Y.d();
                animatorSet.start();
                if (kp4Var != null && kp4Var.getParent() == null) {
                    b52Var.N.addView(kp4Var);
                    vf9 layoutManager = b52Var.N.getLayoutManager();
                    if (layoutManager != null) {
                        layoutManager.L(kp4Var);
                        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(kp4Var, View.ALPHA, kp4Var.getAlpha(), 0.0f);
                        ofFloat2.addListener(new x42(this, layoutManager));
                        ofFloat2.start();
                    }
                }
                return true;
            case 1:
                uh2 uh2Var = (uh2) obj;
                uh2Var.c.getViewTreeObserver().removeOnPreDrawListener(this);
                int childCount2 = uh2Var.c.getChildCount();
                AnimatorSet animatorSet2 = new AnimatorSet();
                for (int i4 = 0; i4 < childCount2; i4++) {
                    View childAt2 = uh2Var.c.getChildAt(i4);
                    if (childAt2 != kp4Var) {
                        uh2Var.c.getClass();
                        if (RecyclerView.U(childAt2) >= i) {
                            childAt2.setAlpha(0.0f);
                            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(childAt2, View.ALPHA, 0.0f, 1.0f);
                            ofFloat3.setStartDelay((int) ((Math.min(uh2Var.c.getMeasuredHeight(), Math.max(0, childAt2.getTop())) / uh2Var.c.getMeasuredHeight()) * 100.0f));
                            ofFloat3.setDuration(200L);
                            animatorSet2.playTogether(ofFloat3);
                        }
                    }
                }
                if (kp4Var != null && kp4Var.getParent() == null) {
                    uh2Var.c.addView(kp4Var);
                    vf9 layoutManager2 = uh2Var.c.getLayoutManager();
                    if (layoutManager2 != null) {
                        layoutManager2.L(kp4Var);
                        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(kp4Var, View.ALPHA, kp4Var.getAlpha(), 0.0f);
                        ofFloat4.addListener(new ch2(this, layoutManager2));
                        ofFloat4.start();
                    }
                }
                animatorSet2.start();
                return true;
            case 2:
                float f = 0.0f;
                ul4 ul4Var = (ul4) obj;
                ul4Var.getViewTreeObserver().removeOnPreDrawListener(this);
                ov ovVar = ul4Var.b;
                int childCount3 = ovVar.getChildCount();
                AnimatorSet animatorSet3 = new AnimatorSet();
                int i5 = 0;
                while (i5 < childCount3) {
                    View childAt3 = ovVar.getChildAt(i5);
                    if (kp4Var != null) {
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
                animatorSet3.addListener(new kl4(this));
                ul4Var.p0.d();
                animatorSet3.start();
                if (kp4Var != null && kp4Var.getParent() == null) {
                    ovVar.addView(kp4Var);
                    vf9 layoutManager3 = ovVar.getLayoutManager();
                    if (layoutManager3 != null) {
                        layoutManager3.L(kp4Var);
                        ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(kp4Var, View.ALPHA, kp4Var.getAlpha(), 0.0f);
                        ofFloat6.addListener(new kl4(this, layoutManager3));
                        ofFloat6.start();
                    }
                }
                return true;
            default:
                pe9 pe9Var = (pe9) obj;
                SparseArray sparseArray = pe9Var.b;
                kf9 kf9Var = pe9Var.a;
                kf9Var.getViewTreeObserver().removeOnPreDrawListener(this);
                pe9Var.h.remove(this);
                int childCount4 = kf9Var.getChildCount();
                AnimatorSet animatorSet4 = new AnimatorSet();
                int i6 = 0;
                while (i6 < childCount4) {
                    View childAt4 = kf9Var.getChildAt(i6);
                    kf9Var.getClass();
                    int U = RecyclerView.U(childAt4);
                    if (childAt4 != kp4Var && U >= i - 1 && sparseArray.get(U, null) == null) {
                        sparseArray.put(U, Float.valueOf(0.0f));
                        pe9Var.d = true;
                        kf9Var.invalidate();
                        float[] fArr = new float[i2];
                        
                        fArr[0] = 0.0f;
                        fArr[1] = 1.0f;
                        ValueAnimator ofFloat7 = ValueAnimator.ofFloat(fArr);
                        ofFloat7.addUpdateListener(new ty0(this, U, i2));
                        ofFloat7.addListener(new qo(this, U, (byte) 8));
                        ofFloat7.setStartDelay((int) ((Math.min(kf9Var.getMeasuredHeight(), Math.max(0, childAt4.getTop())) / kf9Var.getMeasuredHeight()) * 100.0f));
                        ofFloat7.setDuration(200L);
                        animatorSet4.playTogether(ofFloat7);
                    }
                    i6++;
                    i2 = 2;
                }
                pe9Var.g.add(animatorSet4);
                animatorSet4.start();
                animatorSet4.addListener(new e98(this, animatorSet4, (byte) 11));
                return false;
        }
    }
}
