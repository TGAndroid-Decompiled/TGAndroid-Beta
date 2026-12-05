package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
public final class zq9 extends rq9 {
    public final Paint Z;

    public zq9(vr9 vr9Var, Rect rect, int i) {
        super(vr9Var, rect, i);
        this.Z = new Paint(1);
    }

    @Override
    public final int J() {
        Rect rect = this.b;
        return pl.M(12.0f) + rect.top + rect.bottom;
    }

    @Override
    public final int L() {
        return pl.M(32.0f);
    }

    @Override
    public final void X(Canvas canvas) {
        int i;
        vr9 vr9Var = this.a;
        int i2 = vr9Var.C;
        int i3 = vr9Var.S;
        int i4 = i2 + i3 + vr9Var.T;
        Rect rect = this.b;
        int i5 = rect.left;
        int i6 = (i4 - i5) - rect.right;
        int i7 = i6 / 2;
        float f = (((i6 - i7) / 2.0f) - i3) + i5;
        float M = (pl.M(12.0f) - pl.M(1.0f)) / 2.0f;
        if (vr9Var.D()) {
            i = lvb.nl;
        } else {
            i = lvb.ml;
        }
        int v0 = lvb.v0(i, vr9Var.D);
        Paint paint = this.Z;
        paint.setColor(v0);
        RectF rectF = pl.P;
        rectF.set(f, M, i7 + f, pl.M(1.0f) + M);
        canvas.drawRoundRect(rectF, pl.M(0.5f), pl.M(0.5f), paint);
    }
}
