package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
public final class wm8 extends ms {
    public yxa e;
    public Paint f;
    public float h;

    @Override
    public final void draw(Canvas canvas) {
        int L = hm.L(10.0f);
        yxa yxaVar = this.e;
        yxaVar.c.set(hm.L(5.0f), hm.L(5.0f), getMeasuredWidth() - hm.L(5.0f), getMeasuredHeight() - hm.L(5.0f));
        float f = -L;
        yxaVar.a.set(f, f, getWidth() + L, getHeight() + L);
        canvas.save();
        float f2 = 1.0f - this.h;
        canvas.scale(f2, f2, getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
        yxaVar.d(canvas);
        canvas.restore();
        invalidate();
        RectF rectF = hm.P;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        canvas.drawRoundRect(rectF, hm.L(18.0f), hm.L(18.0f), this.f);
        super.draw(canvas);
    }
}
