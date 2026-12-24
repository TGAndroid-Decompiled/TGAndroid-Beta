package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.tgnet.TLRPC;
public final class zg7 extends co {
    public final bh7 a;

    public zg7(bh7 bh7Var, TLRPC.Document document, Paint.FontMetricsInt fontMetricsInt) {
        super(document, fontMetricsInt);
        this.a = bh7Var;
    }

    @Override
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        bh7 bh7Var = this.a;
        int i6 = bh7Var.H;
        int i7 = i5 + i3;
        int i8 = this.measuredSize;
        bh7Var.c.set((int) f, j19.h(i7, i8, 2, i6), (int) (f + i8), ((i7 + i8) / 2) + i6);
    }
}
