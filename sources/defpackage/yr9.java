package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
public final class yr9 extends qr9 {
    public final Paint Z;

    public yr9(us9 us9Var, Rect rect, int i) {
        super(us9Var, rect, i);
        this.Z = new Paint(1);
    }

    @Override
    public final int J() {
        Rect rect = this.b;
        return am.M(12.0f) + rect.top + rect.bottom;
    }

    @Override
    public final int L() {
        return am.M(32.0f);
    }

    @Override
    public final void X(Canvas canvas) {
        int i;
        us9 us9Var = this.a;
        int i2 = us9Var.C;
        int i3 = us9Var.S;
        int i4 = i2 + i3 + us9Var.T;
        Rect rect = this.b;
        int i5 = rect.left;
        int i6 = (i4 - i5) - rect.right;
        int i7 = i6 / 2;
        float f = (((i6 - i7) / 2.0f) - i3) + i5;
        float M = (am.M(12.0f) - am.M(1.0f)) / 2.0f;
        if (us9Var.D()) {
            i = jwb.ll;
        } else {
            i = jwb.kl;
        }
        int w0 = jwb.w0(i, us9Var.D);
        Paint paint = this.Z;
        paint.setColor(w0);
        RectF rectF = am.P;
        rectF.set(f, M, i7 + f, am.M(1.0f) + M);
        canvas.drawRoundRect(rectF, am.M(0.5f), am.M(0.5f), paint);
    }
}
