package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TextView;
public final class wb2 extends TextView {
    public z4b a;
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
        z4b z4bVar = new z4b(10);
        this.a = z4bVar;
        z4bVar.N = 100;
        z4bVar.I = false;
        z4bVar.L = true;
        z4bVar.G = false;
        z4bVar.J = true;
        z4bVar.H = true;
        z4bVar.r = (byte) 1;
        z4bVar.w = 0.98f;
        z4bVar.v = 0.98f;
        z4bVar.u = 0.98f;
        z4bVar.g = false;
        z4bVar.o = 0.0f;
        z4bVar.x = (short) 750;
        z4bVar.y = (short) 750;
        z4bVar.c();
        RectF rectF = bm.P;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        this.a.a.set(rectF);
        this.a.b.set(rectF);
        this.a.f();
        this.b.reset();
        this.b.addRoundRect(rectF, getHeight() / 2.0f, getHeight() / 2.0f, Path.Direction.CW);
    }
}
