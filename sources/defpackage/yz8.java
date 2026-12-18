package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
public final class yz8 extends ns {
    public vcb e;
    public Paint f;
    public float h;

    @Override
    public final void draw(Canvas canvas) {
        int M = cm.M(10.0f);
        vcb vcbVar = this.e;
        vcbVar.c.set(cm.M(5.0f), cm.M(5.0f), getMeasuredWidth() - cm.M(5.0f), getMeasuredHeight() - cm.M(5.0f));
        float f = -M;
        vcbVar.a.set(f, f, getWidth() + M, getHeight() + M);
        canvas.save();
        float f2 = 1.0f - this.h;
        canvas.scale(f2, f2, getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
        vcbVar.d(canvas);
        canvas.restore();
        invalidate();
        RectF rectF = cm.P;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        canvas.drawRoundRect(rectF, cm.M(18.0f), cm.M(18.0f), this.f);
        super.draw(canvas);
    }
}
