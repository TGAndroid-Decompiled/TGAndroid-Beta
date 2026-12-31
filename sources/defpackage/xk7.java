package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
public final class xk7 extends Drawable {
    private final Path a;
    public final Paint b;
    public final Paint c;
    public final Paint d;
    public boolean e;
    public final un f;

    public xk7() {
        Path path = new Path();
        this.a = path;
        Paint paint = new Paint(1);
        this.b = paint;
        Paint paint2 = new Paint(1);
        this.c = paint2;
        Paint paint3 = new Paint(1);
        this.d = paint3;
        this.f = new un(new pt6(this, (byte) 14), 320L, t43.h, 0);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setColor(-1);
        paint2.setPathEffect(new CornerPathEffect(pm.O(2.0f)));
        paint2.setColor(-1);
        paint3.setStyle(style);
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        path.moveTo(-pm.O(3.75f), -pm.O(5.4166f));
        path.lineTo(pm.O(3.75f), 0.0f);
        path.lineTo(-pm.O(3.75f), pm.O(5.4166f));
        path.close();
    }

    @Override
    public final void draw(Canvas canvas) {
        Canvas canvas2;
        float O = pm.O(1.66f);
        Paint paint = this.b;
        paint.setStrokeWidth(O);
        float O2 = pm.O(3.32f);
        Paint paint2 = this.d;
        paint2.setStrokeWidth(O2);
        float e = this.f.e(this.e);
        float centerX = getBounds().centerX();
        float centerY = getBounds().centerY();
        float O3 = pm.O(10.66f);
        RectF rectF = pm.P;
        rectF.set(centerX - O3, centerY - O3, centerX + O3, O3 + centerY);
        canvas.drawRoundRect(rectF, pm.O(8.33f), pm.O(8.33f), paint);
        int i = (e > 0.0f ? 1 : (e == 0.0f ? 0 : -1));
        if (i > 0) {
            canvas.saveLayerAlpha(rectF, 255, 31);
        } else {
            canvas.save();
        }
        canvas.save();
        canvas.translate(pm.O(1.0f) + centerX, centerY - pm.O(0.5f));
        canvas.drawPath(this.a, this.c);
        canvas.restore();
        if (i > 0) {
            if (this.e) {
                canvas2 = canvas;
                canvas2.drawLine(centerX - pm.O(8.33f), centerY - pm.O(8.33f), vp1.e(16.66f, e, centerX - pm.O(8.33f)), vp1.e(16.66f, e, centerY - pm.O(8.33f)), paint2);
                canvas2.drawLine(centerX - pm.O(8.33f), centerY - pm.O(8.33f), vp1.e(16.66f, e, centerX - pm.O(8.33f)), vp1.e(16.66f, e, centerY - pm.O(8.33f)), paint);
            } else {
                canvas2 = canvas;
                canvas2.drawLine(pm.O(8.33f) + centerX, pm.O(8.33f) + centerY, (pm.O(8.33f) + centerX) - (pm.O(16.66f) * e), (pm.O(8.33f) + centerY) - (pm.O(16.66f) * e), paint2);
                canvas2.drawLine(pm.O(8.33f) + centerX, pm.O(8.33f) + centerY, (pm.O(8.33f) + centerX) - (pm.O(16.66f) * e), (pm.O(8.33f) + centerY) - (pm.O(16.66f) * e), paint);
            }
        } else {
            canvas2 = canvas;
        }
        canvas2.restore();
    }

    @Override
    public final int getIntrinsicHeight() {
        return pm.M(24.0f);
    }

    @Override
    public final int getIntrinsicWidth() {
        return pm.M(24.0f);
    }

    @Override
    public final int getOpacity() {
        return -2;
    }

    @Override
    public final void setAlpha(int i) {
        this.b.setAlpha(i);
        this.c.setAlpha(i);
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
        this.c.setColorFilter(colorFilter);
        this.b.setColorFilter(colorFilter);
    }
}
