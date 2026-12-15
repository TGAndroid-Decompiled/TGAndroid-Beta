package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class w49 extends FrameLayout {
    public final y49 a;

    public w49(y49 y49Var, Context context) {
        super(context);
        this.a = y49Var;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        y49 y49Var = this.a;
        lp3 lp3Var = y49Var.M;
        RectF rectF = y49Var.N;
        RectF rectF2 = y49Var.O;
        w1d w1dVar = y49Var.r;
        if (view == w1dVar && y49Var.K > 0.0f) {
            rectF2.set(0.0f, 0.0f, w1dVar.getWidth(), w1dVar.getHeight());
            w1dVar.getMatrix().mapRect(rectF2);
            rectF2.offset(w1dVar.getLeft(), w1dVar.getTop());
            rectF2.inset(-bm.M(4.0f), -bm.M(4.0f));
            float M = bm.M(28.0f);
            if (rectF2.top < y49Var.K + M && rectF2.intersect(0.0f, 0.0f, getWidth(), getHeight())) {
                int saveLayer = canvas.saveLayer(rectF2, null);
                boolean drawChild = super.drawChild(canvas, view, j);
                rectF.set(rectF2.left, rectF2.top, rectF2.right, Math.min(rectF2.bottom, y49Var.K));
                if (rectF.height() > 0.0f) {
                    canvas.drawRect(rectF, lp3Var.v(1.0f, 1));
                }
                float f = rectF2.left;
                float f2 = y49Var.K;
                rectF.set(f, f2, rectF2.right, M + f2);
                lp3Var.q(canvas, rectF, 1, 1.0f);
                canvas.restoreToCount(saveLayer);
                return drawChild;
            }
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        y49 y49Var = this.a;
        TextView textView = y49Var.x;
        k09 k09Var = y49Var.w;
        w1d w1dVar = y49Var.r;
        getLocationOnScreen(y49Var.W);
        int i7 = y49Var.I.a;
        int width = getWidth();
        vw5 vw5Var = y49Var.I;
        int g = dt8.g(width - vw5Var.a, vw5Var.c, 2, i7);
        int height = (getHeight() - y49Var.I.d) - bm.M(16.0f);
        if (y49Var.c()) {
            i5 = k09Var.getMeasuredHeight();
        } else {
            i5 = 0;
        }
        int i8 = height - i5;
        k09Var.layout(g - (k09Var.getMeasuredWidth() / 2), i8, ((k09Var.getMeasuredWidth() + 1) / 2) + g, k09Var.getMeasuredHeight() + i8);
        int M = bm.M(36.0f) + Math.max(y49Var.I.b, bm.m);
        textView.layout(g - (textView.getMeasuredWidth() / 2), M, ((textView.getMeasuredWidth() + 1) / 2) + g, textView.getMeasuredHeight() + M);
        y49Var.d();
        int M2 = bm.M(24.0f) + Math.max(y49Var.I.b, bm.m);
        if (textView.getVisibility() == 0) {
            i6 = textView.getMeasuredHeight() + bm.M(12.0f);
        } else {
            i6 = 0;
        }
        int i9 = i6 + M2;
        int max = Math.max(i9, Math.min(Math.max(i9, (i8 - bm.M(24.0f)) - w1dVar.getMeasuredHeight()), (getHeight() - w1dVar.getMeasuredHeight()) / 2));
        int measuredWidth = g - (w1dVar.getMeasuredWidth() / 2);
        w1dVar.layout(measuredWidth, max, w1dVar.getMeasuredWidth() + measuredWidth, w1dVar.getMeasuredHeight() + max);
        y49Var.s.layout(0, 0, getWidth(), getHeight());
        y49Var.n.layout(0, 0, getWidth(), getHeight());
        em0.d(y49Var.F, this);
        y49Var.e();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        y49 y49Var = this.a;
        w1d w1dVar = y49Var.r;
        vw5 vw5Var = y49Var.I;
        int max = Math.max(1, (size - vw5Var.a) - vw5Var.c);
        y49Var.w.measure(View.MeasureSpec.makeMeasureSpec(Math.max(1, max - bm.M(24.0f)), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(bm.M(60.0f), 1073741824));
        TextView textView = y49Var.x;
        float f = 48.0f;
        textView.measure(View.MeasureSpec.makeMeasureSpec(Math.max(1, max - bm.M(48.0f)), Integer.MIN_VALUE), 0);
        int min = Math.min(bm.M(420.0f), Math.max(1, max - bm.M(24.0f)));
        int max2 = (size2 - Math.max(y49Var.I.b, bm.m)) - y49Var.I.d;
        if (y49Var.c()) {
            f = 120.0f;
        }
        int M = max2 - bm.M(f);
        if (textView.getVisibility() == 0) {
            i3 = textView.getMeasuredHeight() + bm.M(12.0f);
        } else {
            i3 = 0;
        }
        int max3 = Math.max(1, M - i3);
        w1dVar.measure(View.MeasureSpec.makeMeasureSpec(min, 1073741824), 0);
        if (w1dVar.getMeasuredHeight() > max3) {
            int paddingRight = w1dVar.getPaddingRight() + w1dVar.getPaddingLeft();
            int paddingBottom = w1dVar.getPaddingBottom() + w1dVar.getPaddingTop();
            w1dVar.measure(View.MeasureSpec.makeMeasureSpec(Math.max(1, Math.round((Math.max(0, max3 - paddingBottom) * (min - paddingRight)) / Math.max(1, w1dVar.getMeasuredHeight() - paddingBottom)) + paddingRight), 1073741824), 0);
        }
        y49Var.s.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        y49Var.n.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
    }
}
