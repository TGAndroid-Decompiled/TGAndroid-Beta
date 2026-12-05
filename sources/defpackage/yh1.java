package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stories;
public final class yh1 {
    public final kh7 a;
    public final ConnectionsManager b;

    public yh1(int i) {
        this.a = kh7.s1(i);
        this.b = ConnectionsManager.getInstance(i);
    }

    public final void a(long j, fkc fkcVar) {
        TL_stories.TL_premium_getBoostsStatus tL_premium_getBoostsStatus = new TL_stories.TL_premium_getBoostsStatus();
        tL_premium_getBoostsStatus.peer = this.a.j1(j);
        this.b.sendRequest(tL_premium_getBoostsStatus, new vh1(fkcVar, (byte) 0));
    }

    public final void b(long j, TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus, fkc fkcVar) {
        xh1 xh1Var = new xh1();
        kh7 kh7Var = this.a;
        kh7Var.y1(j);
        xh1Var.j = j;
        xh1Var.k = kh7Var.M0(Long.valueOf(-j));
        tt ttVar = new tt(xh1Var, tL_premium_boostsStatus, fkcVar, (byte) 6);
        y0 y0Var = new y0(xh1Var, fkcVar, (byte) 13);
        ConnectionsManager.getInstance(nic.t0).sendRequest(new TL_stories.TL_premium_getMyBoosts(), new do0((fkc) y0Var, kh7.s1(nic.t0), (fkc) ttVar, (byte) 1));
    }
}
