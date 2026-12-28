package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
public final class xb7 extends hua {
    public final Paint R0;
    public final wie S0;

    public xb7(Context context, wie wieVar) {
        super(context);
        this.S0 = wieVar;
        this.R0 = new Paint(1);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int u0 = aje.u0(aje.E5, this.S0);
        Paint paint = this.R0;
        paint.setColor(u0);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(1.0f);
        float height = getHeight() / 2.0f;
        canvas.drawLine(0.0f, height, ((getWidth() / 2.0f) - (getTextWidth() / 2.0f)) - nm.M(8.0f), height, paint);
        canvas.drawLine((getTextWidth() / 2.0f) + (getWidth() / 2.0f) + nm.M(8.0f), height, getWidth(), height, paint);
        super.dispatchDraw(canvas);
    }
}
