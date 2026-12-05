package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import org.telegram.ui.Components.r;
public final class xu5 extends bf0 {
    public final gf1 H;
    public final Paint I;
    public final r J;

    public xu5(r rVar, Context context, Paint paint) {
        super(context);
        this.J = rVar;
        this.I = paint;
        this.H = new gf1();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!this.J.o0) {
            return;
        }
        float min = Math.min(getWidth(), getHeight()) * 0.5f;
        RectF rectF = pl.P;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        canvas.drawRoundRect(rectF, min, min, this.I);
        rectF.inset(pl.M(1.0f), pl.M(1.0f));
        int width = getWidth();
        gf1 gf1Var = this.H;
        gf1Var.f = width;
        gf1Var.a(min, canvas, rectF, null);
        invalidate();
    }
}
