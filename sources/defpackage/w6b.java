package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.tgnet.tl.TL_stats;
public final class w6b extends ne0 {
    public final ysb H;
    public final y6b I;

    public w6b(y6b y6bVar, Context context, ysb ysbVar) {
        super(context);
        this.I = y6bVar;
        this.H = ysbVar;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        int M;
        y6b y6bVar = this.I;
        qbb qbbVar = y6bVar.r;
        s6b s6bVar = y6bVar.w;
        if (s6bVar != null && (s6bVar.a instanceof TL_stats.TL_postInteractionCountersStory)) {
            float M2 = gl.M(1.0f);
            qbbVar.F.set(M2, M2, getMeasuredWidth() - M, getMeasuredHeight() - M);
            qbbVar.a = false;
            qbbVar.b = false;
            qbbVar.v = true;
            qbbVar.o = false;
            qbbVar.z = 1;
            qbbVar.J = this.H;
            tbb.h(0L, canvas, this.a, qbbVar);
            return;
        }
        super.onDraw(canvas);
    }
}
