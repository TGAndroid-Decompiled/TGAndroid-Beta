package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
public final class y15 extends pwa {
    public final d25 U;

    public y15(d25 d25Var, Context context) {
        super(context, null);
        this.U = d25Var;
    }

    @Override
    public final boolean H() {
        return false;
    }

    @Override
    public final boolean I() {
        return false;
    }

    @Override
    public final void N(Drawable drawable) {
        d25 d25Var = this.U;
        d25Var.j1.a = d25Var.i1.c(drawable);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.M) {
            d25 d25Var = this.U;
            g55 g55Var = d25Var.j1.a;
            if (g55Var instanceof k55) {
                k55 k55Var = (k55) g55Var;
                int width = getWidth();
                int height = getHeight();
                k55Var.h = width;
                k55Var.n = height;
            }
            d25Var.j1.J(0.0f, 0.0f, getWidth(), getHeight(), canvas);
            return false;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override
    public final Drawable getNewDrawable() {
        Drawable drawable = this.U.t1;
        if (drawable != null) {
            return drawable;
        }
        return super.getNewDrawable();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.U.y0();
    }
}
