package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tlgen.TLMethod_messages_sendPaidReaction;
import org.telegram.ui.LaunchActivity;
public final class xfb {
    public final sfb a;
    public final qh7 b;
    public final wx1 c;
    public final u51 d;
    public final o51 e;
    public final yfb f;
    public final boolean g;
    public long h;
    public long k;
    public boolean l;
    public boolean m;
    public beb o;
    public final vfb p;
    public final zfb q;
    public boolean i = false;
    public boolean j = false;
    public Long n = null;

    public xfb(zfb zfbVar, sfb sfbVar, qh7 qh7Var, wx1 wx1Var, boolean z) {
        this.q = zfbVar;
        boolean z2 = false;
        vfb vfbVar = new vfb(this, (byte) 0);
        this.p = vfbVar;
        this.a = sfbVar;
        this.b = qh7Var;
        this.c = wx1Var;
        Context q = zfb.q(wx1Var);
        o51 o51Var = new o51(q, wx1Var.Ma);
        this.e = o51Var;
        o51Var.a.f(2131624238, 32, 32, null);
        o51Var.b.setText(d());
        s51 s51Var = new s51(wx1Var.Ma, q, true, false);
        s51Var.e(uo6.M0(2131744476, null));
        s51Var.b = new vfb(this, (byte) 1);
        ?? n51Var = new n51(q, wx1Var.Ma);
        this.f = n51Var;
        n51Var.b = 5000L;
        int i = d7c.pj;
        ux1 ux1Var = wx1Var.Ma;
        wfa wfaVar = new wfa((byte) 20);
        wfa wfaVar2 = new wfa((byte) 21);
        int P = f8c.P(i, -1, 0, 0.0f, ux1Var);
        wfaVar2.a(P, n51Var);
        z7c w = f8c.w(101, n51Var);
        w.c(i, -1, 0, 0.0f, ux1Var);
        w.n = wfaVar;
        w.o = wfaVar2;
        w.m = false;
        w.g = P;
        s51Var.addView((View) n51Var, eff.d(20, 20.0f, 21, 0.0f, 0.0f, 12.0f, 0.0f));
        s51Var.e.setPadding(cn.M(12.0f), cn.M(8.0f), cn.M(30.0f), cn.M(8.0f));
        o51Var.setButton(s51Var);
        u51 b = b61.b0(wx1Var).b(o51Var, -1);
        this.d = b;
        b.s = false;
        if (z) {
            b.k(true);
            this.m = true;
        }
        b.w = vfbVar;
        this.h = 0L;
        System.currentTimeMillis();
        if (qh7Var.k.reactions != null) {
            int i2 = 0;
            while (true) {
                if (i2 >= qh7Var.k.reactions.results.size()) {
                    break;
                } else if (qh7Var.k.reactions.results.get(i2).reaction instanceof TLRPC.TL_reactionPaid) {
                    z2 = qh7Var.k.reactions.results.get(i2).chosen;
                    break;
                } else {
                    i2++;
                }
            }
        }
        this.g = z2;
    }

    public final void a() {
        zfb zfbVar = this.q;
        int i = zfbVar.a;
        cn.r(this.p);
        this.j = true;
        this.d.b();
        beb bebVar = this.o;
        if (bebVar != null) {
            bebVar.c();
        }
        boolean z = this.g;
        long c = c();
        qh7 qh7Var = this.b;
        qh7Var.f((int) (-this.h), c, z);
        zfbVar.g -= this.h;
        v28.f(i).k(v28.E3, new Object[0]);
        v28.f(i).k(v28.q1, Long.valueOf(qh7.E0(qh7Var.k)), Integer.valueOf(qh7Var.i1()), qh7Var.k.reactions);
        if (zfbVar.B == this) {
            zfbVar.B = null;
        }
    }

