package defpackage;

import android.content.Context;
import android.graphics.PointF;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;
public final class x46 extends qdb {
    public final h56 A0;

    public x46(h56 h56Var, Context context, PointF pointF, float f, float f2, ewa ewaVar, TLRPC.Document document, Object obj) {
        super(context, pointF, f, f2, ewaVar, document, obj);
        this.A0 = h56Var;
    }

    @Override
    public final void q(ab9 ab9Var) {
        PhotoViewer photoViewer = ((vk8) this.A0).U1;
        mpc mpcVar = photoViewer.G2;
        if (mpcVar == null) {
            return;
        }
        long S = mpcVar.S();
        long j = photoViewer.t8;
        long j2 = 0;
        if (j > 0) {
            j2 = j / 1000;
        }
        ab9Var.Q(S - j2);
    }
}
