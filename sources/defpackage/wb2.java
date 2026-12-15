package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TextView;
public final class wb2 extends TextView {
    public y4b a;
    private final Path b;

    public wb2(Context context) {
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
        y4b y4bVar = new y4b(10);
        this.a = y4bVar;
        y4bVar.N = 100;
        y4bVar.I = false;
        y4bVar.L = true;
        y4bVar.G = false;
        y4bVar.J = true;
        y4bVar.H = true;
        y4bVar.r = (byte) 1;
        y4bVar.w = 0.98f;
        y4bVar.v = 0.98f;
        y4bVar.u = 0.98f;
        y4bVar.g = false;
        y4bVar.o = 0.0f;
        y4bVar.x = (short) 750;
        y4bVar.y = (short) 750;
        y4bVar.c();
        RectF rectF = bm.P;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        this.a.a.set(rectF);
        this.a.b.set(rectF);
        this.a.f();
        this.b.reset();
        this.b.addRoundRect(rectF, getHeight() / 2.0f, getHeight() / 2.0f, Path.Direction.CW);
    }
}
