package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.tl.TL_stats;
public final class x6b extends ne0 {
    public final atb H;
    public final z6b I;

    public x6b(z6b z6bVar, Context context, atb atbVar) {
        super(context);
        this.I = z6bVar;
        this.H = atbVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int M;
        z6b z6bVar = this.I;
        sbb sbbVar = z6bVar.r;
        t6b t6bVar = z6bVar.w;
        if (t6bVar != null && (t6bVar.a instanceof TL_stats.TL_postInteractionCountersStory)) {
            float M2 = gl.M(1.0f);
            sbbVar.F.set(M2, M2, getMeasuredWidth() - M, getMeasuredHeight() - M);
            sbbVar.a = false;
            sbbVar.b = false;
            sbbVar.v = true;
            sbbVar.o = false;
            sbbVar.z = 1;
            sbbVar.J = this.H;
            vbb.h(0L, canvas, this.a, sbbVar);
            return;
        }
        super.onDraw(canvas);
    }
}
