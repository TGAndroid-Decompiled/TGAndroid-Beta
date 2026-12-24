package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class w26 extends FrameLayout {
    public final b36 a;

    public w26(b36 b36Var, Context context) {
        super(context);
        this.a = b36Var;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        b36 b36Var = this.a;
        Drawable drawable = b36Var.h1;
        drawable.setBounds(0, b36Var.q1 - b36Var.r0, getMeasuredWidth(), getMeasuredHeight());
        drawable.draw(canvas);
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            b36 b36Var = this.a;
            if (b36Var.q1 != 0 && motionEvent.getY() < b36Var.q1) {
                b36Var.dismiss();
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.a.D0();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int size = View.MeasureSpec.getSize(i2) - bm.m;
        b36 b36Var = this.a;
        TextView textView = b36Var.n1;
        measureChildWithMargins(textView, i, 0, i2, 0);
        int measuredHeight = textView.getMeasuredHeight();
        x26 x26Var = b36Var.l1;
        ((FrameLayout.LayoutParams) x26Var.getLayoutParams()).topMargin = bm.M(65.0f) + measuredHeight;
        getMeasuredWidth();
        int w = nu9.w(55.0f, nu9.y(58.0f, b36Var.o1.size(), bm.M(80.0f)) + b36Var.r0, measuredHeight);
        int i4 = size / 5;
        if (w < i4 * 3) {
            i3 = size - w;
        } else {
            i3 = i4 << 1;
        }
        if (x26Var.getPaddingTop() != i3) {
            b36Var.p1 = true;
            x26Var.setPadding(0, i3, 0, 0);
            b36Var.p1 = false;
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.a.I && super.onTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    @Override
    public final void requestLayout() {
        if (this.a.p1) {
            return;
        }
        super.requestLayout();
    }
}
