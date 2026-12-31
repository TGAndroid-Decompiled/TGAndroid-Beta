package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.tgnet.TLRPC;
public final class x67 extends pn {
    public final y67 a;

    public x67(y67 y67Var, TLRPC.Document document, Paint.FontMetricsInt fontMetricsInt) {
        super(document, fontMetricsInt);
        this.a = y67Var;
    }

    @Override
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        y67 y67Var = this.a;
        int i6 = y67Var.H;
        int i7 = i5 + i3;
        int i8 = this.measuredSize;
        y67Var.c.set((int) f, qp8.h(i7, i8, 2, i6), (int) (f + i8), ((i7 + i8) / 2) + i6);
    }
}
