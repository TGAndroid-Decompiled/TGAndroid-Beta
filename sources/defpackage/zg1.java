package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stories;
public final class zg1 {
    public final ef7 a;
    public final ConnectionsManager b;

    public zg1(int i) {
        this.a = ef7.s1(i);
        this.b = ConnectionsManager.getInstance(i);
    }

    public final void a(long j, ngc ngcVar) {
        TL_stories.TL_premium_getBoostsStatus tL_premium_getBoostsStatus = new TL_stories.TL_premium_getBoostsStatus();
        tL_premium_getBoostsStatus.peer = this.a.j1(j);
        this.b.sendRequest(tL_premium_getBoostsStatus, new wg1(ngcVar, (byte) 0));
    }

    public final void b(long j, TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus, ngc ngcVar) {
        yg1 yg1Var = new yg1();
        ef7 ef7Var = this.a;
        ef7Var.y1(j);
        yg1Var.j = j;
        yg1Var.k = ef7Var.M0(Long.valueOf(-j));
        ft ftVar = new ft(yg1Var, tL_premium_boostsStatus, ngcVar, (byte) 6);
        y0 y0Var = new y0(yg1Var, ngcVar, (byte) 13);
        ConnectionsManager.getInstance(wec.t0).sendRequest(new TL_stories.TL_premium_getMyBoosts(), new fn0((ngc) y0Var, ef7.s1(wec.t0), (ngc) ftVar, (byte) 1));
    }
}
