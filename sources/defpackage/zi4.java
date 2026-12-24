package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
public final class zi4 extends jo {
    public final Paint s;
    public final aj4 w;

    public zi4(aj4 aj4Var, Context context) {
        super(context, false, true, true);
        this.w = aj4Var;
        this.s = new Paint(1);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        aj4 aj4Var = this.w;
        int a = aj4Var.x.a(aj4Var.w, false);
        setTextColor(a);
        if (p0c.I.o()) {
            f = 0.2f;
        } else {
            f = 0.1f;
        }
        int p1 = p0c.p1(f, a);
        Paint paint = this.s;
        paint.setColor(p1);
        RectF rectF = bm.P;
        rectF.set((getWidth() - getDrawable().c()) - bm.O(9.32f), (getHeight() - bm.O(14.66f)) / 2.0f, getWidth(), (bm.O(14.66f) + getHeight()) / 2.0f);
        canvas.drawRoundRect(rectF, bm.M(4.0f), bm.M(4.0f), paint);
        super.dispatchDraw(canvas);
    }
}
