package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TextView;
public final class wb2 extends TextView {
    public v4b a;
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
        v4b v4bVar = new v4b(10);
        this.a = v4bVar;
        v4bVar.N = 100;
        v4bVar.I = false;
        v4bVar.L = true;
        v4bVar.G = false;
        v4bVar.J = true;
        v4bVar.H = true;
        v4bVar.r = (byte) 1;
        v4bVar.w = 0.98f;
        v4bVar.v = 0.98f;
        v4bVar.u = 0.98f;
        v4bVar.g = false;
        v4bVar.o = 0.0f;
        v4bVar.x = (short) 750;
        v4bVar.y = (short) 750;
        v4bVar.c();
        RectF rectF = bm.P;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        this.a.a.set(rectF);
        this.a.b.set(rectF);
        this.a.f();
        this.b.reset();
        this.b.addRoundRect(rectF, getHeight() / 2.0f, getHeight() / 2.0f, Path.Direction.CW);
    }
}
