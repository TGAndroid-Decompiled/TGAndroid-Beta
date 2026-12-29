package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
public final class xib extends FrameLayout {
    public final mdc a;
    public final cl6 b;

    public xib(Context context, cl6 cl6Var, mdc mdcVar) {
        super(context);
        this.a = mdcVar;
        this.b = cl6Var;
        addView(cl6Var);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        cl6 cl6Var = this.b;
        cl6Var.measure(i, i2);
        int measuredWidth = (cl6Var.getMeasuredWidth() - cl6Var.getPaddingLeft()) - cl6Var.getPaddingRight();
        int measuredHeight = (cl6Var.getMeasuredHeight() - cl6Var.getPaddingTop()) - cl6Var.getPaddingBottom();
        float f = measuredWidth;
        float f2 = f / 2.0f;
        cl6Var.setPivotX(cl6Var.getPaddingLeft() + f2);
        float f3 = measuredHeight;
        float f4 = f3 / 2.0f;
        cl6Var.setPivotY(cl6Var.getPaddingTop() + f4);
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        float f5 = size;
        float f6 = size2;
        float min = Math.min(f5 / f, f6 / f3);
        cl6Var.setTranslationX((f5 / 2.0f) - (f2 + cl6Var.getPaddingLeft()));
        cl6Var.setTranslationY((f6 / 2.0f) - (f4 + cl6Var.getPaddingTop()));
        cl6Var.setScaleX(min);
        cl6Var.setScaleY(min);
    }
}
