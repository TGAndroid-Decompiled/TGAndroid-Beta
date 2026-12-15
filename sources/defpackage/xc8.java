package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.style.ReplacementSpan;
public final class xc8 extends ReplacementSpan {
    public final byte a;
    public int b;
    public final Object c;

    public xc8(int i) {
        this.a = (byte) 1;
        Paint paint = new Paint(1);
        this.c = paint;
        this.b = i;
        paint.setColor(gyb.p1(0.3f, gyb.v0(null, gyb.Yd, false)));
    }

    public final void a(int i) {
        uc8 uc8Var = (uc8) this.c;
        if (uc8Var != null) {
            uc8Var.a = i / 2.0f;
            uc8Var.d();
            this.b = i;
        }
    }

    @Override
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                uc8 uc8Var = (uc8) obj;
                if (uc8Var != null) {
                    int i6 = (i3 + i5) / 2;
                    int i7 = this.b;
                    uc8Var.setBounds((int) (bm.M(3.0f) + f), i6 - this.b, (int) (f + bm.M(5.0f) + i7), i6 + i7);
                    uc8Var.draw(canvas);
                    return;
                }
                return;
            default:
                float M = ((i3 + i5) / 2.0f) + bm.M(1.33f);
                RectF rectF = bm.P;
                float M2 = bm.M(6.66f) / 2.0f;
                rectF.set(f, M - M2, this.b + f, M + M2);
                Paint paint2 = (Paint) obj;
                paint2.setColor(gyb.p1(0.3f, gyb.v0(null, gyb.Yd, false)));
                canvas.drawRoundRect(rectF, M2, M2, paint2);
                return;
        }
    }

    @Override
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        switch (this.a) {
            case 0:
                return bm.M(3.0f) + bm.M(3.0f) + this.b;
            default:
                return this.b;
        }
    }

    public xc8(boolean z, int i, int i2) {
        this.a = (byte) 0;
        this.b = bm.M(21.0f);
        this.c = z ? uc8.c(i, i2) : uc8.a(i, i2);
    }
}
