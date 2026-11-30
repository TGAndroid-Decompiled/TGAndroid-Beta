package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
public abstract class zzc extends Drawable {
    private final Path a = new Path();
    public final Paint b;
    public final lm c;

    public zzc() {
        Paint paint = new Paint(1);
        this.b = paint;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeCap(Paint.Cap.ROUND);
        this.c = new lm(new snc(this, (byte) 19), 350L, t43.h, 0);
    }

    @Override
    public final void draw(Canvas canvas) {
        float d = this.c.d(true);
        float centerX = getBounds().centerX();
        float centerY = getBounds().centerY();
        float width = getBounds().width();
        float f = 0.57f * width;
        this.a.rewind();
        float f2 = f / 2.0f;
        this.a.moveTo(centerX - gl.S1(f2, (-f) / 2.0f, d), centerY);
        float f3 = f2 + centerX;
        this.a.lineTo(f3, centerY);
        float f4 = f3 - (0.27f * width);
        float f5 = (0.54f * width) / 2.0f;
        this.a.moveTo(f4, centerY - f5);
        this.a.lineTo(f3, centerY);
        this.a.lineTo(f4, f5 + centerY);
        canvas.save();
        Paint paint = this.b;
        paint.setStrokeWidth(gl.M(2.0f));
        canvas.translate(0.0f, (-width) * 0.1f * d);
        canvas.rotate(d * 90.0f, centerX, centerY);
        canvas.drawPath(this.a, paint);
        canvas.restore();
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
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
