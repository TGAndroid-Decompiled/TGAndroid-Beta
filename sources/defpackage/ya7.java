package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.tgnet.TLRPC;
public final class ya7 extends nn {
    public final za7 a;

    public ya7(za7 za7Var, TLRPC.Document document, Paint.FontMetricsInt fontMetricsInt) {
        super(document, fontMetricsInt);
        this.a = za7Var;
    }

    @Override
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        za7 za7Var = this.a;
        int i6 = za7Var.H;
        int i7 = i5 + i3;
        int i8 = this.measuredSize;
        za7Var.c.set((int) f, nu8.h(i7, i8, 2, i6), (int) (f + i8), ((i7 + i8) / 2) + i6);
    }
}
