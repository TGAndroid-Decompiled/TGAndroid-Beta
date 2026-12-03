package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stories;
public final class yh1 {
    public final yg7 a;
    public final ConnectionsManager b;

    public yh1(int i) {
        this.a = yg7.s1(i);
        this.b = ConnectionsManager.getInstance(i);
    }

    public final void a(long j, pic picVar) {
        TL_stories.TL_premium_getBoostsStatus tL_premium_getBoostsStatus = new TL_stories.TL_premium_getBoostsStatus();
        tL_premium_getBoostsStatus.peer = this.a.j1(j);
        this.b.sendRequest(tL_premium_getBoostsStatus, new vh1(picVar, (byte) 0));
    }

    public final void b(long j, TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus, pic picVar) {
        xh1 xh1Var = new xh1();
        yg7 yg7Var = this.a;
        yg7Var.y1(j);
        xh1Var.j = j;
        xh1Var.k = yg7Var.M0(Long.valueOf(-j));
        st stVar = new st(xh1Var, tL_premium_boostsStatus, picVar, (byte) 6);
        y0 y0Var = new y0(xh1Var, picVar, (byte) 13);
        ConnectionsManager.getInstance(xgc.t0).sendRequest(new TL_stories.TL_premium_getMyBoosts(), new co0((pic) y0Var, yg7.s1(xgc.t0), (pic) stVar, (byte) 1));
    }
}
