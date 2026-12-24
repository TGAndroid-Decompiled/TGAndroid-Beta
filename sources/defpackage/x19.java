package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ScrollView;
public final class x19 extends FrameLayout {
    private final Path a;
    public final ScrollView b;
    public final Drawable c;
    public final z19 d;

    public x19(z19 z19Var, Context context, ScrollView scrollView, Drawable drawable) {
        super(context);
        this.d = z19Var;
        this.b = scrollView;
        this.c = drawable;
        this.a = new Path();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        z19 z19Var = this.d;
        z19Var.t0.setBounds(0, ds1.h(2.0f, z19Var.F1 + z19Var.u0, 1), getMeasuredWidth(), getMeasuredHeight());
        z19Var.t0.draw(canvas);
        super.dispatchDraw(canvas);
        p40 p40Var = z19Var.G1;
        if (p40Var != null && p40Var.getVisibility() == 0 && z19Var.G1.getAlpha() != 0.0f) {
            int bottom = z19Var.G1.getBottom();
            int measuredWidth = getMeasuredWidth();
            int bottom2 = z19Var.G1.getBottom();
            Drawable drawable = this.c;
            drawable.setBounds(0, bottom, measuredWidth, drawable.getIntrinsicHeight() + bottom2);
            drawable.setAlpha((int) (z19Var.G1.getAlpha() * 255.0f));
            drawable.draw(canvas);
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            float y = motionEvent.getY();
            z19 z19Var = this.d;
            if (y < cn.M(2.0f) + (z19Var.F1 - z19Var.u0)) {
                z19Var.dismiss();
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.b) {
            canvas.save();
            this.a.rewind();
            RectF rectF = cn.P;
            rectF.set(getPaddingLeft(), cn.M(18.0f) + this.d.F1, getMeasuredWidth() - getPaddingRight(), getMeasuredHeight());
            this.a.addRoundRect(rectF, cn.M(18.0f), cn.M(18.0f), Path.Direction.CW);
            canvas.clipPath(this.a);
            super.drawChild(canvas, view, j);
            canvas.restore();
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        z19 z19Var = this.d;
        z19Var.E1 = 0;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), Integer.MIN_VALUE);
        ScrollView scrollView = this.b;
        scrollView.measure(i, makeMeasureSpec);
        z19Var.E1 = (View.MeasureSpec.getSize(i2) - scrollView.getMeasuredHeight()) + z19Var.u0;
        super.onMeasure(i, i2);
        z19Var.z0();
    }

    @Override
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        this.d.a0(f);
    }
}
