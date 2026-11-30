package defpackage;

import android.app.Activity;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stats;
public final class xl8 extends oy0 {
    public jdc S1;
    public final c5b T1;
    public boolean U1;
    public int V1;

    public xl8(Activity activity, trb trbVar, TL_stats.TL_statsPollStats tL_statsPollStats) {
        super(activity, null, true, false, 2, trbVar);
        t0(xrb.v0(xrb.a7, trbVar));
        this.x = true;
        this.n = false;
        this.F1 = false;
        this.E1 = hl.M(12.0f);
        this.T1 = q5b.f0(tL_statsPollStats.votes_graph, xd6.M0(2131746838, null), 2, false);
        ra9 ra9Var = this.n1;
        int i = this.u0;
        ra9Var.setPadding(i, 0, i, hl.n);
        this.n1.setClipToPadding(false);
        this.n1.setSections(true);
        r6 t = this.o1.t();
        t.a(-1, 2131231275);
        t.setTranslationX(-hl.M(5.0f));
        this.S1.O(false);
    }

    public static int Z0(int i, long j, int i2, y0 y0Var) {
        TL_stats.TL_statsGetPollStats tL_statsGetPollStats = new TL_stats.TL_statsGetPollStats();
        tL_statsGetPollStats.peer = ef7.s1(i).j1(j);
        tL_statsGetPollStats.msg_id = i2;
        return ConnectionsManager.getInstance(i).sendRequestTyped(tL_statsGetPollStats, new ic((byte) 0), new wl8(y0Var, (byte) 0));
    }

    @Override
    public final qa9 H0(ra9 ra9Var) {
        jdc jdcVar = new jdc(ra9Var, getContext(), this.a, 0, true, new iv4(this, (byte) 29), this.J0);
        this.S1 = jdcVar;
        jdcVar.r = false;
        return jdcVar;
    }

    @Override
    public final CharSequence K0() {
        return xd6.M0(2131746839, null);
    }

    @Override
    public final void q0() {
        super.q0();
        try {
            int v0 = xrb.v0(xrb.a7, this.J0);
            if (this.U1 && v0 == this.V1) {
                return;
            }
            this.U1 = true;
            this.V1 = v0;
            t0(v0);
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }
}
