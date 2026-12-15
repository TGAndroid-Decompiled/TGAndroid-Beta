package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
public final class vu9 extends ViewGroup {
    public final int a;
    public final wu9 b;

    public vu9(wu9 wu9Var, Context context) {
        super(context);
        this.b = wu9Var;
        this.a = bm.M(16.0f);
        setClipChildren(false);
        setClipToPadding(false);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        yu9 yu9Var = this.b.w;
        int measuredWidth = yu9Var.getMeasuredWidth();
        int measuredHeight = yu9Var.getMeasuredHeight();
        int i5 = this.a;
        yu9Var.layout(-i5, 0, measuredWidth - i5, measuredHeight);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int i3 = this.a;
        int max = Math.max(0, size + i3);
        yu9 yu9Var = this.b.w;
        yu9Var.measure(View.MeasureSpec.makeMeasureSpec(max, Integer.MIN_VALUE), i2);
        int measuredWidth = yu9Var.getMeasuredWidth();
        setMeasuredDimension(Math.max(0, measuredWidth - i3), yu9Var.getMeasuredHeight());
    }
}
