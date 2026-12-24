package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
public final class x1a extends p1a {
    public final Paint c0;

    public x1a(t2a t2aVar, Rect rect, int i) {
        super(t2aVar, rect, i);
        this.c0 = new Paint(1);
    }

    @Override
    public final int J() {
        Rect rect = this.b;
        return cn.M(12.0f) + rect.top + rect.bottom;
    }

    @Override
    public final int L() {
        return cn.M(32.0f);
    }

    @Override
    public final void X(Canvas canvas) {
        int i;
        t2a t2aVar = this.a;
        int i2 = t2aVar.C;
        int i3 = t2aVar.S;
        int i4 = i2 + i3 + t2aVar.T;
        Rect rect = this.b;
        int i5 = rect.left;
        int i6 = (i4 - i5) - rect.right;
        int i7 = i6 / 2;
        float f = (((i6 - i7) / 2.0f) - i3) + i5;
        float M = (cn.M(12.0f) - cn.M(1.0f)) / 2.0f;
        if (t2aVar.D()) {
            i = l8c.fl;
        } else {
            i = l8c.el;
        }
        int u0 = l8c.u0(i, t2aVar.D);
        Paint paint = this.c0;
        paint.setColor(u0);
        RectF rectF = cn.P;
        rectF.set(f, M, i7 + f, cn.M(1.0f) + M);
        canvas.drawRoundRect(rectF, cn.M(0.5f), cn.M(0.5f), paint);
    }
}
