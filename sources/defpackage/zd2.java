package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TextView;
public final class zd2 extends TextView {
    public tdb a;
    private final Path b;

    public zd2(Context context) {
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
        tdb tdbVar = new tdb(10);
        this.a = tdbVar;
        tdbVar.N = 100;
        tdbVar.I = false;
        tdbVar.L = true;
        tdbVar.G = false;
        tdbVar.J = true;
        tdbVar.H = true;
        tdbVar.r = (byte) 1;
        tdbVar.w = 0.98f;
        tdbVar.v = 0.98f;
        tdbVar.u = 0.98f;
        tdbVar.g = false;
        tdbVar.o = 0.0f;
        tdbVar.x = (short) 750;
        tdbVar.y = (short) 750;
        tdbVar.c();
        RectF rectF = cn.P;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        this.a.a.set(rectF);
        this.a.b.set(rectF);
        this.a.f();
        this.b.reset();
        this.b.addRoundRect(rectF, getHeight() / 2.0f, getHeight() / 2.0f, Path.Direction.CW);
    }
}
