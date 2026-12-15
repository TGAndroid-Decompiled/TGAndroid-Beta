package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.tl.TL_stats;
public final class wbb extends mf0 {
    public final cyb H;
    public final ybb I;

    public wbb(ybb ybbVar, Context context, cyb cybVar) {
        super(context);
        this.I = ybbVar;
        this.H = cybVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int M;
        ybb ybbVar = this.I;
        rgb rgbVar = ybbVar.r;
        sbb sbbVar = ybbVar.w;
        if (sbbVar != null && (sbbVar.a instanceof TL_stats.TL_postInteractionCountersStory)) {
            float M2 = bm.M(1.0f);
            rgbVar.F.set(M2, M2, getMeasuredWidth() - M, getMeasuredHeight() - M);
            rgbVar.a = false;
            rgbVar.b = false;
            rgbVar.v = true;
            rgbVar.o = false;
            rgbVar.z = 1;
            rgbVar.J = this.H;
            ugb.h(0L, canvas, this.a, rgbVar);
            return;
        }
        super.onDraw(canvas);
    }
}
