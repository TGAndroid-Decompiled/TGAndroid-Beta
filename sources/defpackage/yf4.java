package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
public final class yf4 extends hn {
    public final Paint s;
    public final zf4 w;

    public yf4(zf4 zf4Var, Context context) {
        super(context, false, true, true);
        this.w = zf4Var;
        this.s = new Paint(1);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        zf4 zf4Var = this.w;
        int a = zf4Var.x.a(zf4Var.w, false);
        setTextColor(a);
        if (pqb.I.o()) {
            f = 0.2f;
        } else {
            f = 0.1f;
        }
        int p1 = pqb.p1(f, a);
        Paint paint = this.s;
        paint.setColor(p1);
        RectF rectF = gl.P;
        rectF.set((getWidth() - getDrawable().c()) - gl.O(9.32f), (getHeight() - gl.O(14.66f)) / 2.0f, getWidth(), (gl.O(14.66f) + getHeight()) / 2.0f);
        canvas.drawRoundRect(rectF, gl.M(4.0f), gl.M(4.0f), paint);
        super.dispatchDraw(canvas);
    }
}
