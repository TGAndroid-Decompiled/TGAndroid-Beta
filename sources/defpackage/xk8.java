package defpackage;

import android.app.Activity;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stats;
public final class xk8 extends nz0 {
    public ncc S1;
    public final c4b T1;
    public boolean U1;
    public int V1;

    public xk8(Activity activity, wqb wqbVar, TL_stats.TL_statsPollStats tL_statsPollStats) {
        super(activity, null, true, false, 2, wqbVar);
        t0(brb.v0(brb.a7, wqbVar));
        this.x = true;
        this.n = false;
        this.F1 = false;
        this.E1 = hm.L(12.0f);
        this.T1 = q4b.g0(tL_statsPollStats.votes_graph, nd6.M0(2131746814, null), 2, false);
        u99 u99Var = this.n1;
        int i = this.u0;
        u99Var.setPadding(i, 0, i, hm.n);
        this.n1.setClipToPadding(false);
        this.n1.setSections(true);
        r6 u = this.o1.u();
        u.a(-1, 2131231273);
        u.setTranslationX(-hm.L(5.0f));
        this.S1.O(false);
    }

    public static int Z0(int i, long j, int i2, y0 y0Var) {
        TL_stats.TL_statsGetPollStats tL_statsGetPollStats = new TL_stats.TL_statsGetPollStats();
        tL_statsGetPollStats.peer = ye7.t1(i).k1(j);
        tL_statsGetPollStats.msg_id = i2;
        return ConnectionsManager.getInstance(i).sendRequestTyped(tL_statsGetPollStats, new lc((byte) 0), new iv4(y0Var, (byte) 29));
    }

    @Override
    public final t99 H0(u99 u99Var) {
        ncc nccVar = new ncc(u99Var, getContext(), this.a, 0, true, new iv4(this, (byte) 28), this.J0);
        this.S1 = nccVar;
        nccVar.r = false;
        return nccVar;
    }

    @Override
    public final CharSequence K0() {
        return nd6.M0(2131746815, null);
    }

    @Override
    public final void q0() {
        super.q0();
        try {
            int v0 = brb.v0(brb.a7, this.J0);
            if (this.U1 && v0 == this.V1) {
                return;
            }
            this.U1 = true;
            this.V1 = v0;
            t0(v0);
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }
}
