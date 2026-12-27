package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.RectF;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
public final class zi2 implements Runnable {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;

    public zi2(Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
    }

    private final void a() {
        l92 l92Var;
        n92 n92Var = (n92) this.c;
        l92 l92Var2 = (l92) this.d;
        o92 o92Var = n92Var.T;
        if (!o92Var.N.M1 && n92Var.H == this.b && (l92Var = n92Var.J) == l92Var2) {
            o92Var.b0 = l92Var;
            o92Var.e0 = l92Var.a.a;
            o92Var.c0 = false;
            n92Var.K = 0.0f;
            n92Var.invalidate();
            ValueAnimator valueAnimator = o92Var.d0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            o92Var.d0 = ofFloat;
            ofFloat.addUpdateListener(new j92(n92Var, (byte) 1));
            o92Var.d0.setDuration(200L);
            o92Var.d0.start();
            l92 l92Var3 = o92Var.b0;
            RectF e = l92Var3.e(l92Var3.c());
            RectF b = o92Var.b0.b();
            o92Var.V = (((o92Var.S - e.left) / e.width()) + 0.5f) / 2.0f;
            o92Var.U = (o92Var.T - e.top) / e.height();
            o92Var.W = b.width();
            o92Var.a0 = b.height();
            try {
                o92Var.performHapticFeedback(0, 2);
            } catch (Exception unused) {
            }
        }
    }

    private final void b() {
        hk2 hk2Var = (hk2) this.c;
        TLRPC.User user = (TLRPC.User) this.d;
        hk2Var.getMessagesController().e0(hk2Var.Q, user);
        hk2Var.H0(this.b);
        if (hk2Var.n != null && user != null && x51.a(hk2Var)) {
            x51.D(hk2Var, user, hk2Var.n.title).j();
        }
    }

    private final void c() {
        ((me3) this.c).g.c(ake.a((Exception) this.d, this.b));
    }

    private final void d() {
        boolean z;
        boolean z2;
        boolean z3;
        xm3 xm3Var = (xm3) this.c;
        wm3 wm3Var = (wm3) this.d;
        npb npbVar = xm3Var.s;
        ArrayList arrayList = xm3Var.y;
        zp3 zp3Var = xm3Var.i0;
        if (zp3Var != null && zp3Var.getParentActivity() != null) {
            int i = wm3Var.b;
            ArrayList arrayList2 = new ArrayList();
            boolean z4 = false;
            int i2 = 0;
            while (true) {
                if (i2 < arrayList.size()) {
                    long j = ((um3) arrayList.get(i2)).c;
                    if (j != mfe.h(xm3Var.f).n && npbVar.K(j)) {
                        z = false;
                        break;
                    }
                    i2++;
                } else {
                    z = true;
                    break;
                }
            }
            if (wm3Var.J && (!z || arrayList.size() == 1)) {
                arrayList2.add(Long.valueOf(wm3Var.I));
                z3 = false;
                z2 = true;
            } else if (!wm3Var.J && npbVar.K(wm3Var.I)) {
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    long j2 = ((um3) arrayList.get(i3)).c;
                    if (!wm3Var.J && npbVar.K(j2)) {
                        arrayList2.add(Long.valueOf(j2));
                    }
                    if (j2 == wm3Var.I) {
                        i = arrayList2.size() - 1;
                    }
                }
                z2 = false;
                z3 = true;
            } else {
                for (int i4 = 0; i4 < arrayList.size(); i4++) {
                    if (npbVar.J(((um3) arrayList.get(i4)).c)) {
                        arrayList2.add(Long.valueOf(((um3) arrayList.get(i4)).c));
                    } else if (i4 <= i) {
                        i--;
                    }
                }
                z2 = false;
                z3 = false;
            }
            ewb orCreateStoryViewer = zp3Var.getOrCreateStoryViewer();
            orCreateStoryViewer.u(new hv(xm3Var, this.b, (byte) 12));
            Context context = xm3Var.getContext();
            vpb a = vpb.a(xm3Var.h);
            a.e = new n71((byte) 4, xm3Var, z2);
            if (xm3Var.b == 1) {
                z4 = true;
            }
            a.f = z4;
            a.h = z3;
            a.n = z2;
            a.r = true;
            orCreateStoryViewer.K(context, null, arrayList2, i, null, null, a, false);
        }
    }

    private final void e() {
        zp3 zp3Var = (zp3) this.c;
        e60 e60Var = (e60) this.d;
        if (zp3Var.K.bot_admin_rights != null) {
            zp3Var.getMessagesController().k5(-this.b, zp3Var.getMessagesController().b2(Long.valueOf(zp3Var.L)), zp3Var.K.bot_admin_rights, null, false, zp3Var, true, true, null, e60Var, new oq2(e60Var, (byte) 25));
            return;
        }
        e60Var.run();
    }

    private final void f() {
        ((jq4) this.c).j.c(ake.a((Exception) this.d, this.b));
    }

    private final void g() {
        ((e55) this.d).d = null;
        ((h55) this.c).m(this.b);
    }

    private final void h() {
        x85 x85Var = (x85) this.c;
        qhe qheVar = (qhe) this.d;
        e T = LaunchActivity.T();
        if (T == null) {
            return;
        }
        x85Var.dismiss();
        if (qheVar != null) {
            qheVar.a(Boolean.FALSE);
        }
        Bundle bundle = new Bundle();
        bundle.putLong("user_id", this.b);
        bundle.putBoolean("open_gifts", true);
        T.presentFragment(new ProfileActivity(bundle, null));
    }

    private final void i() {
        pl5 pl5Var = (pl5) this.c;
        TLRPC.Updates updates = (TLRPC.Updates) this.d;
        pl5Var.getClass();
        x9c x9cVar = updates.update;
        int i = 0;
        if (x9cVar instanceof edc) {
            TLRPC.Message message = ((edc) x9cVar).message;
            if (message != null && (message.action instanceof TLRPC.TL_messageActionConferenceCall)) {
                i = message.id;
            }
        } else if (x9cVar instanceof scc) {
            i = ((scc) x9cVar).id;
        } else if (updates.updates != null) {
            int i2 = 0;
            while (true) {
                if (i2 >= updates.updates.size()) {
                    break;
                }
                x9c x9cVar2 = updates.updates.get(i2);
                if (x9cVar2 instanceof edc) {
                    TLRPC.Message message2 = ((edc) x9cVar2).message;
                    if (message2 != null && (message2.action instanceof TLRPC.TL_messageActionConferenceCall)) {
                        i = message2.id;
                        break;
                    }
                    i2++;
                } else if (x9cVar2 instanceof scc) {
                    i = ((scc) x9cVar2).id;
                    break;
                } else {
                    i2++;
                }
            }
        }
        wg2 wg2Var = pl5Var.S2;
        if (wg2Var != null && i != 0) {
            HashMap hashMap = wg2Var.k;
            Long valueOf = Long.valueOf(this.b);
            ?? obj = new Object();
            obj.a = i;
            obj.b = true;
            obj.c = System.currentTimeMillis();
            hashMap.put(valueOf, obj);
            pl5Var.z0(true);
        }
    }

    private final void j() {
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        Long l = (Long) this.d;
        e T = LaunchActivity.T();
        if (T != null) {
            rx1 ra = rx1.ra(l.longValue());
            T.presentFragment(ra);
            TLRPC.Chat O0 = kq7.w1(launchActivity.S).O0(Long.valueOf(-l.longValue()));
            if (O0 != null) {
                an.i3(new ud6(ra, this.b, O0, (byte) 0), 250L);
            }
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zi2.run():void");
    }

    public zi2(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }
}
