package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import java.util.HashSet;
public final class vy0 extends View implements tue {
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
        setMeasuredDimension(View.MeasureSpec.getSize(i), pm.n);
        setTranslationY(pm.n);
    }

    @Override
    public final void updateColors() {
        xy0 xy0Var = this.a;
        Paint paint = xy0Var.d;
        try {
            jz0 jz0Var = xy0Var.a;
            if (jz0Var != null) {
                boolean z = false;
                int e = jz0Var.e(ave.v0(null, ave.U6, false));
                if (paint.getColor() != e) {
                    paint.setColor(e);
                    invalidate();
                    pm.t3(xy0Var, e, true, null);
                    if (pm.B(e) >= 0.721f) {
                        z = true;
                    }
                    pm.n3(xy0Var, z);
                }
            }
        } catch (Exception e2) {
            qe4.g(e2, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
