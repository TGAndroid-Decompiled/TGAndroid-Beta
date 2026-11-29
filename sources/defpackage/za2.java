package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.TextView;
public final class za2 extends TextView {
    public yxa a;
    private final Path b;

    public za2(Context context) {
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
        yxa yxaVar = new yxa(10);
        this.a = yxaVar;
        yxaVar.N = 100;
        yxaVar.I = false;
        yxaVar.L = true;
        yxaVar.G = false;
        yxaVar.J = true;
        yxaVar.H = true;
        yxaVar.r = (byte) 1;
        yxaVar.w = 0.98f;
        yxaVar.v = 0.98f;
        yxaVar.u = 0.98f;
        yxaVar.g = false;
        yxaVar.o = 0.0f;
        yxaVar.x = (short) 750;
        yxaVar.y = (short) 750;
        yxaVar.c();
        RectF rectF = hm.P;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        this.a.a.set(rectF);
        this.a.b.set(rectF);
        this.a.f();
        this.b.reset();
        this.b.addRoundRect(rectF, getHeight() / 2.0f, getHeight() / 2.0f, Path.Direction.CW);
    }
}
