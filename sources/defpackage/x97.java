package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
public final class x97 extends ura {
    public final Paint N0;
    public final stb O0;

    public x97(Context context, stb stbVar) {
        super(context);
        this.O0 = stbVar;
        this.N0 = new Paint(1);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int v0 = wtb.v0(wtb.K5, this.O0);
        Paint paint = this.N0;
        paint.setColor(v0);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(1.0f);
        float height = getHeight() / 2.0f;
        canvas.drawLine(0.0f, height, ((getWidth() / 2.0f) - (getTextWidth() / 2.0f)) - pl.M(8.0f), height, paint);
        canvas.drawLine((getTextWidth() / 2.0f) + (getWidth() / 2.0f) + pl.M(8.0f), height, getWidth(), height, paint);
        super.dispatchDraw(canvas);
    }
}
