package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
public final class xob extends by7 {
    public final yob z0;

    public xob(yob yobVar, Context context) {
        super(13, null, context);
        this.z0 = yobVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int x0 = nwb.x0(null, nwb.j5, false);
        yob yobVar = this.z0;
        Paint paint = yobVar.e;
        if (x0 != yobVar.a) {
            yobVar.a = x0;
            setTextColor(x0);
        }
        super.onDraw(canvas);
        float M = bm.M(31.0f);
        paint.setColor(nwb.x0(null, nwb.h7, false));
        canvas.drawLine(bm.M(2.0f), M, getMeasuredWidth() - bm.M(2.0f), M, paint);
        float measuredHeight = getMeasuredHeight() - bm.M(31.0f);
        canvas.drawLine(bm.M(2.0f), measuredHeight, getMeasuredWidth() - bm.M(2.0f), measuredHeight, paint);
    }
}
