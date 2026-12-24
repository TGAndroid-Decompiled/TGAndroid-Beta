package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
public final class xj9 extends Drawable {
    public final byte a;
    public final byte b;
    public final yj9 c;

    public xj9(yj9 yj9Var, int i, int i2) {
        this.c = yj9Var;
        this.a = i;
        this.b = i2;
    }

    @Override
    public final void draw(Canvas canvas) {
        Rect rect = cn.Q;
        int centerX = getBounds().centerX();
        float f = this.a;
        int M = centerX - (cn.M(f) / 2);
        int centerY = getBounds().centerY();
        float f2 = this.b;
        rect.set(M, centerY - (cn.M(f2) / 2), (cn.M(f) / 2) + getBounds().centerX(), (cn.M(f2) / 2) + getBounds().centerY());
        yj9 yj9Var = this.c;
        yj9Var.c.i0(rect);
        yj9Var.c.g(canvas);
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
        this.c.c.r1 = colorFilter;
    }
}
