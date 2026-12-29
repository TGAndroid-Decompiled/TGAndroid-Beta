package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
public final class xj4 extends vo {
    public final Paint s;
    public final yj4 w;

    public xj4(yj4 yj4Var, Context context) {
        super(context, false, true, true);
        this.w = yj4Var;
        this.s = new Paint(1);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        yj4 yj4Var = this.w;
        int a = yj4Var.x.a(yj4Var.w, false);
        setTextColor(a);
        if (yle.I.o()) {
            f = 0.2f;
        } else {
            f = 0.1f;
        }
        int q1 = yle.q1(f, a);
        Paint paint = this.s;
        paint.setColor(q1);
        RectF rectF = nm.P;
        rectF.set((getWidth() - getDrawable().c()) - nm.O(9.32f), (getHeight() - nm.O(14.66f)) / 2.0f, getWidth(), (nm.O(14.66f) + getHeight()) / 2.0f);
        canvas.drawRoundRect(rectF, nm.M(4.0f), nm.M(4.0f), paint);
        super.dispatchDraw(canvas);
    }
}
