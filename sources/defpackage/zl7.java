package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
public final class zl7 extends Drawable {
    public final Drawable a;
    public final Paint b;
    public final Paint c;
    public final mn d;
    public boolean e;

    public zl7(Context context) {
        Paint paint = new Paint(1);
        this.b = paint;
        Paint paint2 = new Paint(1);
        this.c = paint2;
        this.d = new mn(new c97(this, (byte) 7), 200L, r53.g, 0);
        this.a = b10.e(context, 2131231174);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setStrokeWidth(hm.N(1.566f));
        paint.setColor(-1);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        Paint.Join join = Paint.Join.ROUND;
        paint.setStrokeJoin(join);
        paint2.setStyle(style);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        paint2.setStrokeWidth(hm.N(4.5f));
        paint2.setColor(-65536);
        paint2.setStrokeCap(cap);
        paint2.setStrokeJoin(join);
    }

    @Override
    public final void draw(Canvas canvas) {
        Rect bounds = getBounds();
        canvas.saveLayerAlpha(bounds.left, bounds.top, bounds.right, bounds.bottom, 255, 31);
        Drawable drawable = this.a;
        drawable.setBounds(bounds);
        drawable.draw(canvas);
        float d = this.d.d(this.e);
        if (d > 0.0f) {
            float N = hm.N(0.783f);
            float centerX = (bounds.centerX() - hm.L(9.0f)) + N;
            float centerY = (bounds.centerY() - hm.L(9.0f)) + N;
            float L = (hm.L(9.0f) + bounds.centerX()) - N;
            float L2 = (hm.L(9.0f) + bounds.centerY()) - N;
            if (this.e) {
                centerX = hm.R1(L, centerX, d);
                centerY = hm.R1(L2, centerY, d);
            } else {
                L = hm.R1(centerX, L, d);
                L2 = hm.R1(centerY, L2, d);
            }
            float f = L2;
            float f2 = centerX;
            float f3 = centerY;
            float f4 = L;
            canvas.drawLine(f2, f3, f4, f, this.c);
            Paint paint = this.b;
            paint.setAlpha((int) (Math.min(1.0f, d * 10.0f) * 255.0f));
            canvas.drawLine(f2, f3, f4, f, paint);
        }
        canvas.restore();
    }

    @Override
    public final int getIntrinsicHeight() {
        return hm.L(24.0f);
    }

    @Override
    public final int getIntrinsicWidth() {
        return hm.L(24.0f);
    }

    @Override
    public final int getOpacity() {
        return -2;
    }

    @Override
    public final void setAlpha(int i) {
        this.a.setAlpha(i);
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
