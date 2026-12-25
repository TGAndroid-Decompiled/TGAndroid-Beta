package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tlgen.TLMethod_premium_getBoostsStatus;
import org.telegram.tlgen.TLMethod_premium_getMyBoosts;
public final class zj1 {
    public final cq7 a;
    public final ConnectionsManager b;

    public zj1(int i) {
        this.a = cq7.w1(i);
        this.b = ConnectionsManager.getInstance(i);
    }

    public final void a(long j, cxc cxcVar) {
        TLMethod_premium_getBoostsStatus tLMethod_premium_getBoostsStatus = new TLMethod_premium_getBoostsStatus();
        tLMethod_premium_getBoostsStatus.peer = this.a.n1(j);
        this.b.sendRequest(tLMethod_premium_getBoostsStatus, new wj1(cxcVar, (byte) 0));
    }

    public final void b(long j, TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus, cxc cxcVar) {
        yj1 yj1Var = new yj1();
        cq7 cq7Var = this.a;
        cq7Var.C1(j);
        yj1Var.j = j;
        yj1Var.k = cq7Var.O0(Long.valueOf(-j));
        se seVar = new se(yj1Var, tL_premium_boostsStatus, cxcVar, (byte) 7);
        x0 x0Var = new x0(yj1Var, cxcVar, (byte) 15);
        ConnectionsManager.getInstance(yuc.w0).sendRequest(new TLMethod_premium_getMyBoosts(), new dq0((cxc) x0Var, cq7.w1(yuc.w0), (cxc) seVar, (byte) 1));
    }
}
