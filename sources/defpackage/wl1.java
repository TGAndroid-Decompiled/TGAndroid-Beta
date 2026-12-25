package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stats;
public final class wl1 implements RequestDelegate {
    public final byte a;
    public final nm1 b;

    public wl1(nm1 nm1Var, byte b) {
        this.a = b;
        this.b = nm1Var;
    }

    @Override
    public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        final nm1 nm1Var = this.b;
        switch (b) {
            case 0:
                if (tL_error != null) {
                    cn.g3(new yl1(tL_error, (byte) 0));
                    return;
                } else if (tLObject instanceof TLRPC.Updates) {
                    cn.g3(new sl1(nm1Var, (byte) 3));
                    cq7.w1(nm1Var.r0).e4((TLRPC.Updates) tLObject, false);
                    return;
                } else {
                    return;
                }
            case 1:
                cn.g3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        nm1 nm1Var2 = nm1Var;
                        switch (b2) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_payments_starsRevenueStats) {
                                    TLRPC.TL_payments_starsRevenueStats tL_payments_starsRevenueStats = (TLRPC.TL_payments_starsRevenueStats) tLObject2;
                                    nm1Var2.o1 = mkb.n0(tL_payments_starsRevenueStats.top_hours_graph, uo6.M0(2131748036, null), 0, false);
                                    TL_stats.StatsGraph statsGraph = tL_payments_starsRevenueStats.revenue_graph;
                                    if (statsGraph != null) {
                                        statsGraph.rate = (float) (1.0E7d / tL_payments_starsRevenueStats.usd_rate);
                                    }
                                    nm1Var2.p1 = mkb.n0(statsGraph, uo6.M0(2131748035, null), 2, false);
                                    zjb zjbVar = nm1Var2.o1;
                                    if (zjbVar != null) {
                                        zjbVar.n = true;
                                    }
                                    nm1Var2.j1 = tL_payments_starsRevenueStats.usd_rate;
                                    nm1Var2.M(true, tL_payments_starsRevenueStats.status);
                                    nm1Var2.b1.animate().alpha(0.0f).setDuration(380L).setInterpolator(k93.h).withEndAction(new sl1(nm1Var2, (byte) 5)).start();
                                    nm1Var2.F();
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_payments_starsRevenueStats) {
                                    nm1Var2.E((TLRPC.TL_payments_starsRevenueStats) tLObject2);
                                    return;
                                }
                                return;
                        }
                    }
                });
                return;
            default:
                cn.g3(new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r3;
                        TLObject tLObject2 = tLObject;
                        nm1 nm1Var2 = nm1Var;
                        switch (b2) {
                            case 0:
                                if (tLObject2 instanceof TLRPC.TL_payments_starsRevenueStats) {
                                    TLRPC.TL_payments_starsRevenueStats tL_payments_starsRevenueStats = (TLRPC.TL_payments_starsRevenueStats) tLObject2;
                                    nm1Var2.o1 = mkb.n0(tL_payments_starsRevenueStats.top_hours_graph, uo6.M0(2131748036, null), 0, false);
                                    TL_stats.StatsGraph statsGraph = tL_payments_starsRevenueStats.revenue_graph;
                                    if (statsGraph != null) {
                                        statsGraph.rate = (float) (1.0E7d / tL_payments_starsRevenueStats.usd_rate);
                                    }
                                    nm1Var2.p1 = mkb.n0(statsGraph, uo6.M0(2131748035, null), 2, false);
                                    zjb zjbVar = nm1Var2.o1;
                                    if (zjbVar != null) {
                                        zjbVar.n = true;
                                    }
                                    nm1Var2.j1 = tL_payments_starsRevenueStats.usd_rate;
                                    nm1Var2.M(true, tL_payments_starsRevenueStats.status);
                                    nm1Var2.b1.animate().alpha(0.0f).setDuration(380L).setInterpolator(k93.h).withEndAction(new sl1(nm1Var2, (byte) 5)).start();
                                    nm1Var2.F();
                                    return;
                                }
                                return;
                            default:
                                if (tLObject2 instanceof TLRPC.TL_payments_starsRevenueStats) {
                                    nm1Var2.E((TLRPC.TL_payments_starsRevenueStats) tLObject2);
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
