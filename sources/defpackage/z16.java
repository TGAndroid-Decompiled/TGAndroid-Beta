package defpackage;

import android.content.Context;
import android.graphics.PointF;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;
public final class z16 extends p6b {
    public final j26 D0;

    public z16(j26 j26Var, Context context, PointF pointF, float f, float f2, xpa xpaVar, TLRPC.Document document, Object obj) {
        super(context, pointF, f, f2, xpaVar, document, obj);
        this.D0 = j26Var;
    }

    @Override
    public final void q(a79 a79Var) {
        PhotoViewer photoViewer = ((oh8) this.D0).Y1;
        bof bofVar = photoViewer.J2;
        if (bofVar == null) {
            return;
        }
        long S = bofVar.S();
        long j = photoViewer.A8;
        long j2 = 0;
        if (j > 0) {
            j2 = j / 1000;
        }
        a79Var.Q(S - j2);
    }
}
