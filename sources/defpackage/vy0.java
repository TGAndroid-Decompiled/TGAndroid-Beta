package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import java.util.HashSet;
public final class vy0 extends View implements h0c {
    public final xy0 a;

    public vy0(xy0 xy0Var, Context context) {
        super(context);
        this.a = xy0Var;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.a.d);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), bm.n);
        setTranslationY(bm.n);
    }

    @Override
    public final void updateColors() {
        xy0 xy0Var = this.a;
        Paint paint = xy0Var.d;
        try {
            iz0 iz0Var = xy0Var.a;
            if (iz0Var != null) {
                boolean z = false;
                int e = iz0Var.e(p0c.v0(null, p0c.U6, false));
                if (paint.getColor() != e) {
                    paint.setColor(e);
                    invalidate();
                    bm.s3(xy0Var, e, true, null);
                    if (bm.B(e) >= 0.721f) {
                        z = true;
                    }
                    bm.m3(xy0Var, z);
                }
            }
        } catch (Exception e2) {
            zf4.g(e2, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
