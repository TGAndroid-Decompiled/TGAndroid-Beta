package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.util.SparseBooleanArray;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;
public final class wma implements ViewTreeObserver.OnPreDrawListener {
    public final zla a;
    public final SparseBooleanArray b;
    public final mn4 c;
    public final int d;
    public final uoa e;

    public wma(uoa uoaVar, zla zlaVar, SparseBooleanArray sparseBooleanArray, mn4 mn4Var, int i) {
        this.e = uoaVar;
        this.a = zlaVar;
        this.b = sparseBooleanArray;
        this.c = mn4Var;
        this.d = i;
    }

    @Override
    public final boolean onPreDraw() {
        View childAt;
        uoa uoaVar = this.e;
        uoaVar.getViewTreeObserver().removeOnPreDrawListener(this);
        final zla zlaVar = this.a;
        sc9 adapter = zlaVar.getAdapter();
        if (adapter != uoaVar.K && adapter != uoaVar.N && adapter != uoaVar.P && adapter != uoaVar.O) {
            int childCount = zlaVar.getChildCount();
            AnimatorSet animatorSet = new AnimatorSet();
            for (int i = 0; i < childCount; i++) {
                View childAt2 = zlaVar.getChildAt(i);
                mn4 mn4Var = this.c;
                if (childAt2 != mn4Var && RecyclerView.S(childAt2) >= this.d - 1) {
                    childAt2.setAlpha(0.0f);
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(childAt2, View.ALPHA, 0.0f, 1.0f);
                    ofFloat.setStartDelay((int) ((Math.min(zlaVar.getMeasuredHeight(), Math.max(0, childAt2.getTop())) / zlaVar.getMeasuredHeight()) * 100.0f));
                    ofFloat.setDuration(200L);
                    ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b = r2;
                            zla zlaVar2 = zlaVar;
                            switch (b) {
                                case 0:
                                    if (zlaVar2.g1()) {
                                        zlaVar2.invalidate();
                                        return;
                                    }
                                    return;
                                case 1:
                                    if (zlaVar2.g1()) {
                                        zlaVar2.invalidate();
                                        return;
                                    }
                                    return;
                                default:
                                    if (zlaVar2.g1()) {
                                        zlaVar2.invalidate();
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    animatorSet.playTogether(ofFloat);
                }
                if (mn4Var != null && mn4Var.getParent() == null) {
                    zlaVar.addView(mn4Var);
                    ad9 layoutManager = zlaVar.getLayoutManager();
                    if (layoutManager != null) {
                        layoutManager.L(mn4Var);
                        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(mn4Var, View.ALPHA, mn4Var.getAlpha(), 0.0f);
                        ofFloat2.addListener(new rb9(this, layoutManager));
                        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                            @Override
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b = r2;
                                zla zlaVar2 = zlaVar;
                                switch (b) {
                                    case 0:
                                        if (zlaVar2.g1()) {
                                            zlaVar2.invalidate();
                                            return;
                                        }
                                        return;
                                    case 1:
                                        if (zlaVar2.g1()) {
                                            zlaVar2.invalidate();
                                            return;
                                        }
                                        return;
                                    default:
                                        if (zlaVar2.g1()) {
                                            zlaVar2.invalidate();
                                            return;
                                        }
                                        return;
                                }
                            }
                        });
                        ofFloat2.start();
                    }
                }
            }
            animatorSet.start();
            return true;
        }
        SparseBooleanArray sparseBooleanArray = this.b;
        if (sparseBooleanArray != null) {
            int childCount2 = zlaVar.getChildCount();
            for (int i2 = 0; i2 < childCount2; i2++) {
                int S = uoa.S(zlaVar.getChildAt(i2));
                if (S != 0 && sparseBooleanArray.get(S, false)) {
                    uoaVar.U1.put(S, Float.valueOf(0.0f));
                    ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ofFloat3.addUpdateListener(new i54(this, S, zlaVar));
                    ofFloat3.addListener(new qn(this, S, (byte) 11));
                    ofFloat3.setStartDelay((int) ((Math.min(zlaVar.getMeasuredHeight(), Math.max(0, childAt.getTop())) / zlaVar.getMeasuredHeight()) * 100.0f));
                    ofFloat3.setDuration(250L);
                    ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b = r2;
                            zla zlaVar2 = zlaVar;
                            switch (b) {
                                case 0:
                                    if (zlaVar2.g1()) {
                                        zlaVar2.invalidate();
                                        return;
                                    }
                                    return;
                                case 1:
                                    if (zlaVar2.g1()) {
                                        zlaVar2.invalidate();
                                        return;
                                    }
                                    return;
                                default:
                                    if (zlaVar2.g1()) {
                                        zlaVar2.invalidate();
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    ofFloat3.start();
                }
                zlaVar.invalidate();
            }
        }
        return true;
    }
}
