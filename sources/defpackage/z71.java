package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import java.util.HashSet;
public final class z71 extends View implements tue {
    public Paint a;
    public Paint b;
    public float c;
    public un d;

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        RectF rectF = pm.P;
        rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        canvas.drawRoundRect(rectF, pm.M(3.0f), pm.M(3.0f), this.b);
        rectF.set(0.0f, 0.0f, this.d.f(false, this.c) * getMeasuredWidth(), getMeasuredHeight());
        canvas.drawRoundRect(rectF, pm.M(3.0f), pm.M(3.0f), this.a);
    }

    @Override
    public final void updateColors() {
        try {
            Paint paint = this.a;
            int i = ave.H6;
            paint.setColor(ave.v0(null, i, false));
            this.b.setColor(ave.q1(0.2f, ave.v0(null, i, false)));
            invalidate();
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
