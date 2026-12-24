package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
public final class xsb extends uz7 {
    public final ysb z0;

    public xsb(ysb ysbVar, Context context) {
        super(13, null, context);
        this.z0 = ysbVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int v0 = p0c.v0(null, p0c.d5, false);
        ysb ysbVar = this.z0;
        Paint paint = ysbVar.e;
        if (v0 != ysbVar.a) {
            ysbVar.a = v0;
            setTextColor(v0);
        }
        super.onDraw(canvas);
        float M = bm.M(31.0f);
        paint.setColor(p0c.v0(null, p0c.b7, false));
        canvas.drawLine(bm.M(2.0f), M, getMeasuredWidth() - bm.M(2.0f), M, paint);
        float measuredHeight = getMeasuredHeight() - bm.M(31.0f);
        canvas.drawLine(bm.M(2.0f), measuredHeight, getMeasuredWidth() - bm.M(2.0f), measuredHeight, paint);
    }
}
