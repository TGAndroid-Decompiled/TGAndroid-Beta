package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
public final class zn9 extends sn9 {
    public final Paint Z;

    public zn9(wo9 wo9Var, Rect rect, int i) {
        super(wo9Var, rect, i);
        this.Z = new Paint(1);
    }

    @Override
    public final int J() {
        Rect rect = this.b;
        return jl9.v(6.0f, rect.top, 1) + rect.bottom;
    }

    @Override
    public final int L() {
        Rect rect = this.b;
        return hl.M(32.0f) + rect.left + rect.right;
    }

    @Override
    public final void X(Canvas canvas) {
        int i;
        int i2;
        float f;
        wo9 wo9Var = this.a;
        if (wo9Var.D()) {
            i = xrb.xl;
        } else {
            i = xrb.wl;
        }
        int v0 = xrb.v0(i, wo9Var.D);
        Paint paint = this.Z;
        paint.setColor(v0);
        float f2 = -wo9Var.S;
        int i3 = wo9Var.C + wo9Var.T;
        Rect rect = this.b;
        float f3 = (i3 - rect.left) - rect.right;
        float f4 = 0.0f;
        if (wo9Var.s) {
            if (this.U) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            if (this.T) {
                f4 = 1.0f;
            }
            f4 = hl.S1(f, f4, wo9Var.t);
        } else if (this.T) {
            f4 = 1.0f;
        }
        yn9 yn9Var = this.O;
        if (yn9Var != null) {
            i2 = yn9Var.b.bottom;
        } else {
            i2 = 0;
        }
        float S1 = hl.S1((-1.0f) - i2, hl.M(6.0f), f4);
        canvas.drawRect(f2, S1, f3, S1 + 1.0f, paint);
    }
}
