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
    public final vn4 b;
    public final int c;
    public final Object d;

    public z42(Object obj, vn4 vn4Var, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.b = vn4Var;
        this.c = i;
    }

    @Override
    public final boolean onPreDraw() {
        int i;
        byte b = this.a;
        int i2 = this.c;
        vn4 vn4Var = this.b;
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
                    if (vn4Var != null) {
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
                if (vn4Var != null && vn4Var.getParent() == null) {
                    c52Var.K.addView(vn4Var);
                    fe9 layoutManager = c52Var.K.getLayoutManager();
                    if (layoutManager != null) {
                        layoutManager.L(vn4Var);
                        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(vn4Var, View.ALPHA, vn4Var.getAlpha(), 0.0f);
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
                    if (childAt2 != vn4Var) {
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
                if (vn4Var != null && vn4Var.getParent() == null) {
                    rh2Var.c.addView(vn4Var);
                    fe9 layoutManager2 = rh2Var.c.getLayoutManager();
                    if (layoutManager2 != null) {
                        layoutManager2.L(vn4Var);
                        ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(vn4Var, View.ALPHA, vn4Var.getAlpha(), 0.0f);
                        ofFloat4.addListener(new a91(this, layoutManager2));
                        ofFloat4.start();
                    }
                }
                animatorSet2.start();
                return true;
            case 2:
                int i7 = 0;
                float f = 0.0f;
                ek4 ek4Var = (ek4) obj;
                ek4Var.getViewTreeObserver().removeOnPreDrawListener(this);
                su suVar = ek4Var.b;
                int childCount3 = suVar.getChildCount();
                AnimatorSet animatorSet3 = new AnimatorSet();
                int i8 = 0;
                while (i8 < childCount3) {
                    View childAt3 = suVar.getChildAt(i8);
                    if (vn4Var != null) {
                        suVar.getClass();
                        if (RecyclerView.S(childAt3) < i2) {
                            i8++;
                            f = 0.0f;
                            i7 = 0;
                        }
                    }
                    childAt3.setAlpha(f);
                    ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(childAt3, View.ALPHA, 0.0f, 1.0f);
                    ofFloat5.setStartDelay((int) ((Math.min(suVar.getMeasuredHeight(), Math.max(i7, childAt3.getTop())) / suVar.getMeasuredHeight()) * 100.0f));
                    ofFloat5.setDuration(200L);
                    animatorSet3.playTogether(ofFloat5);
                    i8++;
                    f = 0.0f;
                    i7 = 0;
                }
                animatorSet3.addListener(new tj4(this));
                ek4Var.m0.d();
                animatorSet3.start();
                if (vn4Var != null && vn4Var.getParent() == null) {
                    suVar.addView(vn4Var);
                    fe9 layoutManager3 = suVar.getLayoutManager();
                    if (layoutManager3 != null) {
                        layoutManager3.L(vn4Var);
                        ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(vn4Var, View.ALPHA, vn4Var.getAlpha(), 0.0f);
                        ofFloat6.addListener(new tj4(this, layoutManager3));
                        ofFloat6.start();
                    }
                }
                return true;
            default:
                yc9 yc9Var = (yc9) obj;
                SparseArray sparseArray = yc9Var.b;
                td9 td9Var = yc9Var.a;
                td9Var.getViewTreeObserver().removeOnPreDrawListener(this);
                yc9Var.h.remove(this);
                int childCount4 = td9Var.getChildCount();
                AnimatorSet animatorSet4 = new AnimatorSet();
                int i9 = 0;
                while (i9 < childCount4) {
                    View childAt4 = td9Var.getChildAt(i9);
                    td9Var.getClass();
                    int S = RecyclerView.S(childAt4);
                    if (childAt4 != vn4Var && S >= i2 - 1 && sparseArray.get(S, null) == null) {
                        sparseArray.put(S, Float.valueOf(0.0f));
                        yc9Var.d = true;
                        td9Var.invalidate();
                        float[] fArr = new float[i3];
                        
                        fArr[0] = 0.0f;
                        fArr[1] = 1.0f;
                        ValueAnimator ofFloat7 = ValueAnimator.ofFloat(fArr);
                        i = i4;
                        ofFloat7.addUpdateListener(new by0(this, S, (byte) 3));
                        ofFloat7.addListener(new qn(this, S, (byte) 8));
                        ofFloat7.setStartDelay((int) ((Math.min(td9Var.getMeasuredHeight(), Math.max(i4, childAt4.getTop())) / td9Var.getMeasuredHeight()) * 100.0f));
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
                yc9Var.g.add(animatorSet4);
                animatorSet4.start();
                animatorSet4.addListener(new ik8(this, animatorSet4, (byte) 8));
                return z;
        }
    }
}
