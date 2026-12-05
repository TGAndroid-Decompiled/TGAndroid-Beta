package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.view.ViewGroup;
public final class yo4 extends ViewGroup {
    public final zo4 a;

    public yo4(zo4 zo4Var, Activity activity) {
        super(activity);
        this.a = zo4Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        int i2;
        zo4 zo4Var = this.a;
        boolean z = zo4Var.d;
        if (z && lvb.k3 != null) {
            if (z) {
                i = pl.M(3.0f);
            } else {
                i = 0;
            }
            lvb.k3.setAlpha(255);
            lvb.k3.setBounds(i - pl.M(2.0f), i - pl.M(1.0f), pl.M(2.0f) + (zo4Var.A - i), pl.M(2.0f) + (zo4Var.B - i));
            lvb.k3.draw(canvas);
            Paint paint = lvb.S1;
            if (paint != null) {
                paint.setColor(lvb.w0(null, lvb.ra, false));
                canvas.drawCircle(zo4Var.A / 2.0f, zo4Var.B / 2.0f, ((i2 - (i << 1)) / 2.0f) - pl.M(0.5f), lvb.S1);
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final void draw(Canvas canvas) {
        zo4 zo4Var = this.a;
        if (zo4Var.d) {
            super.draw(canvas);
            return;
        }
        canvas.save();
        canvas.scale(zo4Var.A / zo4Var.k.getWidth(), zo4Var.B / zo4Var.k.getHeight());
        super.draw(canvas);
        canvas.restore();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        zo4 zo4Var = this.a;
        if (zo4Var.d) {
            i5 = pl.M(3.0f);
        } else {
            i5 = 0;
        }
        zo4Var.k.layout(i5, i5, zo4Var.A - i5, zo4Var.B - i5);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        zo4 zo4Var = this.a;
        if (zo4Var.d) {
            i3 = pl.M(3.0f);
        } else {
            i3 = 0;
        }
        int i4 = i3 << 1;
        zo4Var.k.measure(View.MeasureSpec.makeMeasureSpec(zo4Var.A - i4, 1073741824), View.MeasureSpec.makeMeasureSpec(zo4Var.B - i4, 1073741824));
    }
}
