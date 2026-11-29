package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.view.ViewGroup;
public final class zm4 extends ViewGroup {
    public final an4 a;

    public zm4(an4 an4Var, Activity activity) {
        super(activity);
        this.a = an4Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int i;
        int i2;
        an4 an4Var = this.a;
        boolean z = an4Var.d;
        if (z && brb.k3 != null) {
            if (z) {
                i = hm.L(3.0f);
            } else {
                i = 0;
            }
            brb.k3.setAlpha(255);
            brb.k3.setBounds(i - hm.L(2.0f), i - hm.L(1.0f), hm.L(2.0f) + (an4Var.A - i), hm.L(2.0f) + (an4Var.B - i));
            brb.k3.draw(canvas);
            Paint paint = brb.S1;
            if (paint != null) {
                paint.setColor(brb.w0(null, brb.ra, false));
                canvas.drawCircle(an4Var.A / 2.0f, an4Var.B / 2.0f, ((i2 - (i << 1)) / 2.0f) - hm.L(0.5f), brb.S1);
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override
    public final void draw(Canvas canvas) {
        an4 an4Var = this.a;
        if (an4Var.d) {
            super.draw(canvas);
            return;
        }
        canvas.save();
        canvas.scale(an4Var.A / an4Var.k.getWidth(), an4Var.B / an4Var.k.getHeight());
        super.draw(canvas);
        canvas.restore();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        an4 an4Var = this.a;
        if (an4Var.d) {
            i5 = hm.L(3.0f);
        } else {
            i5 = 0;
        }
        an4Var.k.layout(i5, i5, an4Var.A - i5, an4Var.B - i5);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
        an4 an4Var = this.a;
        if (an4Var.d) {
            i3 = hm.L(3.0f);
        } else {
            i3 = 0;
        }
        int i4 = i3 << 1;
        an4Var.k.measure(View.MeasureSpec.makeMeasureSpec(an4Var.A - i4, 1073741824), View.MeasureSpec.makeMeasureSpec(an4Var.B - i4, 1073741824));
    }
}
