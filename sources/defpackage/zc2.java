package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TextView;
public final class zc2 extends TextView {
    public vcb a;
    private final Path b;

    public zc2(Context context) {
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
        vcb vcbVar = new vcb(10);
        this.a = vcbVar;
        vcbVar.N = 100;
        vcbVar.I = false;
        vcbVar.L = true;
        vcbVar.G = false;
        vcbVar.J = true;
        vcbVar.H = true;
        vcbVar.r = (byte) 1;
        vcbVar.w = 0.98f;
        vcbVar.v = 0.98f;
        vcbVar.u = 0.98f;
        vcbVar.g = false;
        vcbVar.o = 0.0f;
        vcbVar.x = (short) 750;
        vcbVar.y = (short) 750;
        vcbVar.c();
        RectF rectF = cm.P;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        this.a.a.set(rectF);
        this.a.b.set(rectF);
        this.a.f();
        this.b.reset();
        this.b.addRoundRect(rectF, getHeight() / 2.0f, getHeight() / 2.0f, Path.Direction.CW);
    }
}
