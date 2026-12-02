package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
public final class xc1 extends Drawable {
    public final Paint a;
    public float b;
    public float c;
    public long d;
    public boolean e;
    public boolean f;
    public boolean g;
    public final l79 h;
    public final ehb i;
    public final ehb j;

    public xc1(ehb ehbVar, ehb ehbVar2) {
        this.j = ehbVar;
        Paint paint = new Paint(1);
        this.a = paint;
        this.c = 1.0f;
        this.i = ehbVar2;
        l79 l79Var = new l79(2131623976, ol.M(28.0f), ol.M(28.0f), false, null);
        this.h = l79Var;
        l79Var.p0 = true;
        paint.setColor(-2406842);
        l79Var.a0 = true;
        l79Var.L(-2406842, "Cup Red");
        l79Var.L(-2406842, "Box");
        l79Var.j();
    }

    @Override
    public final void draw(Canvas canvas) {
        boolean z = this.g;
        l79 l79Var = this.h;
        if (z) {
            l79Var.setAlpha((int) (this.b * 255.0f * this.c));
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
        l79Var.setBounds(getBounds());
        if (this.g) {
            l79Var.draw(canvas);
        }
        if (!this.g || !l79Var.p()) {
            canvas.drawCircle(getBounds().centerX(), getBounds().centerY(), ol.M(5.0f), paint);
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
