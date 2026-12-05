package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
public final class yq9 extends rq9 {
    public final Paint Z;

    public yq9(vr9 vr9Var, Rect rect, int i) {
        super(vr9Var, rect, i);
        this.Z = new Paint(1);
    }

    @Override
    public final int J() {
        Rect rect = this.b;
        return io9.v(6.0f, rect.top, 1) + rect.bottom;
    }

    @Override
    public final int L() {
        Rect rect = this.b;
        return pl.M(32.0f) + rect.left + rect.right;
    }

    @Override
    public final void X(Canvas canvas) {
        int i;
        int i2;
        float f;
        vr9 vr9Var = this.a;
        if (vr9Var.D()) {
            i = lvb.xl;
        } else {
            i = lvb.wl;
        }
        int v0 = lvb.v0(i, vr9Var.D);
        Paint paint = this.Z;
        paint.setColor(v0);
        float f2 = -vr9Var.S;
        int i3 = vr9Var.C + vr9Var.T;
        Rect rect = this.b;
        float f3 = (i3 - rect.left) - rect.right;
        float f4 = 0.0f;
        if (vr9Var.s) {
            if (this.U) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            if (this.T) {
                f4 = 1.0f;
            }
            f4 = pl.T1(f, f4, vr9Var.t);
        } else if (this.T) {
            f4 = 1.0f;
        }
        xq9 xq9Var = this.O;
        if (xq9Var != null) {
            i2 = xq9Var.b.bottom;
        } else {
            i2 = 0;
        }
        float T1 = pl.T1((-1.0f) - i2, pl.M(6.0f), f4);
        canvas.drawRect(f2, T1, f3, T1 + 1.0f, paint);
    }
}
