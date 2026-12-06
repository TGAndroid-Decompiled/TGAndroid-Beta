package defpackage;

import android.content.Context;
import android.graphics.PointF;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;
public final class y26 extends mbb {
    public final i36 A0;

    public y26(i36 i36Var, Context context, PointF pointF, float f, float f2, fua fuaVar, TLRPC.Document document, Object obj) {
        super(context, pointF, f, f2, fuaVar, document, obj);
        this.A0 = i36Var;
    }

    @Override
    public final void q(d99 d99Var) {
        PhotoViewer photoViewer = ((zi8) this.A0).T1;
        inc incVar = photoViewer.G2;
        if (incVar == null) {
            return;
        }
        long S = incVar.S();
        long j = photoViewer.s8;
        long j2 = 0;
        if (j > 0) {
            j2 = j / 1000;
        }
        d99Var.Q(S - j2);
    }
}
