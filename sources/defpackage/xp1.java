package defpackage;

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
public final class xp1 extends fa2 {
    public final cv1 N;

    public xp1(cv1 cv1Var, Activity activity, int i, TLRPC.Document document, kqb kqbVar) {
        super(activity, i, document, kqbVar);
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
