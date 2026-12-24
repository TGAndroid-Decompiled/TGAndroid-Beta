package defpackage;

import android.app.Activity;
import org.telegram.tgnet.TLRPC;
public final class x2c extends tpa {
    public final z2c Q2;

    public x2c(z2c z2cVar, Activity activity, String str, String str2) {
        super(activity, null, str, false, str2, false, null);
        this.Q2 = z2cVar;
    }

    @Override
    public final void H0(kp6 kp6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (!z) {
            return;
        }
        int m = kp6Var.m();
        k3c k3cVar = this.Q2.a;
        if (m == 1) {
            k3cVar.n0.m(((TLRPC.Dialog) kp6Var.n(0)).id, Integer.valueOf(i), 61);
        } else {
            k3cVar.n0.k(0L, 61, Integer.valueOf(i), Integer.valueOf(kp6Var.m()), null, null);
        }
    }
}
