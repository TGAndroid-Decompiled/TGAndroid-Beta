package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import org.telegram.ui.ActionBar.e;
public final class yb8 extends q67 {
    public final dd8 W;

    public yb8(dd8 dd8Var, Context context, long j, e eVar, b83 b83Var) {
        super(context, j, 0L, eVar, b83Var);
        this.W = dd8Var;
    }

    @Override
    public final void f(Canvas canvas, Rect rect, float f) {
        dd8 dd8Var = this.W;
        wp wpVar = dd8Var.p1;
        wpVar.j(getX(), -getY(), getX() + getMeasuredWidth(), (-getY()) + getMeasuredHeight());
        RectF rectF = ul.P;
        rectF.set(rect);
        rectF.offset(0.0f, 0.0f);
        canvas.drawRoundRect(rectF, f, f, (Paint) wpVar.a);
        canvas.drawRoundRect(rectF, f, f, dd8Var.N1);
        if (rectF.top < getMeasuredHeight() - 1) {
            canvas.drawRect(0.0f, getMeasuredHeight(), getMeasuredWidth(), getMeasuredHeight() - 1, dd8Var.b0.e("paintDivider"));
        }
    }
}
