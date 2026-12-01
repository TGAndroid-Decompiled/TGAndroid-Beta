package defpackage;

import android.app.Activity;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stats;
public final class zm8 extends zy0 {
    public lec O1;
    public final e6b P1;
    public boolean Q1;
    public int R1;

    public zm8(Activity activity, vsb vsbVar, TL_stats.TL_statsPollStats tL_statsPollStats) {
        super(activity, null, true, false, 2, vsbVar);
        o0(zsb.v0(zsb.a7, vsbVar));
        this.w = true;
        this.h = false;
        this.B1 = false;
        this.A1 = gl.M(12.0f);
        this.P1 = s6b.f0(tL_statsPollStats.votes_graph, ue6.M0(2131746838, null), 2, false);
        qb9 qb9Var = this.j1;
        int i = this.s0;
        qb9Var.setPadding(i, 0, i, gl.n);
        this.j1.setClipToPadding(false);
        this.j1.setSections(true);
        r6 x = this.k1.x();
        x.a(-1, 2131231275);
        x.setTranslationX(-gl.M(5.0f));
        this.O1.O(false);
    }

    public static int T0(int i, long j, int i2, y0 y0Var) {
        TL_stats.TL_statsGetPollStats tL_statsGetPollStats = new TL_stats.TL_statsGetPollStats();
        tL_statsGetPollStats.peer = fg7.s1(i).j1(j);
        tL_statsGetPollStats.msg_id = i2;
        return ConnectionsManager.getInstance(i).sendRequestTyped(tL_statsGetPollStats, new hc((byte) 0), new ym8(y0Var, (byte) 0));
    }

    @Override
    public final pb9 B0(qb9 qb9Var) {
        lec lecVar = new lec(qb9Var, getContext(), this.a, 0, true, new ew4(this, (byte) 29), this.H0);
        this.O1 = lecVar;
        lecVar.r = false;
        return lecVar;
    }

    @Override
    public final CharSequence E0() {
        return ue6.M0(2131746839, null);
    }

    @Override
    public final void l0() {
        super.l0();
        try {
            int v0 = zsb.v0(zsb.a7, this.H0);
            if (this.Q1 && v0 == this.R1) {
                return;
            }
            this.Q1 = true;
            this.R1 = v0;
            o0(v0);
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }
}
