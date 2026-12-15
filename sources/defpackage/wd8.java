package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import org.telegram.ui.ActionBar.e;
public final class wd8 extends d87 {
    public final bf8 W;

    public wd8(bf8 bf8Var, Context context, long j, e eVar, s83 s83Var) {
        super(context, j, 0L, eVar, s83Var);
        this.W = bf8Var;
    }

    @Override
    public final void f(Canvas canvas, Rect rect, float f) {
        bf8 bf8Var = this.W;
        eq eqVar = bf8Var.q1;
        eqVar.j(getX(), -getY(), getX() + getMeasuredWidth(), (-getY()) + getMeasuredHeight());
        RectF rectF = bm.P;
        rectF.set(rect);
        rectF.offset(0.0f, 0.0f);
        canvas.drawRoundRect(rectF, f, f, (Paint) eqVar.a);
        canvas.drawRoundRect(rectF, f, f, bf8Var.O1);
        if (rectF.top < getMeasuredHeight() - 1) {
            canvas.drawRect(0.0f, getMeasuredHeight(), getMeasuredWidth(), getMeasuredHeight() - 1, bf8Var.c0.c("paintDivider"));
        }
    }
}
