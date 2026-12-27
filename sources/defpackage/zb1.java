package defpackage;

import android.content.Context;
import org.telegram.tgnet.TLRPC;
public final class zb1 extends bxa {
    public final d01 T2;

    public zb1(Context context, String str, String str2, krd krdVar, d01 d01Var) {
        super(context, null, str, false, str2, false, krdVar);
        this.T2 = d01Var;
    }

    @Override
    public final void H0(fv6 fv6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        int m;
        String a0;
        if (!z) {
            return;
        }
        if (fv6Var != null && fv6Var.m() == 1) {
            long j = ((TLRPC.Dialog) fv6Var.n(0)).id;
            if (j != 0 && j != mfe.h(this.a).e()) {
                a0 = qo6.a0(null, null, 2131748826, kq7.w1(this.a).E1(j, true));
            } else {
                a0 = qo6.M0(2131748827, null);
            }
        } else {
            if (fv6Var == null) {
                m = 1;
            } else {
                m = fv6Var.m();
            }
            a0 = qo6.a0(null, null, 2131748829, qo6.G(m, "Chats", new Object[0]));
        }
        q51 Q = new x51(this.T2.H, this.K0).Q(2131624029, 36, an.X2(a0));
        Q.s = false;
        Q.j();
    }
}
