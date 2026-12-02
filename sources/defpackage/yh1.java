package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stories;
public final class yh1 {
    public final zg7 a;
    public final ConnectionsManager b;

    public yh1(int i) {
        this.a = zg7.s1(i);
        this.b = ConnectionsManager.getInstance(i);
    }

    public final void a(long j, qic qicVar) {
        TL_stories.TL_premium_getBoostsStatus tL_premium_getBoostsStatus = new TL_stories.TL_premium_getBoostsStatus();
        tL_premium_getBoostsStatus.peer = this.a.j1(j);
        this.b.sendRequest(tL_premium_getBoostsStatus, new vh1(qicVar, (byte) 0));
    }

    public final void b(long j, TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus, qic qicVar) {
        xh1 xh1Var = new xh1();
        zg7 zg7Var = this.a;
        zg7Var.y1(j);
        xh1Var.j = j;
        xh1Var.k = zg7Var.M0(Long.valueOf(-j));
        st stVar = new st(xh1Var, tL_premium_boostsStatus, qicVar, (byte) 6);
        y0 y0Var = new y0(xh1Var, qicVar, (byte) 13);
        ConnectionsManager.getInstance(ygc.t0).sendRequest(new TL_stories.TL_premium_getMyBoosts(), new co0((qic) y0Var, zg7.s1(ygc.t0), (qic) stVar, (byte) 1));
    }
}
