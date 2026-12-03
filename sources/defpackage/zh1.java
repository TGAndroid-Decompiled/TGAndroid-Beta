package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stories;
public final class zh1 {
    public final ah7 a;
    public final ConnectionsManager b;

    public zh1(int i) {
        this.a = ah7.s1(i);
        this.b = ConnectionsManager.getInstance(i);
    }

    public final void a(long j, qic qicVar) {
        TL_stories.TL_premium_getBoostsStatus tL_premium_getBoostsStatus = new TL_stories.TL_premium_getBoostsStatus();
        tL_premium_getBoostsStatus.peer = this.a.j1(j);
        this.b.sendRequest(tL_premium_getBoostsStatus, new wh1(qicVar, (byte) 0));
    }

    public final void b(long j, TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus, qic qicVar) {
        yh1 yh1Var = new yh1();
        ah7 ah7Var = this.a;
        ah7Var.y1(j);
        yh1Var.j = j;
        yh1Var.k = ah7Var.M0(Long.valueOf(-j));
        tt ttVar = new tt(yh1Var, tL_premium_boostsStatus, qicVar, (byte) 6);
        y0 y0Var = new y0(yh1Var, qicVar, (byte) 13);
        ConnectionsManager.getInstance(ygc.t0).sendRequest(new TL_stories.TL_premium_getMyBoosts(), new do0((qic) y0Var, ah7.s1(ygc.t0), (qic) ttVar, (byte) 1));
    }
}
