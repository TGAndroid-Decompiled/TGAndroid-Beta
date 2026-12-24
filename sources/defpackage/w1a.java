package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
public final class w1a extends p1a {
    public final Paint c0;

    public w1a(t2a t2aVar, Rect rect, int i) {
        super(t2aVar, rect, i);
        this.c0 = new Paint(1);
    }

    @Override
    public final int J() {
        Rect rect = this.b;
        return dg9.w(6.0f, rect.top, 1) + rect.bottom;
    }

    @Override
    public final int L() {
        Rect rect = this.b;
        return cn.M(32.0f) + rect.left + rect.right;
    }

    @Override
    public final void X(Canvas canvas) {
        int i;
        int i2;
        float f;
        t2a t2aVar = this.a;
        if (t2aVar.D()) {
            i = l8c.pl;
        } else {
            i = l8c.ol;
        }
        int u0 = l8c.u0(i, t2aVar.D);
        Paint paint = this.c0;
        paint.setColor(u0);
        float f2 = -t2aVar.S;
        int i3 = t2aVar.C + t2aVar.T;
        Rect rect = this.b;
        float f3 = (i3 - rect.left) - rect.right;
        float f4 = 0.0f;
        if (t2aVar.s) {
            if (this.X) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            if (this.W) {
                f4 = 1.0f;
            }
            f4 = cn.V1(f, f4, t2aVar.t);
        } else if (this.W) {
            f4 = 1.0f;
        }
        v1a v1aVar = this.R;
        if (v1aVar != null) {
            i2 = v1aVar.b.bottom;
        } else {
            i2 = 0;
        }
        float V1 = cn.V1((-1.0f) - i2, cn.M(6.0f), f4);
        canvas.drawRect(f2, V1, f3, V1 + 1.0f, paint);
    }
}
