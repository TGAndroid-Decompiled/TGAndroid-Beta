package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
public final class w15 extends nwa {
    public final b25 U;

    public w15(b25 b25Var, Context context) {
        super(context, null);
        this.U = b25Var;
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
        b25 b25Var = this.U;
        b25Var.j1.a = b25Var.i1.c(drawable);
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.M) {
            b25 b25Var = this.U;
            e55 e55Var = b25Var.j1.a;
            if (e55Var instanceof i55) {
                i55 i55Var = (i55) e55Var;
                int width = getWidth();
                int height = getHeight();
                i55Var.h = width;
                i55Var.n = height;
            }
            b25Var.j1.J(0.0f, 0.0f, getWidth(), getHeight(), canvas);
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
