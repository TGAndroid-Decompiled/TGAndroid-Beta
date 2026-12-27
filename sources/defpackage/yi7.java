package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
public final class yi7 extends i5b {
    public final Paint R0;
    public final krd S0;

    public yi7(Context context, krd krdVar) {
        super(context);
        this.S0 = krdVar;
        this.R0 = new Paint(1);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int u0 = ord.u0(ord.E5, this.S0);
        Paint paint = this.R0;
        paint.setColor(u0);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(1.0f);
        float height = getHeight() / 2.0f;
        canvas.drawLine(0.0f, height, ((getWidth() / 2.0f) - (getTextWidth() / 2.0f)) - an.M(8.0f), height, paint);
        canvas.drawLine((getTextWidth() / 2.0f) + (getWidth() / 2.0f) + an.M(8.0f), height, getWidth(), height, paint);
        super.dispatchDraw(canvas);
    }
}
