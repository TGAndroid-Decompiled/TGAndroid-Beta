package defpackage;

import android.content.Context;
import android.graphics.Canvas;
public final class wr0 extends koa {
    public final es0 v3;

    public wr0(es0 es0Var, Context context) {
        super(context);
        this.v3 = es0Var;
    }

    @Override
    public final boolean H1() {
        return this.v3.b;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            int bottom = getChildAt(i3).getBottom() - getPaddingTop();
            if (bottom > i2) {
                i2 = bottom;
            }
        }
        float f = i2;
        es0 es0Var = this.v3;
        bs0 bs0Var = es0Var.K;
        if (es0Var.b) {
            ona onaVar = es0Var.r;
            int i4 = 0;
            for (int i5 = 0; i5 < onaVar.getChildCount(); i5++) {
                int bottom2 = onaVar.getChildAt(i5).getBottom() - onaVar.getPaddingTop();
                if (bottom2 > i4) {
                    i4 = bottom2;
                }
            }
            f = pl.T1(f, i4, es0Var.c);
        }
        if (es0Var.w.b() <= 0) {
            i = 8;
        }
        bs0Var.setVisibility(i);
        bs0Var.setTranslationY(f);
    }

    @Override
    public final int getAnimateToColumnsCount() {
        return this.v3.e;
    }

    @Override
    public final float getChangeColumnsProgress() {
        return this.v3.c;
    }

    @Override
    public final int getColumnsCount() {
        return this.v3.d;
    }

    @Override
    public final ub9 getMovingAdapter() {
        es0 es0Var = this.v3;
        if (es0Var.H.E == 0 && !es0Var.a0.H.F1) {
            return es0Var.w;
        }
        return null;
    }

    @Override
    public final ub9 getSupportingAdapter() {
        return this.v3.x;
    }

    @Override
    public final ona getSupportingListView() {
        return this.v3.r;
    }
}
