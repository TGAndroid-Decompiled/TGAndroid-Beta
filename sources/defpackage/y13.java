package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
public final class y13 extends Drawable {
    public final byte a = 0;
    public final TextPaint b;
    public String c;
    public final RectF d;
    public float e;
    public final Paint f;
    public final Object g;

    public y13(r7a r7aVar) {
        this.g = r7aVar;
        TextPaint textPaint = new TextPaint(1);
        this.b = textPaint;
        this.f = new Paint(1);
        String M0 = on6.M0(2131742992, null);
        this.c = M0;
        this.d = new RectF();
        textPaint.setTextSize(cm.M(11.0f));
        textPaint.setTypeface(cm.o());
        textPaint.setColor(-1);
        this.e = textPaint.measureText(M0);
    }

    @Override
    public final void draw(Canvas canvas) {
        byte b = this.a;
        TextPaint textPaint = this.b;
        Object obj = this.g;
        Paint paint = this.f;
        RectF rectF = this.d;
        switch (b) {
            case 0:
                Rect bounds = getBounds();
                rectF.set(bounds.left, bounds.top, bounds.right, bounds.bottom);
                canvas.drawRoundRect(rectF, cm.M(12.0f), cm.M(12.0f), (TextPaint) paint);
                Drawable drawable = (Drawable) obj;
                drawable.setBounds(cm.M(2.0f) + bounds.left, cm.M(1.0f) + bounds.top, drawable.getIntrinsicWidth() + cm.M(2.0f) + bounds.left, drawable.getIntrinsicHeight() + cm.M(1.0f) + getBounds().top);
                drawable.draw(canvas);
                String str = this.c;
                if (str != null) {
                    canvas.drawText(str, cm.M(16.5f) + bounds.left, cm.M(13.0f) + bounds.top, textPaint);
                    return;
                }
                return;
            default:
                Rect bounds2 = getBounds();
                int i = bounds2.left;
                int M = cm.M(6.0f) + bounds2.left;
                float f = this.e;
                rectF.set(cm.M(6.0f) + i, bounds2.top, le9.w(16.0f, (int) Math.ceil(f), M), bounds2.bottom);
                r7a r7aVar = (r7a) obj;
                paint.setColor(lq2.f(r7aVar.A0, -12761513, -1163700));
                canvas.drawRoundRect(rectF, cm.M(9.0f), cm.M(9.0f), paint);
                Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
                canvas.drawText(this.c, rectF.centerX() - (f / 2.0f), xv2.B(fontMetrics.ascent, fontMetrics.descent, 2.0f, rectF.centerY()), textPaint);
                if (r7aVar.z0) {
                    paint.setColor(-1163700);
                    canvas.drawCircle(rectF.right + cm.M(10.0f), rectF.centerY(), cm.M(4.0f), paint);
                    return;
                }
                return;
        }
    }

    @Override
    public final int getIntrinsicHeight() {
        switch (this.a) {
            case 0:
                return cm.M(18.0f);
            default:
                return cm.M(18.0f);
        }
    }

    @Override
    public final int getIntrinsicWidth() {
        int i;
        switch (this.a) {
            case 0:
                return (int) (cm.M(23.0f) + this.e);
            default:
                int w = le9.w(16.0f, (int) Math.ceil(this.e), cm.M(6.0f));
                if (((r7a) this.g).z0) {
                    i = cm.M(14.0f);
                } else {
                    i = 0;
                }
                return w + i;
        }
    }

    @Override
    public final int getOpacity() {
        switch (this.a) {
            case 0:
                return -1;
            default:
                return -3;
        }
    }

    @Override
    public final void setAlpha(int i) {
        byte b = this.a;
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
        byte b = this.a;
    }

    private final void a(int i) {
    }

    private final void b(int i) {
    }

    private final void c(ColorFilter colorFilter) {
    }

    private final void d(ColorFilter colorFilter) {
    }

    public y13(Context context) {
        TextPaint textPaint = new TextPaint(1);
        this.b = textPaint;
        TextPaint textPaint2 = new TextPaint(1);
        this.f = textPaint2;
        this.d = new RectF();
        textPaint.setColor(-1);
        textPaint.setTypeface(cm.o());
        textPaint.setTextSize(cm.M(12.0f));
        textPaint2.setColor(-6915073);
        this.g = context.getDrawable(2131231940);
    }
}
