package defpackage;

import android.graphics.Outline;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewOutlineProvider;
public final class z63 extends ViewOutlineProvider {
    public final Rect a = new Rect();
    public final RectF b = new RectF();
    public final RectF c = new RectF();
    public final c73 d;

    public z63(c73 c73Var) {
        this.d = c73Var;
    }

    @Override
    public final void getOutline(View view, Outline outline) {
        c73 c73Var = this.d;
        float V1 = nm.V1(c73Var.e, nm.M(8.0f), c73Var.j);
        RectF rectF = this.b;
        rectF.set(0.0f, 0.0f, view.getMeasuredWidth(), view.getMeasuredHeight());
        RectF rectF2 = c73Var.f;
        float f = c73Var.j;
        RectF rectF3 = this.c;
        nm.Z1(f, rectF2, rectF, rectF3);
        Rect rect = this.a;
        rectF3.round(rect);
        outline.setRoundRect(rect, V1);
    }
}
