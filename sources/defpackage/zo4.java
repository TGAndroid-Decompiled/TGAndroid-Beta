package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.view.ViewGroup;
public final class zo4 extends ViewGroup {
    public final ap4 a;

    public zo4(ap4 ap4Var, Activity activity) {
        super(activity);
        this.a = ap4Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        int i2;
        ap4 ap4Var = this.a;
        boolean z = ap4Var.d;
        if (z && svb.k3 != null) {
            if (z) {
                i = ul.M(3.0f);
            } else {
                i = 0;
            }
            svb.k3.setAlpha(255);
            svb.k3.setBounds(i - ul.M(2.0f), i - ul.M(1.0f), ul.M(2.0f) + (ap4Var.A - i), ul.M(2.0f) + (ap4Var.B - i));
            svb.k3.draw(canvas);
            Paint paint = svb.S1;
            if (paint != null) {
                paint.setColor(svb.x0(null, svb.ra, false));
                canvas.drawCircle(ap4Var.A / 2.0f, ap4Var.B / 2.0f, ((i2 - (i << 1)) / 2.0f) - ul.M(0.5f), svb.S1);
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final void draw(Canvas canvas) {
        ap4 ap4Var = this.a;
        if (ap4Var.d) {
            super.draw(canvas);
            return;
        }
        canvas.save();
        canvas.scale(ap4Var.A / ap4Var.k.getWidth(), ap4Var.B / ap4Var.k.getHeight());
        super.draw(canvas);
        canvas.restore();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        ap4 ap4Var = this.a;
        if (ap4Var.d) {
            i5 = ul.M(3.0f);
        } else {
            i5 = 0;
        }
        ap4Var.k.layout(i5, i5, ap4Var.A - i5, ap4Var.B - i5);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        ap4 ap4Var = this.a;
        if (ap4Var.d) {
            i3 = ul.M(3.0f);
        } else {
            i3 = 0;
        }
        int i4 = i3 << 1;
        ap4Var.k.measure(View.MeasureSpec.makeMeasureSpec(ap4Var.A - i4, 1073741824), View.MeasureSpec.makeMeasureSpec(ap4Var.B - i4, 1073741824));
    }
}
