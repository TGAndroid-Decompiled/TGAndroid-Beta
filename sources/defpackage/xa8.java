package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import org.telegram.ui.ActionBar.e;
public final class xa8 extends l57 {
    public final xb8 c0;

    public xa8(xb8 xb8Var, Context context, long j, e eVar, j63 j63Var) {
        super(context, j, 0L, eVar, j63Var);
        this.c0 = xb8Var;
    }

    @Override
    public final void f(Canvas canvas, Rect rect, float f) {
        xb8 xb8Var = this.c0;
        sq sqVar = xb8Var.t1;
        sqVar.m(getX(), -getY(), getX() + getMeasuredWidth(), (-getY()) + getMeasuredHeight());
        RectF rectF = pm.P;
        rectF.set(rect);
        rectF.offset(0.0f, 0.0f);
        canvas.drawRoundRect(rectF, f, f, (Paint) sqVar.a);
        canvas.drawRoundRect(rectF, f, f, xb8Var.R1);
        if (rectF.top < getMeasuredHeight() - 1) {
            canvas.drawRect(0.0f, getMeasuredHeight(), getMeasuredWidth(), getMeasuredHeight() - 1, xb8Var.f0.c("paintDivider"));
        }
    }
}