    public final void b() {
        qh7 qh7Var;
        String str;
        int i = v28.E3;
        cn.r(this.p);
        if (this.l) {
            if (!this.i && !this.j) {
                zfb v = zfb.v(this.q.a, false);
                cq7 w1 = cq7.w1(this.q.a);
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.q.a);
                long j = this.h;
                if (v.e && v.n(null, false, false).amount < j) {
                    this.j = true;
                    this.b.f((int) (-this.h), c(), this.g);
                    zfb zfbVar = this.q;
                    zfbVar.g = 0L;
                    v28.f(zfbVar.a).k(i, new Object[0]);
                    v28.f(this.q.a).k(v28.q1, Long.valueOf(qh7.E0(this.b.k)), Integer.valueOf(this.b.i1()), this.b.k.reactions);
                    int i2 = (this.a.a > 0L ? 1 : (this.a.a == 0L ? 0 : -1));
                    wx1 wx1Var = this.c;
                    if (i2 >= 0) {
                        str = lvc.l(wx1Var.getMessagesController().b2(Long.valueOf(this.a.a)));
                    } else {
                        TLRPC.Chat O0 = wx1Var.getMessagesController().O0(Long.valueOf(-this.a.a));
                        if (O0 == null) {
                            str = "";
                        } else {
                            str = O0.title;
                        }
                    }
                    String str2 = str;
                    Context parentActivity = this.c.getParentActivity();
                    if (parentActivity == null) {
                        parentActivity = LaunchActivity.N1;
                    }
                    if (parentActivity == null) {
                        parentActivity = a.b;
                    }
                    new thb(parentActivity, this.c.getResourceProvider(), j, 5, str2, new wfb(this, j, (byte) 0), 0L).show();
                } else {
                    this.i = true;
                    TLMethod_messages_sendPaidReaction tLMethod_messages_sendPaidReaction = new TLMethod_messages_sendPaidReaction();
                    tLMethod_messages_sendPaidReaction.peer = w1.n1(this.a.a);
                    tLMethod_messages_sendPaidReaction.msg_id = this.a.b;
                    tLMethod_messages_sendPaidReaction.random_id = (Utilities.b.nextLong() & 4294967295L) | (connectionsManager.getCurrentTime() << 32);
                    tLMethod_messages_sendPaidReaction.count = (int) this.h;
                    long c = c();
                    if (c != 0 && c != yuc.h(this.q.a).e()) {
                        if (c == 2666000) {
                            tLMethod_messages_sendPaidReaction.isPrivate = new TL_stars.paidReactionPrivacyAnonymous();
                        } else {
                            TL_stars.paidReactionPrivacyPeer paidreactionprivacypeer = new TL_stars.paidReactionPrivacyPeer();
                            tLMethod_messages_sendPaidReaction.isPrivate = paidreactionprivacypeer;
                            paidreactionprivacypeer.peer = w1.n1(c);
                        }
                    } else {
                        tLMethod_messages_sendPaidReaction.isPrivate = new TL_stars.paidReactionPrivacyDefault();
                    }
                    this.q.L();
                    connectionsManager.sendRequest(tLMethod_messages_sendPaidReaction, new rl7(this, w1, j));
                }
            }
        } else {
            this.j = true;
            this.b.f((int) (-this.h), c(), this.g);
            zfb zfbVar2 = this.q;
            zfbVar2.g -= this.h;
            v28.f(zfbVar2.a).k(i, new Object[0]);
        }
        this.d.b();
        beb bebVar = this.o;
        if (bebVar != null && (qh7Var = this.b) != null && qh7Var.i1() == bebVar.c) {
            this.o.c();
        }
        zfb zfbVar3 = this.q;
        if (zfbVar3.B == this) {
            zfbVar3.B = null;
        }
    }

    public final long c() {
        Long l = this.n;
        if (l != null) {
            return l.longValue();
        }
        return this.q.x(this.b);
    }

    public final String d() {
        if (c() == 2666000) {
            return uo6.M0(2131744482, null);
        }
        if (c() != 0 && c() != yuc.h(this.q.a).e()) {
            return uo6.a0(null, null, 2131744477, im3.s(c()));
        }
        return uo6.M0(2131744478, null);
    }
}
