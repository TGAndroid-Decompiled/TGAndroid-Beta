package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.TLRPC;
public final class x24 extends de0 {
    public final y24 H;

    public x24(y24 y24Var, Context context) {
        super(context);
        this.H = y24Var;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        y24 y24Var = this.H;
        a34 a34Var = y24Var.d;
        boolean z = y24Var.c;
        if (!z) {
            if (qu6.d0(a34Var.d1).v0[z ? 1 : 0].contains(Long.valueOf(((TLRPC.StickerSetCovered) getTag()).set.id)) && a34Var.t1 != null) {
                canvas.drawCircle(canvas.getWidth() - hl.M(8.0f), hl.M(14.0f), hl.M(3.0f), a34Var.t1);
            }
        }
    }
}
