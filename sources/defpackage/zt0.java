package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
public final class zt0 extends pt4 {
    public final Paint b0;
    public final du0 c0;

    public zt0(du0 du0Var, Context context) {
        super(context, null);
        this.c0 = du0Var;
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
        int u0 = l8c.u0(l8c.X5, this.c0.J.c);
        Paint paint = this.b0;
        paint.setColor(u0);
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint);
        super.onDraw(canvas);
    }
}
