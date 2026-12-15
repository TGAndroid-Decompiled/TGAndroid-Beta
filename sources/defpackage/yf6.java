package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.style.ReplacementSpan;
public final class yf6 extends ReplacementSpan {
    public final byte a;
    public final Object b;
    public final Paint c;
    public final vub d;

    public yf6(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new RectF();
                this.c = new Paint(1);
                this.d = new vub(ii6.M0(2131748543, null), 9.0f, bm.o());
                return;
            default:
                this.b = new RectF();
                this.c = new Paint(1);
                this.d = new vub(ii6.M0(2131748543, null), 8.0f, bm.o());
                return;
        }
    }

    @Override
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        byte b = this.a;
        vub vubVar = this.d;
        Object obj = this.b;
        Paint paint2 = this.c;
        switch (b) {
            case 0:
                float M = ((i3 + i5) / 2.0f) + bm.M(0.0f);
                RectF rectF = (RectF) obj;
                rectF.set(f, M - bm.M(6.0f), vubVar.j() + f + bm.M(8.0f), bm.M(6.0f) + M);
                paint2.setColor(-572850);
                canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, paint2);
                this.d.c(bm.M(4.0f) + f, M, 1.0f, -1, canvas);
                return;
            case 1:
                float M2 = ((i3 + i5) / 2.0f) + bm.M(1.33f);
                RectF rectF2 = (RectF) obj;
                rectF2.set(f, M2 - bm.M(7.0f), vubVar.j() + f + bm.M(12.0f), bm.M(7.0f) + M2);
                paint2.setColor(-572850);
                canvas.drawRoundRect(rectF2, rectF2.height() / 2.0f, rectF2.height() / 2.0f, paint2);
                this.d.c(bm.M(6.0f) + f, M2, 1.0f, -1, canvas);
                return;
            default:
                float M3 = ((i3 + i5) / 2.0f) + bm.M(1.0f);
                paint2.setColor(eyb.u0(eyb.xi, (ayb) obj));
                RectF rectF3 = bm.P;
                rectF3.set(f, M3 - bm.M(9.0f), bm.M(16.0f) + f + vubVar.c, bm.M(9.0f) + M3);
                canvas.drawRoundRect(rectF3, bm.M(9.0f), bm.M(9.0f), paint2);
                this.d.c(f + bm.M(8.0f), M3, 1.0f, -1, canvas);
                return;
        }
    }

    @Override
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        switch (this.a) {
            case 0:
                return (int) (this.d.j() + bm.M(8.0f));
            case 1:
                return (int) (this.d.j() + bm.M(12.0f));
            default:
                return (int) (bm.M(16.0f) + this.d.c);
        }
    }

    public yf6(ayb aybVar) {
        this.a = (byte) 2;
        this.b = aybVar;
        this.d = new vub(ii6.M0(2131744797, null), 12.0f, bm.o());
        this.c = new Paint(1);
    }
}
