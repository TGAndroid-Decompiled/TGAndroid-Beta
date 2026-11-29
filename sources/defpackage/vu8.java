package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
public final class vu8 extends Drawable {
    public final io a;
    public final Paint b;
    public int c;
    public float d;
    public float e;
    public final kk1 f;
    public dm1 g;

    public vu8(String str) {
        Paint paint = new Paint(1);
        this.b = paint;
        this.d = 1.0f;
        this.e = 1.0f;
        this.f = new kk1(this);
        io ioVar = new io(false, false, false);
        this.a = ioVar;
        ioVar.setCallback(new ko(this, (byte) 7));
        ioVar.t(str, true, true);
        ioVar.w(hm.L(11.0f));
        ioVar.b = 17;
        paint.setColor(520093696);
    }

    public final void a(int i) {
        Paint paint = this.b;
        if (paint.getColor() != i) {
            paint.setColor(i);
            invalidateSelf();
        }
    }

    @Override
    public final void draw(Canvas canvas) {
        float f = this.d * this.e;
        if (f <= 0.0f) {
            return;
        }
        RectF rectF = hm.P;
        rectF.set(getBounds());
        canvas.save();
        float a = this.f.a(0.1f);
        canvas.scale(a, a, rectF.centerX(), rectF.centerY());
        Paint paint = this.b;
        int alpha = paint.getAlpha();
        paint.setAlpha((int) (alpha * f));
        canvas.drawRoundRect(rectF, hm.L(20.0f), hm.L(20.0f), paint);
        paint.setAlpha(alpha);
        int i = this.c;
        io ioVar = this.a;
        ioVar.u(i);
        ioVar.C = (int) (f * 255.0f);
        ioVar.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        ioVar.draw(canvas);
        canvas.restore();
    }

    @Override
    public final int getAlpha() {
        return (int) (this.d * 255.0f);
    }

    @Override
    public final int getIntrinsicHeight() {
        return hm.L(17.33f);
    }

    @Override
    public final int getIntrinsicWidth() {
        return (int) (this.a.d + hm.L(11.0f));
    }

    @Override
    public final int getOpacity() {
        return -2;
    }

    @Override
    public final void setAlpha(int i) {
        this.d = i / 255.0f;
        invalidateSelf();
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
