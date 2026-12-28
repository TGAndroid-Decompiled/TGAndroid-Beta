package defpackage;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
public final class z65 implements c75 {
    public final Paint a = new Paint(1);
    public int b;

    public final void a(int i) {
        if (this.b != i) {
            this.b = i;
            this.a.setColor(i);
        }
    }

    @Override
    public final void g(Paint paint, float f, float f2, float f3, float f4, float f5) {
        paint.setShader(null);
        paint.setColor(this.b);
        paint.setAlpha(rh4.f(f5, Color.alpha(this.b)));
    }

    @Override
    public final void n(float f, float f2, float f3, float f4, Canvas canvas) {
        canvas.drawRect(f, f2, f3, f4, this.a);
    }
}
