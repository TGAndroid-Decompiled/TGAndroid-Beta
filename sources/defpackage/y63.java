package defpackage;

import android.graphics.Outline;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewOutlineProvider;
public final class y63 extends ViewOutlineProvider {
    public final Rect a = new Rect();
    public final RectF b = new RectF();
    public final RectF c = new RectF();
    public final b73 d;

    public y63(b73 b73Var) {
        this.d = b73Var;
    }

    @Override
    public final void getOutline(View view, Outline outline) {
        b73 b73Var = this.d;
        float V1 = nm.V1(b73Var.e, nm.M(8.0f), b73Var.j);
        RectF rectF = this.b;
        rectF.set(0.0f, 0.0f, view.getMeasuredWidth(), view.getMeasuredHeight());
        RectF rectF2 = b73Var.f;
        float f = b73Var.j;
        RectF rectF3 = this.c;
        nm.Z1(f, rectF2, rectF, rectF3);
        Rect rect = this.a;
        rectF3.round(rect);
        outline.setRoundRect(rect, V1);
    }
}
