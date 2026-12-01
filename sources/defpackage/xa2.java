package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TextView;
public final class xa2 extends TextView {
    public c0b a;
    private final Path b;

    public xa2(Context context) {
        super(context);
        this.b = new Path();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.a != null) {
            canvas.save();
            canvas.clipPath(this.b);
            this.a.d(canvas);
            canvas.restore();
            invalidate();
        }
        super.onDraw(canvas);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        c0b c0bVar = new c0b(10);
        this.a = c0bVar;
        c0bVar.N = 100;
        c0bVar.I = false;
        c0bVar.L = true;
        c0bVar.G = false;
        c0bVar.J = true;
        c0bVar.H = true;
        c0bVar.r = (byte) 1;
        c0bVar.w = 0.98f;
        c0bVar.v = 0.98f;
        c0bVar.u = 0.98f;
        c0bVar.g = false;
        c0bVar.o = 0.0f;
        c0bVar.x = (short) 750;
        c0bVar.y = (short) 750;
        c0bVar.c();
        RectF rectF = gl.P;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        this.a.a.set(rectF);
        this.a.b.set(rectF);
        this.a.f();
        this.b.reset();
        this.b.addRoundRect(rectF, getHeight() / 2.0f, getHeight() / 2.0f, Path.Direction.CW);
    }
}
