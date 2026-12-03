package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class z09 extends FrameLayout {
    public final b19 a;

    public z09(b19 b19Var, Context context) {
        super(context);
        this.a = b19Var;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        b19 b19Var = this.a;
        no3 no3Var = b19Var.M;
        RectF rectF = b19Var.N;
        RectF rectF2 = b19Var.O;
        kxc kxcVar = b19Var.r;
        if (view == kxcVar && b19Var.K > 0.0f) {
            rectF2.set(0.0f, 0.0f, kxcVar.getWidth(), kxcVar.getHeight());
            kxcVar.getMatrix().mapRect(rectF2);
            rectF2.offset(kxcVar.getLeft(), kxcVar.getTop());
            rectF2.inset(-ol.M(4.0f), -ol.M(4.0f));
            float M = ol.M(28.0f);
            if (rectF2.top < b19Var.K + M && rectF2.intersect(0.0f, 0.0f, getWidth(), getHeight())) {
                int saveLayer = canvas.saveLayer(rectF2, null);
                boolean drawChild = super.drawChild(canvas, view, j);
                rectF.set(rectF2.left, rectF2.top, rectF2.right, Math.min(rectF2.bottom, b19Var.K));
                if (rectF.height() > 0.0f) {
                    canvas.drawRect(rectF, no3Var.w(1.0f, 1));
                }
                float f = rectF2.left;
                float f2 = b19Var.K;
                rectF.set(f, f2, rectF2.right, M + f2);
                no3Var.r(canvas, rectF, 1, 1.0f);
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
        b19 b19Var = this.a;
        TextView textView = b19Var.x;
        rw8 rw8Var = b19Var.w;
        kxc kxcVar = b19Var.r;
        getLocationOnScreen(b19Var.W);
        int i7 = b19Var.I.a;
        int width = getWidth();
        eu5 eu5Var = b19Var.I;
        int g = np8.g(width - eu5Var.a, eu5Var.c, 2, i7);
        int height = (getHeight() - b19Var.I.d) - ol.M(16.0f);
        if (b19Var.c()) {
            i5 = rw8Var.getMeasuredHeight();
        } else {
            i5 = 0;
        }
        int i8 = height - i5;
        rw8Var.layout(g - (rw8Var.getMeasuredWidth() / 2), i8, ((rw8Var.getMeasuredWidth() + 1) / 2) + g, rw8Var.getMeasuredHeight() + i8);
        int M = ol.M(36.0f) + Math.max(b19Var.I.b, ol.m);
        textView.layout(g - (textView.getMeasuredWidth() / 2), M, ((textView.getMeasuredWidth() + 1) / 2) + g, textView.getMeasuredHeight() + M);
        b19Var.d();
        int M2 = ol.M(24.0f) + Math.max(b19Var.I.b, ol.m);
        if (textView.getVisibility() == 0) {
            i6 = textView.getMeasuredHeight() + ol.M(12.0f);
        } else {
            i6 = 0;
        }
        int i9 = i6 + M2;
        int max = Math.max(i9, Math.min(Math.max(i9, (i8 - ol.M(24.0f)) - kxcVar.getMeasuredHeight()), (getHeight() - kxcVar.getMeasuredHeight()) / 2));
        int measuredWidth = g - (kxcVar.getMeasuredWidth() / 2);
        kxcVar.layout(measuredWidth, max, kxcVar.getMeasuredWidth() + measuredWidth, kxcVar.getMeasuredHeight() + max);
        b19Var.s.layout(0, 0, getWidth(), getHeight());
        b19Var.n.layout(0, 0, getWidth(), getHeight());
        rl0.d(b19Var.F, this);
        b19Var.e();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        b19 b19Var = this.a;
        kxc kxcVar = b19Var.r;
        eu5 eu5Var = b19Var.I;
        int max = Math.max(1, (size - eu5Var.a) - eu5Var.c);
        b19Var.w.measure(View.MeasureSpec.makeMeasureSpec(Math.max(1, max - ol.M(24.0f)), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(ol.M(60.0f), 1073741824));
        TextView textView = b19Var.x;
        float f = 48.0f;
        textView.measure(View.MeasureSpec.makeMeasureSpec(Math.max(1, max - ol.M(48.0f)), Integer.MIN_VALUE), 0);
        int min = Math.min(ol.M(420.0f), Math.max(1, max - ol.M(24.0f)));
        int max2 = (size2 - Math.max(b19Var.I.b, ol.m)) - b19Var.I.d;
        if (b19Var.c()) {
            f = 120.0f;
        }
        int M = max2 - ol.M(f);
        if (textView.getVisibility() == 0) {
            i3 = textView.getMeasuredHeight() + ol.M(12.0f);
        } else {
            i3 = 0;
        }
        int max3 = Math.max(1, M - i3);
        kxcVar.measure(View.MeasureSpec.makeMeasureSpec(min, 1073741824), 0);
        if (kxcVar.getMeasuredHeight() > max3) {
            int paddingRight = kxcVar.getPaddingRight() + kxcVar.getPaddingLeft();
            int paddingBottom = kxcVar.getPaddingBottom() + kxcVar.getPaddingTop();
            kxcVar.measure(View.MeasureSpec.makeMeasureSpec(Math.max(1, Math.round((Math.max(0, max3 - paddingBottom) * (min - paddingRight)) / Math.max(1, kxcVar.getMeasuredHeight() - paddingBottom)) + paddingRight), 1073741824), 0);
        }
        b19Var.s.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        b19Var.n.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
    }
}
