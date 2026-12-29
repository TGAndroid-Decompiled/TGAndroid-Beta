package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class z59 extends FrameLayout {
    public final b69 a;

    public z59(b69 b69Var, Context context) {
        super(context);
        this.a = b69Var;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        b69 b69Var = this.a;
        cl2 cl2Var = b69Var.P;
        RectF rectF = b69Var.Q;
        RectF rectF2 = b69Var.R;
        isf isfVar = b69Var.r;
        if (view == isfVar && b69Var.N > 0.0f) {
            rectF2.set(0.0f, 0.0f, isfVar.getWidth(), isfVar.getHeight());
            isfVar.getMatrix().mapRect(rectF2);
            rectF2.offset(isfVar.getLeft(), isfVar.getTop());
            rectF2.inset(-nm.M(4.0f), -nm.M(4.0f));
            float M = nm.M(28.0f);
            if (rectF2.top < b69Var.N + M && rectF2.intersect(0.0f, 0.0f, getWidth(), getHeight())) {
                int saveLayer = canvas.saveLayer(rectF2, null);
                boolean drawChild = super.drawChild(canvas, view, j);
                rectF.set(rectF2.left, rectF2.top, rectF2.right, Math.min(rectF2.bottom, b69Var.N));
                if (rectF.height() > 0.0f) {
                    canvas.drawRect(rectF, cl2Var.w(1.0f, 1));
                }
                float f = rectF2.left;
                float f2 = b69Var.N;
                rectF.set(f, f2, rectF2.right, M + f2);
                cl2Var.l(canvas, rectF, 1, 1.0f);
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
        b69 b69Var = this.a;
        TextView textView = b69Var.x;
        sn8 sn8Var = b69Var.w;
        isf isfVar = b69Var.r;
        getLocationOnScreen(b69Var.Z);
        int i7 = b69Var.L.a;
        int width = getWidth();
        ex5 ex5Var = b69Var.L;
        int h = nu8.h(width - ex5Var.a, ex5Var.c, 2, i7);
        int height = (getHeight() - b69Var.L.d) - nm.M(16.0f);
        if (b69Var.c()) {
            i5 = sn8Var.getMeasuredHeight();
        } else {
            i5 = 0;
        }
        int i8 = height - i5;
        sn8Var.layout(h - (sn8Var.getMeasuredWidth() / 2), i8, ((sn8Var.getMeasuredWidth() + 1) / 2) + h, sn8Var.getMeasuredHeight() + i8);
        int M = nm.M(36.0f) + Math.max(b69Var.L.b, nm.m);
        textView.layout(h - (textView.getMeasuredWidth() / 2), M, ((textView.getMeasuredWidth() + 1) / 2) + h, textView.getMeasuredHeight() + M);
        b69Var.d();
        int M2 = nm.M(24.0f) + Math.max(b69Var.L.b, nm.m);
        if (textView.getVisibility() == 0) {
            i6 = textView.getMeasuredHeight() + nm.M(12.0f);
        } else {
            i6 = 0;
        }
        int i9 = i6 + M2;
        int max = Math.max(i9, Math.min(Math.max(i9, (i8 - nm.M(24.0f)) - isfVar.getMeasuredHeight()), (getHeight() - isfVar.getMeasuredHeight()) / 2));
        int measuredWidth = h - (isfVar.getMeasuredWidth() / 2);
        isfVar.layout(measuredWidth, max, isfVar.getMeasuredWidth() + measuredWidth, isfVar.getMeasuredHeight() + max);
        b69Var.s.layout(0, 0, getWidth(), getHeight());
        b69Var.n.layout(0, 0, getWidth(), getHeight());
        vm0.d(b69Var.I, this);
        b69Var.e();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        b69 b69Var = this.a;
        isf isfVar = b69Var.r;
        ex5 ex5Var = b69Var.L;
        int max = Math.max(1, (size - ex5Var.a) - ex5Var.c);
        b69Var.w.measure(View.MeasureSpec.makeMeasureSpec(Math.max(1, max - nm.M(24.0f)), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(nm.M(60.0f), 1073741824));
        TextView textView = b69Var.x;
        float f = 48.0f;
        textView.measure(View.MeasureSpec.makeMeasureSpec(Math.max(1, max - nm.M(48.0f)), Integer.MIN_VALUE), 0);
        int min = Math.min(nm.M(420.0f), Math.max(1, max - nm.M(24.0f)));
        int max2 = (size2 - Math.max(b69Var.L.b, nm.m)) - b69Var.L.d;
        if (b69Var.c()) {
            f = 120.0f;
        }
        int M = max2 - nm.M(f);
        if (textView.getVisibility() == 0) {
            i3 = textView.getMeasuredHeight() + nm.M(12.0f);
        } else {
            i3 = 0;
        }
        int max3 = Math.max(1, M - i3);
        isfVar.measure(View.MeasureSpec.makeMeasureSpec(min, 1073741824), 0);
        if (isfVar.getMeasuredHeight() > max3) {
            int paddingRight = isfVar.getPaddingRight() + isfVar.getPaddingLeft();
            int paddingBottom = isfVar.getPaddingBottom() + isfVar.getPaddingTop();
            isfVar.measure(View.MeasureSpec.makeMeasureSpec(Math.max(1, Math.round((Math.max(0, max3 - paddingBottom) * (min - paddingRight)) / Math.max(1, isfVar.getMeasuredHeight() - paddingBottom)) + paddingRight), 1073741824), 0);
        }
        b69Var.s.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
        b69Var.n.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
    }
}
