package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
public final class yt0 extends nt4 {
    public final Paint b0;
    public final cu0 c0;

    public yt0(cu0 cu0Var, Context context) {
        super(context, null);
        this.c0 = cu0Var;
        this.b0 = new Paint();
    }

    @Override
    public final int getColumnsCount() {
        return this.c0.b;
    }

    @Override
    public final int getViewType() {
        setIsSingleCell(false);
        return 27;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int u0 = d7c.u0(d7c.X5, this.c0.J.c);
        Paint paint = this.b0;
        paint.setColor(u0);
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint);
        super.onDraw(canvas);
    }
}
