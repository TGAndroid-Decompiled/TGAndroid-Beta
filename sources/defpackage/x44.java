package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.TLRPC;
public final class x44 extends lf0 {
    public final y44 H;

    public x44(y44 y44Var, Context context) {
        super(context);
        this.H = y44Var;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        y44 y44Var = this.H;
        a54 a54Var = y44Var.d;
        boolean z = y44Var.c;
        if (!z) {
            if (dy6.d0(a54Var.d1).v0[z ? 1 : 0].contains(Long.valueOf(((TLRPC.StickerSetCovered) getTag()).set.id)) && a54Var.t1 != null) {
                canvas.drawCircle(canvas.getWidth() - bm.M(8.0f), bm.M(14.0f), bm.M(3.0f), a54Var.t1);
            }
        }
    }
}
