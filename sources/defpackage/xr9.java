package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
public final class xr9 extends qr9 {
    public final Paint Z;

    public xr9(us9 us9Var, Rect rect, int i) {
        super(us9Var, rect, i);
        this.Z = new Paint(1);
    }

    @Override
    public final int J() {
        Rect rect = this.b;
        return gp9.w(6.0f, rect.top, 1) + rect.bottom;
    }

    @Override
    public final int L() {
        Rect rect = this.b;
        return am.M(32.0f) + rect.left + rect.right;
    }

    @Override
    public final void X(Canvas canvas) {
        int i;
        int i2;
        float f;
        us9 us9Var = this.a;
        if (us9Var.D()) {
            i = jwb.vl;
        } else {
            i = jwb.ul;
        }
        int w0 = jwb.w0(i, us9Var.D);
        Paint paint = this.Z;
        paint.setColor(w0);
        float f2 = -us9Var.S;
        int i3 = us9Var.C + us9Var.T;
        Rect rect = this.b;
        float f3 = (i3 - rect.left) - rect.right;
        float f4 = 0.0f;
        if (us9Var.s) {
            if (this.U) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            if (this.T) {
                f4 = 1.0f;
            }
            f4 = am.U1(f, f4, us9Var.t);
        } else if (this.T) {
            f4 = 1.0f;
        }
        wr9 wr9Var = this.O;
        if (wr9Var != null) {
            i2 = wr9Var.b.bottom;
        } else {
            i2 = 0;
        }
        float U1 = am.U1((-1.0f) - i2, am.M(6.0f), f4);
        canvas.drawRect(f2, U1, f3, U1 + 1.0f, paint);
    }
}
