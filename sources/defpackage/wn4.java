package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.view.ViewGroup;
public final class wn4 extends ViewGroup {
    public final xn4 a;

    public wn4(xn4 xn4Var, Activity activity) {
        super(activity);
        this.a = xn4Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        int i2;
        xn4 xn4Var = this.a;
        boolean z = xn4Var.d;
        if (z && ctb.k3 != null) {
            if (z) {
                i = gl.M(3.0f);
            } else {
                i = 0;
            }
            ctb.k3.setAlpha(255);
            ctb.k3.setBounds(i - gl.M(2.0f), i - gl.M(1.0f), gl.M(2.0f) + (xn4Var.A - i), gl.M(2.0f) + (xn4Var.B - i));
            ctb.k3.draw(canvas);
            Paint paint = ctb.S1;
            if (paint != null) {
                paint.setColor(ctb.w0(null, ctb.ra, false));
                canvas.drawCircle(xn4Var.A / 2.0f, xn4Var.B / 2.0f, ((i2 - (i << 1)) / 2.0f) - gl.M(0.5f), ctb.S1);
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final void draw(Canvas canvas) {
        xn4 xn4Var = this.a;
        if (xn4Var.d) {
            super.draw(canvas);
            return;
        }
        canvas.save();
        canvas.scale(xn4Var.A / xn4Var.k.getWidth(), xn4Var.B / xn4Var.k.getHeight());
        super.draw(canvas);
        canvas.restore();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        xn4 xn4Var = this.a;
        if (xn4Var.d) {
            i5 = gl.M(3.0f);
        } else {
            i5 = 0;
        }
        xn4Var.k.layout(i5, i5, xn4Var.A - i5, xn4Var.B - i5);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        xn4 xn4Var = this.a;
        if (xn4Var.d) {
            i3 = gl.M(3.0f);
        } else {
            i3 = 0;
        }
        int i4 = i3 << 1;
        xn4Var.k.measure(View.MeasureSpec.makeMeasureSpec(xn4Var.A - i4, 1073741824), View.MeasureSpec.makeMeasureSpec(xn4Var.B - i4, 1073741824));
    }
}
