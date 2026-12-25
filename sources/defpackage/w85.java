package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Intro;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.voip.GroupCallMessage;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.web.HttpGetFileTask;
public final class w85 implements Runnable {
    public final byte a;
    public final Object b;

    public w85(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a() {
        me5 me5Var = (me5) this.b;
        synchronized (me5Var) {
            if (me5Var.a) {
                return;
            }
            me5Var.a = true;
            Runnable runnable = me5Var.b;
            if (runnable != null) {
                runnable.run();
                me5Var.b = null;
            }
        }
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                ((y85) this.b).invalidateSelf();
                return;
            case 1:
                a95 a95Var = (a95) this.b;
                pib pibVar = a95Var.e;
                if (pibVar != null) {
                    pibVar.d();
                    a95Var.invalidateSelf();
                    return;
                }
                return;
            case 2:
                ((sb5) this.b).k();
                return;
            case 3:
                ke5 ke5Var = (ke5) this.b;
                synchronized (ke5Var) {
                    if (!ke5Var.a) {
                        ke5Var.a = true;
                        Runnable runnable = ke5Var.b;
                        if (runnable != null) {
                            runnable.run();
                            ke5Var.b = null;
                        }
                        return;
                    }
                    return;
                }
            case 4:
                ((ue5) this.b).close();
                return;
            case 5:
                a();
                return;
            case 6:
                le5 le5Var = (le5) this.b;
                le5Var.c = true;
                le5Var.a();
                return;
            case 7:
                qf5 qf5Var = (qf5) this.b;
                qf5Var.c("AUTH_CANCELED");
                qf5Var.e();
                if (kbf.b == qf5Var) {
                    kbf.b = null;
                    return;
                }
                return;
            case 8:
                ((jy7) this.b).dismiss();
                return;
            case 9:
                th5 th5Var = (th5) this.b;
                th5Var.b.j3.O(true);
                th5Var.g0(true);
                return;
            case 10:
                ci5 ci5Var = (ci5) this.b;
                ci5Var.p = false;
                if (ci5Var.e != 0) {
                    ci5Var.n();
                    if (ci5Var.q) {
                        ci5Var.q = false;
                        ci5Var.c();
                        return;
                    }
                    if (ci5Var.e == 3) {
                        ci5Var.e();
                    } else {
                        ci5Var.d();
                    }
                    ci5Var.a.invalidate();
                    ci5Var.b.t();
                    return;
                }
                return;
            case 11:
                fl5 fl5Var = (fl5) this.b;
                ul5 ul5Var = fl5Var.f;
                rj5 rj5Var = ul5Var.k1;
                tz5 tz5Var = fl5Var.d;
                if (tz5Var != null) {
                    rj5Var.O0 = tz5Var;
                    rj5Var.u1 = null;
                    rj5Var.v1 = null;
                    fl5Var.d = null;
                }
                TLRPC.Chat O0 = cq7.w1(ul5Var.m1.a).O0(Long.valueOf(-fl5Var.e));
                tz5 a = tz5.a(0, O0);
                tz5 a2 = tz5.a(1, O0);
                if (tz5.e(fl5Var.b) == null) {
                    a2 = tz5.e(fl5Var.c);
                }
                rj5Var.setCreateThumbFromParent(false);
                rj5Var.H(null, a, a2, true);
                fl5Var.c = null;
                fl5Var.b = null;
                cn.Z3(ul5Var.I1);
                fl5Var.a(1.0f);
                return;
            case 12:
                wb wbVar = ((il5) this.b).g;
                if (wbVar != null) {
                    wbVar.invalidate();
                    return;
                }
                return;
            case 13:
                ((wl5) this.b).invalidate();
                return;
            case 14:
                gm5 gm5Var = (gm5) this.b;
                GroupCallMessage groupCallMessage = gm5Var.L;
                if (groupCallMessage != null) {
                    gm5Var.a.a(groupCallMessage.isSendDelayed(), true);
                    gm5Var.b.a(gm5Var.L.isSendError(), true);
                    return;
                }
                return;
            case 15:
                ((um5) this.b).requestLayout();
                return;
            case 16:
                ((bn5) this.b).h(true);
                return;
            case 17:
                kn5 kn5Var = (kn5) this.b;
                int i = kn5.c0;
                ln5 ln5Var = kn5Var.b0;
                in5 in5Var = ln5Var.b;
                if (in5Var != null) {
                    if (in5Var.a.contains(kn5Var) || ln5Var.b.c.contains(kn5Var)) {
                        ln5Var.b.i(false);
                        return;
                    }
                    return;
                }
                return;
            case 18:
                vn5 vn5Var = (vn5) this.b;
                vn5Var.T0 = null;
                vn5Var.setVisibleParticipant(true);
                return;
            case 19:
                fp5 fp5Var = (fp5) this.b;
                fp5Var.x = null;
                fp5Var.y = null;
                fp5Var.H = null;
                fp5Var.I = null;
                fp5Var.K = null;
                fp5Var.J = null;
                fp5Var.L = 0.0d;
                fp5Var.l0(false, true);
                fp5Var.d.m(null, null, fp5Var.r, null);
                fp5Var.f.setAnimation(fp5Var.T);
                fp5Var.T.I(0);
                return;
            case 20:
                yw2.v(null, 2131749020, b61.b0(((pp5) this.b).c), 2131624000, 36);
                return;
            case 21:
                lp3 lp3Var = ((jea) ((lr5) this.b)).i0;
                if (!lp3Var.A0.canScrollVertically(-1)) {
                    lp3Var.z0.g1(0, 0);
                    return;
                }
                return;
            case 22:
                ((ps5) this.b).b.a();
                return;
            case 23:
                bp0 bp0Var = (bp0) this.b;
                Utilities.g.b(new on4(bp0Var, new ArrayList(((vs5) bp0Var.c).f), ((vs5) bp0Var.c).r, (byte) 24));
                return;
            case 24:
                ((jo4) this.b).O0();
                return;
            case 25:
                HttpGetFileTask.b((HttpGetFileTask) this.b);
                return;
            case 26:
                ((ia3) this.b).requestLayout();
                return;
            case 27:
                ((sz5) ((vl) this.b).b).e(null);
                return;
            case 28:
                m16 m16Var = (m16) this.b;
                yi9 yi9Var = m16Var.o1;
                if (m16Var.q1) {
                    yi9Var.getAnimatedDrawable().G(0);
                    yi9Var.setAnimation(m16Var.r1);
                    yi9Var.d();
                    return;
                }
                return;
            default:
                t46 t46Var = (t46) this.b;
                s46 s46Var = t46Var.M;
                int i2 = d7c.X5;
                int v0 = d7c.v0(null, i2, false);
                int i3 = s46.H;
                s46Var.a(2131231545, 17, v0, true);
                t46Var.M.c();
                s46 s46Var2 = t46Var.M;
                s46Var2.b(s46Var2.w, 23, true);
                t46Var.M.d();
                Intro.a(d7c.v0(null, i2, false));
                return;
        }
    }
}
