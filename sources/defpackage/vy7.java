package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
public final class vy7 extends FrameLayout {
    public final io a;
    public final Paint b;
    private final Path c;
    public float d;
    public final xy7 e;

    public vy7(xy7 xy7Var, Context context) {
        super(context);
        this.e = xy7Var;
        this.a = new io(250L, this, m93.h);
        Paint paint = new Paint(1);
        this.b = paint;
        this.c = new Path();
        setWillNotDraw(false);
        paint.setColor(l8c.u0(l8c.b5, xy7Var.K0));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int u0;
        float f;
        xy7 xy7Var = this.e;
        Integer num = xy7Var.o1;
        if (num != null) {
            u0 = num.intValue();
        } else {
            u0 = l8c.u0(l8c.b5, xy7Var.K0);
        }
        Paint paint = this.b;
        paint.setColor(u0);
        View[] viewPages = xy7Var.k1.getViewPages();
        float f2 = 0.0f;
        this.d = 0.0f;
        for (View view : viewPages) {
            if (view != null) {
                float i = Utilities.i(1.0f - Math.abs(view.getTranslationX() / Math.max(1, view.getMeasuredWidth())), 1.0f, 0.0f);
                float f3 = this.d;
                if (view instanceof wy7) {
                    wy7 wy7Var = (wy7) view;
                    f = Math.max(0.0f, wy7Var.getHeight() - wy7Var.a.getMeasuredHeight());
                } else {
                    f = 0.0f;
                }
                this.d = (f * i) + f3;
                view.getVisibility();
            }
        }
        if (this.d <= cn.m) {
            f2 = 1.0f;
        }
        float f4 = this.a.f(false, f2);
        float max = Math.max(cn.m, this.d) - (cn.m * f4);
        this.d = max;
        RectF rectF = cn.P;
        rectF.set(xy7Var.v0, max, getWidth() - xy7Var.v0, cn.M(8.0f) + getHeight());
        float Y1 = cn.Y1(f4, cn.M(14.0f), 0);
        canvas.drawRoundRect(rectF, Y1, Y1, paint);
        if (xy7Var.H != null) {
            xy7Var.H.setTranslationY(Math.max((xy7Var.b.getY() + this.d) + xy7Var.u0, xy7Var.H.getHeight() + (cn.M(56.0f) + cn.m)) - xy7Var.H.getBottom());
        }
        canvas.save();
        this.c.rewind();
        this.c.addRoundRect(rectF, Y1, Y1, Path.Direction.CW);
        canvas.clipPath(this.c);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 && motionEvent.getY() < this.d) {
            this.e.dismiss();
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        xy7 xy7Var = this.e;
        FrameLayout frameLayout = xy7Var.n1;
        if (frameLayout != null) {
            frameLayout.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), 0);
            i3 = xy7Var.n1.getMeasuredHeight();
        } else {
            i3 = 0;
        }
        xy7Var.k1.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(Math.max(0, size2 - i3), 1073741824));
        setMeasuredDimension(size, size2);
    }
}
