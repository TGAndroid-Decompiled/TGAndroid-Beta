package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
public final class zo9 extends so9 {
    public final Paint Z;

    public zo9(wp9 wp9Var, Rect rect, int i) {
        super(wp9Var, rect, i);
        this.Z = new Paint(1);
    }

    @Override
    public final int J() {
        Rect rect = this.b;
        return jm9.v(6.0f, rect.top, 1) + rect.bottom;
    }

    @Override
    public final int L() {
        Rect rect = this.b;
        return gl.M(32.0f) + rect.left + rect.right;
    }

    @Override
    public final void X(Canvas canvas) {
        int i;
        int i2;
        float f;
        wp9 wp9Var = this.a;
        if (wp9Var.D()) {
            i = zsb.xl;
        } else {
            i = zsb.wl;
        }
        int v0 = zsb.v0(i, wp9Var.D);
        Paint paint = this.Z;
        paint.setColor(v0);
        float f2 = -wp9Var.S;
        int i3 = wp9Var.C + wp9Var.T;
        Rect rect = this.b;
        float f3 = (i3 - rect.left) - rect.right;
        float f4 = 0.0f;
        if (wp9Var.s) {
            if (this.U) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            if (this.T) {
                f4 = 1.0f;
            }
            f4 = gl.S1(f, f4, wp9Var.t);
        } else if (this.T) {
            f4 = 1.0f;
        }
        yo9 yo9Var = this.O;
        if (yo9Var != null) {
            i2 = yo9Var.b.bottom;
        } else {
            i2 = 0;
        }
        float S1 = gl.S1((-1.0f) - i2, gl.M(6.0f), f4);
        canvas.drawRect(f2, S1, f3, S1 + 1.0f, paint);
    }
}
