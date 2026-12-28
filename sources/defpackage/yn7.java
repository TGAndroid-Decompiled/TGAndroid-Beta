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
public final class yn7 extends Drawable {
    private final Path a;
    public final Paint b;
    public final Paint c;
    public final Paint d;
    public boolean e;
    public final sn f;

    public yn7() {
        Path path = new Path();
        this.a = path;
        Paint paint = new Paint(1);
        this.b = paint;
        Paint paint2 = new Paint(1);
        this.c = paint2;
        Paint paint3 = new Paint(1);
        this.d = paint3;
        this.f = new sn(new av6(this, (byte) 15), 320L, h63.h, 0);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setColor(-1);
        paint2.setPathEffect(new CornerPathEffect(nm.O(2.0f)));
        paint2.setColor(-1);
        paint3.setStyle(style);
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        path.moveTo(-nm.O(3.75f), -nm.O(5.4166f));
        path.lineTo(nm.O(3.75f), 0.0f);
        path.lineTo(-nm.O(3.75f), nm.O(5.4166f));
        path.close();
    }

    @Override
    public final void draw(Canvas canvas) {
        Canvas canvas2;
        float O = nm.O(1.66f);
        Paint paint = this.b;
        paint.setStrokeWidth(O);
        float O2 = nm.O(3.32f);
        Paint paint2 = this.d;
        paint2.setStrokeWidth(O2);
        float e = this.f.e(this.e);
        float centerX = getBounds().centerX();
        float centerY = getBounds().centerY();
        float O3 = nm.O(10.66f);
        RectF rectF = nm.P;
        rectF.set(centerX - O3, centerY - O3, centerX + O3, O3 + centerY);
        canvas.drawRoundRect(rectF, nm.O(8.33f), nm.O(8.33f), paint);
        int i = (e > 0.0f ? 1 : (e == 0.0f ? 0 : -1));
        if (i > 0) {
            canvas.saveLayerAlpha(rectF, 255, 31);
        } else {
            canvas.save();
        }
        canvas.save();
        canvas.translate(nm.O(1.0f) + centerX, centerY - nm.O(0.5f));
        canvas.drawPath(this.a, this.c);
        canvas.restore();
        if (i > 0) {
            if (this.e) {
                canvas2 = canvas;
                canvas2.drawLine(centerX - nm.O(8.33f), centerY - nm.O(8.33f), mq1.e(16.66f, e, centerX - nm.O(8.33f)), mq1.e(16.66f, e, centerY - nm.O(8.33f)), paint2);
                canvas2.drawLine(centerX - nm.O(8.33f), centerY - nm.O(8.33f), mq1.e(16.66f, e, centerX - nm.O(8.33f)), mq1.e(16.66f, e, centerY - nm.O(8.33f)), paint);
            } else {
                canvas2 = canvas;
                canvas2.drawLine(nm.O(8.33f) + centerX, nm.O(8.33f) + centerY, (nm.O(8.33f) + centerX) - (nm.O(16.66f) * e), (nm.O(8.33f) + centerY) - (nm.O(16.66f) * e), paint2);
                canvas2.drawLine(nm.O(8.33f) + centerX, nm.O(8.33f) + centerY, (nm.O(8.33f) + centerX) - (nm.O(16.66f) * e), (nm.O(8.33f) + centerY) - (nm.O(16.66f) * e), paint);
            }
        } else {
            canvas2 = canvas;
        }
        canvas2.restore();
    }

    @Override
    public final int getIntrinsicHeight() {
        return nm.M(24.0f);
    }

    @Override
    public final int getIntrinsicWidth() {
        return nm.M(24.0f);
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
