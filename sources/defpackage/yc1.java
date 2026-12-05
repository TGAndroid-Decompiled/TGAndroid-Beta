package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
public final class yc1 extends Drawable {
    public final Paint a;
    public float b;
    public float c;
    public long d;
    public boolean e;
    public boolean f;
    public boolean g;
    public final u89 h;
    public final rib i;
    public final rib j;

    public yc1(rib ribVar, rib ribVar2) {
        this.j = ribVar;
        Paint paint = new Paint(1);
        this.a = paint;
        this.c = 1.0f;
        this.i = ribVar2;
        u89 u89Var = new u89(2131623976, pl.M(28.0f), pl.M(28.0f), false, null);
        this.h = u89Var;
        u89Var.p0 = true;
        paint.setColor(-2406842);
        u89Var.a0 = true;
        u89Var.M(-2406842, "Cup Red");
        u89Var.M(-2406842, "Box");
        u89Var.j();
    }

    @Override
    public final void draw(Canvas canvas) {
        boolean z = this.g;
        u89 u89Var = this.h;
        if (z) {
            u89Var.setAlpha((int) (this.b * 255.0f * this.c));
        }
        Paint paint = this.a;
        paint.setAlpha((int) (this.b * 255.0f * this.c));
        long currentTimeMillis = System.currentTimeMillis() - this.d;
        if (!this.e && !this.g) {
            float f = this.b - (((float) currentTimeMillis) / 600.0f);
            this.b = f;
            if (f <= 0.0f) {
                this.b = 0.0f;
                this.e = true;
            }
        } else {
            float f2 = (((float) currentTimeMillis) / 600.0f) + this.b;
            this.b = f2;
            if (f2 >= 1.0f) {
                this.b = 1.0f;
                this.e = false;
            }
        }
        this.d = System.currentTimeMillis();
        u89Var.setBounds(getBounds());
        if (this.g) {
            u89Var.draw(canvas);
        }
        if (!this.g || !u89Var.q()) {
            canvas.drawCircle(getBounds().centerX(), getBounds().centerY(), pl.M(5.0f), paint);
        }
        this.j.invalidate();
    }

    @Override
    public final int getOpacity() {
        return -2;
    }

    @Override
    public final void setAlpha(int i) {
        this.c = i / 255.0f;
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
