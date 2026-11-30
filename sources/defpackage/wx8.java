package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class wx8 extends FrameLayout {
    public final yx8 a;

    public wx8(yx8 yx8Var, Context context) {
        super(context);
        this.a = yx8Var;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        yx8 yx8Var = this.a;
        zm3 zm3Var = yx8Var.M;
        RectF rectF = yx8Var.N;
        RectF rectF2 = yx8Var.O;
        auc aucVar = yx8Var.r;
        if (view == aucVar && yx8Var.K > 0.0f) {
            rectF2.set(0.0f, 0.0f, aucVar.getWidth(), aucVar.getHeight());
            aucVar.getMatrix().mapRect(rectF2);
            rectF2.offset(aucVar.getLeft(), aucVar.getTop());
            rectF2.inset(-gl.M(4.0f), -gl.M(4.0f));
            float M = gl.M(28.0f);
            if (rectF2.top < yx8Var.K + M && rectF2.intersect(0.0f, 0.0f, getWidth(), getHeight())) {
                int saveLayer = canvas.saveLayer(rectF2, null);
                boolean drawChild = super.drawChild(canvas, view, j);
                rectF.set(rectF2.left, rectF2.top, rectF2.right, Math.min(rectF2.bottom, yx8Var.K));
                if (rectF.height() > 0.0f) {
                    canvas.drawRect(rectF, zm3Var.w(1.0f, 1));
                }
                float f = rectF2.left;
                float f2 = yx8Var.K;
                rectF.set(f, f2, rectF2.right, M + f2);
                zm3Var.r(canvas, rectF, 1, 1.0f);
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
        yx8 yx8Var = this.a;
        TextView textView = yx8Var.x;
        ot8 ot8Var = yx8Var.w;
        auc aucVar = yx8Var.r;
        getLocationOnScreen(yx8Var.W);
        int i7 = yx8Var.I.a;
        int width = getWidth();
        lr5 lr5Var = yx8Var.I;
        int g = km8.g(width - lr5Var.a, lr5Var.c, 2, i7);
        int height = (getHeight() - yx8Var.I.d) - gl.M(16.0f);
        if (yx8Var.c()) {
            i5 = ot8Var.getMeasuredHeight();
        } else {
            i5 = 0;
        }
        int i8 = height - i5;
        ot8Var.layout(g - (ot8Var.getMeasuredWidth() / 2), i8, ((ot8Var.getMeasuredWidth() + 1) / 2) + g, ot8Var.getMeasuredHeight() + i8);
        int M = gl.M(36.0f) + Math.max(yx8Var.I.b, gl.m);
        textView.layout(g - (textView.getMeasuredWidth() / 2), M, ((textView.getMeasuredWidth() + 1) / 2) + g, textView.getMeasuredHeight() + M);
        yx8Var.d();
        int M2 = gl.M(24.0f) + Math.max(yx8Var.I.b, gl.m);
        if (textView.getVisibility() == 0) {
            i6 = textView.getMeasuredHeight() + gl.M(12.0f);
        } else {
            i6 = 0;
        }
        int i9 = i6 + M2;
        int max = Math.max(i9, Math.min(Math.max(i9, (i8 - gl.M(24.0f)) - aucVar.getMeasuredHeight()), (getHeight() - aucVar.getMeasuredHeight()) / 2));
        int measuredWidth = g - (aucVar.getMeasuredWidth() / 2);
        aucVar.layout(measuredWidth, max, aucVar.getMeasuredWidth() + measuredWidth, aucVar.getMeasuredHeight() + max);
        yx8Var.s.layout(0, 0, getWidth(), getHeight());
        yx8Var.n.layout(0, 0, getWidth(), getHeight());
        uk0.c(yx8Var.F, this);
        yx8Var.e();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        yx8 yx8Var = this.a;
        auc aucVar = yx8Var.r;
        lr5 lr5Var = yx8Var.I;
        int max = Math.max(1, (size - lr5Var.a) - lr5Var.c);
        yx8Var.w.measure(View.MeasureSpec.makeMeasureSpec(Math.max(1, max - gl.M(24.0f)), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(gl.M(60.0f), 1073741824));
        TextView textView = yx8Var.x;
        float f = 48.0f;
        textView.measure(View.MeasureSpec.makeMeasureSpec(Math.max(1, max - gl.M(48.0f)), Integer.MIN_VALUE), 0);
        int min = Math.min(gl.M(420.0f), Math.max(1, max - gl.M(24.0f)));
        int max2 = (size2 - Math.max(yx8Var.I.b, gl.m)) - yx8Var.I.d;
        if (yx8Var.c()) {
            f = 120.0f;
        }
        int M = max2 - gl.M(f);
        if (textView.getVisibility() == 0) {
            i3 = textView.getMeasuredHeight() + gl.M(12.0f);
        } else {
            i3 = 0;
        }
        int max3 = Math.max(1, M - i3);
        aucVar.measure(View.MeasureSpec.makeMeasureSpec(min, 1073741824), 0);
        if (aucVar.getMeasuredHeight() > max3) {
            int paddingRight = aucVar.getPaddingRight() + aucVar.getPaddingLeft();
            int paddingBottom = aucVar.getPaddingBottom() + aucVar.getPaddingTop();
            aucVar.measure(View.MeasureSpec.makeMeasureSpec(Math.max(1, Math.round((Math.max(0, max3 - paddingBottom) * (min - paddingRight)) / Math.max(1, aucVar.getMeasuredHeight() - paddingBottom)) + paddingRight), 1073741824), 0);
        }
        yx8Var.s.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        yx8Var.n.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
    }
}
