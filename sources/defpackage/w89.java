package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
public final class w89 extends Drawable {
    public final byte a;
    public final byte b;
    public final x89 c;

    public w89(x89 x89Var, int i, int i2) {
        this.c = x89Var;
        this.a = i;
        this.b = i2;
    }

    @Override
    public final void draw(Canvas canvas) {
        Rect rect = pl.Q;
        int centerX = getBounds().centerX();
        float f = this.a;
        int M = centerX - (pl.M(f) / 2);
        int centerY = getBounds().centerY();
        float f2 = this.b;
        rect.set(M, centerY - (pl.M(f2) / 2), (pl.M(f) / 2) + getBounds().centerX(), (pl.M(f2) / 2) + getBounds().centerY());
        x89 x89Var = this.c;
        x89Var.c.j0(rect);
        x89Var.c.h(canvas, null);
    }

    @Override
    public final int getOpacity() {
        return -2;
    }

    @Override
    public final void setAlpha(int i) {
        this.c.c.setAlpha(i / 255.0f);
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
        this.c.c.p1 = colorFilter;
    }
}
