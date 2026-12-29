package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.util.SparseBooleanArray;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;
public final class wqa implements ViewTreeObserver.OnPreDrawListener {
    public final kqa a;
    public final SparseBooleanArray b;
    public final lp4 c;
    public final int d;
    public final nsa e;

    public wqa(nsa nsaVar, kqa kqaVar, SparseBooleanArray sparseBooleanArray, lp4 lp4Var, int i) {
        this.e = nsaVar;
        this.a = kqaVar;
        this.b = sparseBooleanArray;
        this.c = lp4Var;
        this.d = i;
    }

    @Override
    public final boolean onPreDraw() {
        View childAt;
        nsa nsaVar = this.e;
        nsaVar.getViewTreeObserver().removeOnPreDrawListener(this);
        final kqa kqaVar = this.a;
        gh9 adapter = kqaVar.getAdapter();
        if (adapter != nsaVar.n && adapter != nsaVar.s && adapter != nsaVar.x && adapter != nsaVar.w) {
            int childCount = kqaVar.getChildCount();
            AnimatorSet animatorSet = new AnimatorSet();
            for (int i = 0; i < childCount; i++) {
                View childAt2 = kqaVar.getChildAt(i);
                lp4 lp4Var = this.c;
                if (childAt2 != lp4Var && RecyclerView.U(childAt2) >= this.d - 1) {
                    childAt2.setAlpha(0.0f);
                    ObjectAnimator ofFloat = ObjectAnimator.ofFloat(childAt2, View.ALPHA, 0.0f, 1.0f);
                    ofFloat.setStartDelay((int) ((Math.min(kqaVar.getMeasuredHeight(), Math.max(0, childAt2.getTop())) / kqaVar.getMeasuredHeight()) * 100.0f));
                    ofFloat.setDuration(200L);
                    ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b = r2;
                            kqa kqaVar2 = kqaVar;
                            switch (b) {
                                case 0:
                                    if (kqaVar2.h1()) {
                                        kqaVar2.invalidate();
                                        return;
                                    }
                                    return;
                                case 1:
                                    if (kqaVar2.h1()) {
                                        kqaVar2.invalidate();
                                        return;
                                    }
                                    return;
                                default:
                                    if (kqaVar2.h1()) {
                                        kqaVar2.invalidate();
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    animatorSet.playTogether(ofFloat);
                }
                if (lp4Var != null && lp4Var.getParent() == null) {
                    kqaVar.addView(lp4Var);
                    nh9 layoutManager = kqaVar.getLayoutManager();
                    if (layoutManager != null) {
                        layoutManager.L(lp4Var);
                        ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(lp4Var, View.ALPHA, lp4Var.getAlpha(), 0.0f);
                        ofFloat2.addListener(new by8(this, layoutManager));
                        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                            @Override
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                byte b = r2;
                                kqa kqaVar2 = kqaVar;
                                switch (b) {
                                    case 0:
                                        if (kqaVar2.h1()) {
                                            kqaVar2.invalidate();
                                            return;
                                        }
                                        return;
                                    case 1:
                                        if (kqaVar2.h1()) {
                                            kqaVar2.invalidate();
                                            return;
                                        }
                                        return;
                                    default:
                                        if (kqaVar2.h1()) {
                                            kqaVar2.invalidate();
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
            int childCount2 = kqaVar.getChildCount();
            for (int i2 = 0; i2 < childCount2; i2++) {
                int S = nsa.S(kqaVar.getChildAt(i2));
                if (S != 0 && sparseBooleanArray.get(S, false)) {
                    nsaVar.F1.put(S, Float.valueOf(0.0f));
                    ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                    ofFloat3.addUpdateListener(new k64(this, S, kqaVar, (byte) 4));
                    ofFloat3.addListener(new qo(this, S, (byte) 11));
                    ofFloat3.setStartDelay((int) ((Math.min(kqaVar.getMeasuredHeight(), Math.max(0, childAt.getTop())) / kqaVar.getMeasuredHeight()) * 100.0f));
                    ofFloat3.setDuration(250L);
                    ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                        @Override
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            byte b = r2;
                            kqa kqaVar2 = kqaVar;
                            switch (b) {
                                case 0:
                                    if (kqaVar2.h1()) {
                                        kqaVar2.invalidate();
                                        return;
                                    }
                                    return;
                                case 1:
                                    if (kqaVar2.h1()) {
                                        kqaVar2.invalidate();
                                        return;
                                    }
                                    return;
                                default:
                                    if (kqaVar2.h1()) {
                                        kqaVar2.invalidate();
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    ofFloat3.start();
                }
                kqaVar.invalidate();
            }
        }
        return true;
    }
}
