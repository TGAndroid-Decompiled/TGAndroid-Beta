package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.style.ReplacementSpan;
public final class yi4 extends ReplacementSpan {
    public final iwb a;
    public final Paint b;
    public final int c;
    public final dtb d;

    public yi4(String str, int i, iwb iwbVar) {
        Paint paint = new Paint(1);
        this.b = paint;
        this.a = iwbVar;
        this.c = i;
        this.d = new dtb(str, 9.33f, bm.o());
        paint.setStyle(Paint.Style.FILL);
    }

    @Override
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        int w0 = nwb.w0(this.c, this.a);
        int r1 = nwb.r1(0.15f, w0);
        Paint paint2 = this.b;
        paint2.setColor(r1);
        float f2 = (i5 + i3) / 2.0f;
        RectF rectF = bm.P;
        float M = bm.M(14.66f) / 2.0f;
        rectF.set(f, f2 - M, this.d.j() + f + bm.M(9.33f), M + f2);
        canvas.drawRoundRect(rectF, bm.M(4.0f), bm.M(4.0f), paint2);
        this.d.c(f + bm.M(4.66f), f2, 1.0f, w0, canvas);
    }

    @Override
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        return (int) (this.d.j() + bm.M(9.33f));
    }
}
