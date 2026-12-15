package defpackage;

import android.graphics.Outline;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewOutlineProvider;
public final class w73 extends ViewOutlineProvider {
    public final Rect a = new Rect();
    public final RectF b = new RectF();
    public final RectF c = new RectF();
    public final z73 d;

    public w73(z73 z73Var) {
        this.d = z73Var;
    }

    @Override
    public final void getOutline(View view, Outline outline) {
        z73 z73Var = this.d;
        float U1 = bm.U1(z73Var.e, bm.M(8.0f), z73Var.j);
        RectF rectF = this.b;
        rectF.set(0.0f, 0.0f, view.getMeasuredWidth(), view.getMeasuredHeight());
        RectF rectF2 = z73Var.f;
        float f = z73Var.j;
        RectF rectF3 = this.c;
        bm.Y1(f, rectF2, rectF, rectF3);
        Rect rect = this.a;
        rectF3.round(rect);
        outline.setRoundRect(rect, U1);
    }
}
