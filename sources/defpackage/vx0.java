package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
public final class vx0 {
    public final zx0 a;
    public final RectF b = new RectF();
    public final float[] c = new float[8];
    private final Path d = new Path();
    public final Paint e = new Paint(1);

    public vx0(zx0 zx0Var) {
        this.a = zx0Var;
    }

    public final void a(Canvas canvas, boolean z, boolean z2, int i, float f) {
        int i2;
        zx0 zx0Var = this.a;
        if (z2) {
            i2 = 0;
        } else {
            i2 = (int) zx0Var.H;
        }
        int i3 = (int) (i2 * f);
        int M = hl.M(10.0f) * Math.min(1, i3 / hl.M(60.0f));
        if (i3 <= 0) {
            return;
        }
        float[] fArr = this.c;
        fArr[3] = 0.0f;
        fArr[2] = 0.0f;
        fArr[1] = 0.0f;
        fArr[0] = 0.0f;
        float f2 = M;
        fArr[7] = f2;
        fArr[6] = f2;
        fArr[5] = f2;
        fArr[4] = f2;
        this.d.rewind();
        float y = (zx0Var.getY() + zx0Var.getHeight()) - i3;
        RectF rectF = this.b;
        rectF.set(0.0f, 0.0f, i, y);
        this.d.addRoundRect(rectF, fArr, Path.Direction.CW);
        Paint paint = this.e;
        paint.setAlpha(0);
        if (z) {
            paint.setShadowLayer(hl.M(2.0f), 0.0f, hl.M(1.0f), 268435456);
            canvas.drawPath(this.d, paint);
        }
        canvas.clipPath(this.d);
    }
}
