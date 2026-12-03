package defpackage;

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
public final class xq1 extends ob2 {
    public final cw1 N;

    public xq1(cw1 cw1Var, Activity activity, int i, TLRPC.Document document, stb stbVar) {
        super(activity, i, document, stbVar);
        this.N = cw1Var;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        float y = getY();
        cw1 cw1Var = this.N;
        float y2 = cw1Var.g1.getY() + y;
        this.K = cw1Var.m1.getBackgroundSizeY();
        this.J = y2;
    }
}
