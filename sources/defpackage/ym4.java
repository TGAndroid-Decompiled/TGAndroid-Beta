package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.view.ViewGroup;
public final class ym4 extends ViewGroup {
    public final zm4 a;

    public ym4(zm4 zm4Var, Activity activity) {
        super(activity);
        this.a = zm4Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        int i2;
        zm4 zm4Var = this.a;
        boolean z = zm4Var.d;
        if (z && xrb.k3 != null) {
            if (z) {
                i = hl.M(3.0f);
            } else {
                i = 0;
            }
            xrb.k3.setAlpha(255);
            xrb.k3.setBounds(i - hl.M(2.0f), i - hl.M(1.0f), hl.M(2.0f) + (zm4Var.A - i), hl.M(2.0f) + (zm4Var.B - i));
            xrb.k3.draw(canvas);
            Paint paint = xrb.S1;
            if (paint != null) {
                paint.setColor(xrb.w0(null, xrb.ra, false));
                canvas.drawCircle(zm4Var.A / 2.0f, zm4Var.B / 2.0f, ((i2 - (i << 1)) / 2.0f) - hl.M(0.5f), xrb.S1);
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final void draw(Canvas canvas) {
        zm4 zm4Var = this.a;
        if (zm4Var.d) {
            super.draw(canvas);
            return;
        }
        canvas.save();
        canvas.scale(zm4Var.A / zm4Var.k.getWidth(), zm4Var.B / zm4Var.k.getHeight());
        super.draw(canvas);
        canvas.restore();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        zm4 zm4Var = this.a;
        if (zm4Var.d) {
            i5 = hl.M(3.0f);
        } else {
            i5 = 0;
        }
        zm4Var.k.layout(i5, i5, zm4Var.A - i5, zm4Var.B - i5);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        zm4 zm4Var = this.a;
        if (zm4Var.d) {
            i3 = hl.M(3.0f);
        } else {
            i3 = 0;
        }
        int i4 = i3 << 1;
        zm4Var.k.measure(View.MeasureSpec.makeMeasureSpec(zm4Var.A - i4, 1073741824), View.MeasureSpec.makeMeasureSpec(zm4Var.B - i4, 1073741824));
    }
}
