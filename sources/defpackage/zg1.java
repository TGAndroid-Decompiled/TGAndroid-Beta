package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stories;
public final class zg1 {
    public final ce7 a;
    public final ConnectionsManager b;

    public zg1(int i) {
        this.a = ce7.s1(i);
        this.b = ConnectionsManager.getInstance(i);
    }

    public final void a(long j, gfc gfcVar) {
        TL_stories.TL_premium_getBoostsStatus tL_premium_getBoostsStatus = new TL_stories.TL_premium_getBoostsStatus();
        tL_premium_getBoostsStatus.peer = this.a.j1(j);
        this.b.sendRequest(tL_premium_getBoostsStatus, new wg1(gfcVar, (byte) 0));
    }

    public final void b(long j, TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus, gfc gfcVar) {
        yg1 yg1Var = new yg1();
        ce7 ce7Var = this.a;
        ce7Var.y1(j);
        yg1Var.j = j;
        yg1Var.k = ce7Var.M0(Long.valueOf(-j));
        ft ftVar = new ft(yg1Var, tL_premium_boostsStatus, gfcVar, (byte) 6);
        y0 y0Var = new y0(yg1Var, gfcVar, (byte) 13);
        ConnectionsManager.getInstance(pdc.t0).sendRequest(new TL_stories.TL_premium_getMyBoosts(), new fn0((gfc) y0Var, ce7.s1(pdc.t0), (gfc) ftVar, (byte) 1));
    }
}
