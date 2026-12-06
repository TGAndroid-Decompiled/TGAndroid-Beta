package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stats;
public final class yj1 implements RequestDelegate {
    public final byte a;
    public final pk1 b;

    public yj1(pk1 pk1Var, byte b) {
        this.a = b;
        this.b = pk1Var;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final pk1 pk1Var = this.b;
        switch (b) {
            case 0:
                if (tL_error != null) {
                    ul.e3(new ak1(tL_error, (byte) 0));
                    return;
                } else if (tLObject instanceof TLRPC.Updates) {
                    ul.e3(new uj1(pk1Var, (byte) 3));
                    qh7.s1(pk1Var.o0).Z3((TLRPC.Updates) tLObject, false);
                    return;
                } else {
                    return;
                }
            case 1:
                ul.e3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        pk1 pk1Var2 = pk1Var;
                        switch (b2) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_payments_starsRevenueStats) {
                                    TLRPC.TL_payments_starsRevenueStats tL_payments_starsRevenueStats = (TLRPC.TL_payments_starsRevenueStats) tLObject2;
                                    pk1Var2.l1 = l9b.g0(tL_payments_starsRevenueStats.top_hours_graph, fg6.M0(2131748146, null), 0, false);
                                    TL_stats.StatsGraph statsGraph = tL_payments_starsRevenueStats.revenue_graph;
                                    if (statsGraph != null) {
                                        statsGraph.rate = (float) (1.0E7d / tL_payments_starsRevenueStats.usd_rate);
                                    }
                                    pk1Var2.m1 = l9b.g0(statsGraph, fg6.M0(2131748145, null), 2, false);
                                    x8b x8bVar = pk1Var2.l1;
                                    if (x8bVar != null) {
                                        x8bVar.n = true;
                                    }
                                    pk1Var2.g1 = tL_payments_starsRevenueStats.usd_rate;
                                    pk1Var2.M(true, tL_payments_starsRevenueStats.status);
                                    pk1Var2.Y0.animate().alpha(0.0f).setDuration(380L).setInterpolator(n63.h).withEndAction(new uj1(pk1Var2, (byte) 5)).start();
                                    pk1Var2.F();
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_payments_starsRevenueStats) {
                                    pk1Var2.E((TLRPC.TL_payments_starsRevenueStats) tLObject2);
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            default:
                ul.e3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        pk1 pk1Var2 = pk1Var;
                        switch (b2) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_payments_starsRevenueStats) {
                                    TLRPC.TL_payments_starsRevenueStats tL_payments_starsRevenueStats = (TLRPC.TL_payments_starsRevenueStats) tLObject2;
                                    pk1Var2.l1 = l9b.g0(tL_payments_starsRevenueStats.top_hours_graph, fg6.M0(2131748146, null), 0, false);
                                    TL_stats.StatsGraph statsGraph = tL_payments_starsRevenueStats.revenue_graph;
                                    if (statsGraph != null) {
                                        statsGraph.rate = (float) (1.0E7d / tL_payments_starsRevenueStats.usd_rate);
                                    }
                                    pk1Var2.m1 = l9b.g0(statsGraph, fg6.M0(2131748145, null), 2, false);
                                    x8b x8bVar = pk1Var2.l1;
                                    if (x8bVar != null) {
                                        x8bVar.n = true;
                                    }
                                    pk1Var2.g1 = tL_payments_starsRevenueStats.usd_rate;
                                    pk1Var2.M(true, tL_payments_starsRevenueStats.status);
                                    pk1Var2.Y0.animate().alpha(0.0f).setDuration(380L).setInterpolator(n63.h).withEndAction(new uj1(pk1Var2, (byte) 5)).start();
                                    pk1Var2.F();
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_payments_starsRevenueStats) {
                                    pk1Var2.E((TLRPC.TL_payments_starsRevenueStats) tLObject2);
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
        }
    }
}
