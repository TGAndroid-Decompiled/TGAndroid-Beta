package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import org.telegram.ui.ActionBar.e;
public final class xd8 extends f87 {
    public final bf8 c0;

    public xd8(bf8 bf8Var, Context context, long j, e eVar, x73 x73Var) {
        super(context, j, 0L, eVar, x73Var);
        this.c0 = bf8Var;
    }

    @Override
    public final void f(Canvas canvas, Rect rect, float f) {
        bf8 bf8Var = this.c0;
        qq qqVar = bf8Var.t1;
        qqVar.l(getX(), -getY(), getX() + getMeasuredWidth(), (-getY()) + getMeasuredHeight());
        RectF rectF = nm.P;
        rectF.set(rect);
        rectF.offset(0.0f, 0.0f);
        canvas.drawRoundRect(rectF, f, f, (Paint) qqVar.a);
        canvas.drawRoundRect(rectF, f, f, bf8Var.R1);
        if (rectF.top < getMeasuredHeight() - 1) {
            canvas.drawRect(0.0f, getMeasuredHeight(), getMeasuredWidth(), getMeasuredHeight() - 1, bf8Var.f0.c("paintDivider"));
        }
    }
}
