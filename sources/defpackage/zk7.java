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
public final class zk7 extends Drawable {
    private final Path a;
    public final Paint b;
    public final Paint c;
    public final Paint d;
    public boolean e;
    public final lm f;

    public zk7() {
        Path path = new Path();
        this.a = path;
        Paint paint = new Paint(1);
        this.b = paint;
        Paint paint2 = new Paint(1);
        this.c = paint2;
        Paint paint3 = new Paint(1);
        this.d = paint3;
        this.f = new lm(new gg7(this, (byte) 2), 320L, q53.h, 0);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setColor(-1);
        paint2.setPathEffect(new CornerPathEffect(gl.O(2.0f)));
        paint2.setColor(-1);
        paint3.setStyle(style);
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        path.moveTo(-gl.O(3.75f), -gl.O(5.4166f));
        path.lineTo(gl.O(3.75f), 0.0f);
        path.lineTo(-gl.O(3.75f), gl.O(5.4166f));
        path.close();
    }

    @Override
    public final void draw(Canvas canvas) {
        Canvas canvas2;
        float O = gl.O(1.66f);
        Paint paint = this.b;
        paint.setStrokeWidth(O);
        float O2 = gl.O(3.32f);
        Paint paint2 = this.d;
        paint2.setStrokeWidth(O2);
        float d = this.f.d(this.e);
        float centerX = getBounds().centerX();
        float centerY = getBounds().centerY();
        float O3 = gl.O(10.66f);
        RectF rectF = gl.P;
        rectF.set(centerX - O3, centerY - O3, centerX + O3, O3 + centerY);
        canvas.drawRoundRect(rectF, gl.O(8.33f), gl.O(8.33f), paint);
        int i = (d > 0.0f ? 1 : (d == 0.0f ? 0 : -1));
        if (i > 0) {
            canvas.saveLayerAlpha(rectF, 255, 31);
        } else {
            canvas.save();
        }
        canvas.save();
        canvas.translate(gl.O(1.0f) + centerX, centerY - gl.O(0.5f));
        canvas.drawPath(this.a, this.c);
        canvas.restore();
        if (i > 0) {
            if (this.e) {
                canvas2 = canvas;
                canvas2.drawLine(centerX - gl.O(8.33f), centerY - gl.O(8.33f), pp1.e(16.66f, d, centerX - gl.O(8.33f)), pp1.e(16.66f, d, centerY - gl.O(8.33f)), paint2);
                canvas2.drawLine(centerX - gl.O(8.33f), centerY - gl.O(8.33f), pp1.e(16.66f, d, centerX - gl.O(8.33f)), pp1.e(16.66f, d, centerY - gl.O(8.33f)), paint);
            } else {
                canvas2 = canvas;
                canvas2.drawLine(gl.O(8.33f) + centerX, gl.O(8.33f) + centerY, (gl.O(8.33f) + centerX) - (gl.O(16.66f) * d), (gl.O(8.33f) + centerY) - (gl.O(16.66f) * d), paint2);
                canvas2.drawLine(gl.O(8.33f) + centerX, gl.O(8.33f) + centerY, (gl.O(8.33f) + centerX) - (gl.O(16.66f) * d), (gl.O(8.33f) + centerY) - (gl.O(16.66f) * d), paint);
            }
        } else {
            canvas2 = canvas;
        }
        canvas2.restore();
    }

    @Override
    public final int getIntrinsicHeight() {
        return gl.M(24.0f);
    }

    @Override
    public final int getIntrinsicWidth() {
        return gl.M(24.0f);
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
