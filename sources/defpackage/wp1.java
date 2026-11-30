package defpackage;

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
public final class wp1 extends ga2 {
    public final cv1 N;

    public wp1(cv1 cv1Var, Activity activity, int i, TLRPC.Document document, trb trbVar) {
        super(activity, i, document, trbVar);
        this.N = cv1Var;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        float y = getY();
        cv1 cv1Var = this.N;
        float y2 = cv1Var.g1.getY() + y;
        this.K = cv1Var.m1.getBackgroundSizeY();
        this.J = y2;
    }
}
