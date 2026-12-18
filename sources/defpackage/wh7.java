package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
public final class wh7 extends t3b {
    public final Paint R0;
    public final f6c S0;

    public wh7(Context context, f6c f6cVar) {
        super(context);
        this.S0 = f6cVar;
        this.R0 = new Paint(1);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int u0 = j6c.u0(j6c.E5, this.S0);
        Paint paint = this.R0;
        paint.setColor(u0);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(1.0f);
        float height = getHeight() / 2.0f;
        canvas.drawLine(0.0f, height, ((getWidth() / 2.0f) - (getTextWidth() / 2.0f)) - cm.M(8.0f), height, paint);
        canvas.drawLine((getTextWidth() / 2.0f) + (getWidth() / 2.0f) + cm.M(8.0f), height, getWidth(), height, paint);
        super.dispatchDraw(canvas);
    }
}
