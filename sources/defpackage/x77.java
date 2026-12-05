package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.tgnet.TLRPC;
public final class x77 extends pm {
    public final z77 a;

    public x77(z77 z77Var, TLRPC.Document document, Paint.FontMetricsInt fontMetricsInt) {
        super(document, fontMetricsInt);
        this.a = z77Var;
    }

    @Override
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        z77 z77Var = this.a;
        int i6 = z77Var.E;
        int i7 = i5 + i3;
        int i8 = this.measuredSize;
        z77Var.c.set((int) f, xq8.g(i7, i8, 2, i6), (int) (f + i8), ((i7 + i8) / 2) + i6);
    }
}
