package defpackage;

import android.content.Context;
import android.graphics.PointF;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;
public final class z46 extends tdb {
    public final j56 A0;

    public z46(j56 j56Var, Context context, PointF pointF, float f, float f2, hwa hwaVar, TLRPC.Document document, Object obj) {
        super(context, pointF, f, f2, hwaVar, document, obj);
        this.A0 = j56Var;
    }

    @Override
    public final void q(db9 db9Var) {
        PhotoViewer photoViewer = ((yk8) this.A0).U1;
        tpc tpcVar = photoViewer.G2;
        if (tpcVar == null) {
            return;
        }
        long S = tpcVar.S();
        long j = photoViewer.t8;
        long j2 = 0;
        if (j > 0) {
            j2 = j / 1000;
        }
        db9Var.Q(S - j2);
    }
}
