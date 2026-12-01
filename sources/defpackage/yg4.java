package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
public final class yg4 extends hn {
    public final Paint s;
    public final zg4 w;

    public yg4(zg4 zg4Var, Context context) {
        super(context, false, true, true);
        this.w = zg4Var;
        this.s = new Paint(1);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        zg4 zg4Var = this.w;
        int a = zg4Var.x.a(zg4Var.w, false);
        setTextColor(a);
        if (etb.I.o()) {
            f = 0.2f;
        } else {
            f = 0.1f;
        }
        int p1 = etb.p1(f, a);
        Paint paint = this.s;
        paint.setColor(p1);
        RectF rectF = gl.P;
        rectF.set((getWidth() - getDrawable().c()) - gl.O(9.32f), (getHeight() - gl.O(14.66f)) / 2.0f, getWidth(), (gl.O(14.66f) + getHeight()) / 2.0f);
        canvas.drawRoundRect(rectF, gl.M(4.0f), gl.M(4.0f), paint);
        super.dispatchDraw(canvas);
    }
}
