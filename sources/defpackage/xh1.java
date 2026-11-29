package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stories;
public final class xh1 {
    public final ye7 a;
    public final ConnectionsManager b;

    public xh1(int i) {
        this.a = ye7.t1(i);
        this.b = ConnectionsManager.getInstance(i);
    }

    public final void a(long j, rfc rfcVar) {
        TL_stories.TL_premium_getBoostsStatus tL_premium_getBoostsStatus = new TL_stories.TL_premium_getBoostsStatus();
        tL_premium_getBoostsStatus.peer = this.a.k1(j);
        this.b.sendRequest(tL_premium_getBoostsStatus, new uh1(rfcVar, (byte) 0));
    }

    public final void b(long j, TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus, rfc rfcVar) {
        wh1 wh1Var = new wh1();
        ye7 ye7Var = this.a;
        ye7Var.z1(j);
        wh1Var.j = j;
        wh1Var.k = ye7Var.N0(Long.valueOf(-j));
        gu guVar = new gu(wh1Var, tL_premium_boostsStatus, rfcVar, (byte) 6);
        y0 y0Var = new y0(wh1Var, rfcVar, (byte) 14);
        ConnectionsManager.getInstance(aec.t0).sendRequest(new TL_stories.TL_premium_getMyBoosts(), new fo0((rfc) y0Var, ye7.t1(aec.t0), (rfc) guVar, (byte) 1));
    }
}
