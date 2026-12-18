package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
public final class zs0 extends js4 {
    public final Paint b0;
    public final dt0 c0;

    public zs0(dt0 dt0Var, Context context) {
        super(context, null);
        this.c0 = dt0Var;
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
        int u0 = j6c.u0(j6c.X5, this.c0.J.c);
        Paint paint = this.b0;
        paint.setColor(u0);
        canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight(), paint);
        super.onDraw(canvas);
    }
}
