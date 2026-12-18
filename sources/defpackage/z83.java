package defpackage;

import android.graphics.Outline;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewOutlineProvider;
public final class z83 extends ViewOutlineProvider {
    public final Rect a = new Rect();
    public final RectF b = new RectF();
    public final RectF c = new RectF();
    public final c93 d;

    public z83(c93 c93Var) {
        this.d = c93Var;
    }

    @Override
    public final void getOutline(View view, Outline outline) {
        c93 c93Var = this.d;
        float U1 = cm.U1(c93Var.e, cm.M(8.0f), c93Var.j);
        RectF rectF = this.b;
        rectF.set(0.0f, 0.0f, view.getMeasuredWidth(), view.getMeasuredHeight());
        RectF rectF2 = c93Var.f;
        float f = c93Var.j;
        RectF rectF3 = this.c;
        cm.Y1(f, rectF2, rectF, rectF3);
        Rect rect = this.a;
        rectF3.round(rect);
        outline.setRoundRect(rect, U1);
    }
}
