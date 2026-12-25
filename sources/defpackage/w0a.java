package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
public final class w0a extends o0a {
    public final Paint c0;

    public w0a(s1a s1aVar, Rect rect, int i) {
        super(s1aVar, rect, i);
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
        s1a s1aVar = this.a;
        int i2 = s1aVar.C;
        int i3 = s1aVar.S;
        int i4 = i2 + i3 + s1aVar.T;
        Rect rect = this.b;
        int i5 = rect.left;
        int i6 = (i4 - i5) - rect.right;
        int i7 = i6 / 2;
        float f = (((i6 - i7) / 2.0f) - i3) + i5;
        float M = (cn.M(12.0f) - cn.M(1.0f)) / 2.0f;
        if (s1aVar.D()) {
            i = d7c.fl;
        } else {
            i = d7c.el;
        }
        int u0 = d7c.u0(i, s1aVar.D);
        Paint paint = this.c0;
        paint.setColor(u0);
        RectF rectF = cn.P;
        rectF.set(f, M, i7 + f, cn.M(1.0f) + M);
        canvas.drawRoundRect(rectF, cn.M(0.5f), cn.M(0.5f), paint);
    }
}
