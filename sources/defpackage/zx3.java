package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
public final class zx3 extends wx3 {
    public static final Paint e = new Paint(2);
    public static final Rect f = new Rect();
    public vx3 c;
    public boolean d;

    @Override
    public final boolean a() {
        Bitmap[][] bitmapArr = ay3.f;
        vx3 vx3Var = this.c;
        if (bitmapArr[vx3Var.a][vx3Var.b] != null) {
            return true;
        }
        return false;
    }

    @Override
    public final void b() {
        if (!a()) {
            vx3 vx3Var = this.c;
            ay3.i(vx3Var.a, vx3Var.b);
        }
    }

    @Override
    public final void draw(Canvas canvas) {
        Rect bounds;
        int i;
        int i2;
        int i3;
        int i4;
        boolean z = this.d;
        vx3 vx3Var = this.c;
        if (!a()) {
            ay3.i(vx3Var.a, vx3Var.b);
            Paint paint = ay3.d;
            paint.setColor(this.b);
            Rect bounds2 = getBounds();
            canvas.drawCircle(bounds2.centerX(), bounds2.centerY(), bounds2.width() * 0.4f, paint);
            return;
        }
        if (this.a) {
            Rect bounds3 = getBounds();
            int centerX = bounds3.centerX();
            int centerY = bounds3.centerY();
            boolean z2 = this.a;
            if (z2) {
                i = ay3.c;
            } else {
                i = ay3.b;
            }
            bounds = f;
            bounds.left = centerX - (i / 2);
            if (z2) {
                i2 = ay3.c;
            } else {
                i2 = ay3.b;
            }
            bounds.right = (i2 / 2) + centerX;
            if (z2) {
                i3 = ay3.c;
            } else {
                i3 = ay3.b;
            }
            bounds.top = centerY - (i3 / 2);
            if (z2) {
                i4 = ay3.c;
            } else {
                i4 = ay3.b;
            }
            bounds.bottom = (i4 / 2) + centerY;
        } else {
            bounds = getBounds();
        }
        if (!canvas.quickReject(bounds.left, bounds.top, bounds.right, bounds.bottom, Canvas.EdgeType.AA)) {
            if (z) {
                canvas.save();
                canvas.scale(-1.0f, 1.0f, bounds.centerX(), bounds.centerY());
            }
            canvas.drawBitmap(ay3.f[vx3Var.a][vx3Var.b], (Rect) null, bounds, e);
            if (z) {
                canvas.restore();
            }
        }
    }

    @Override
    public final int getOpacity() {
        return -2;
    }

    @Override
    public final void setAlpha(int i) {
        e.setAlpha(i);
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
