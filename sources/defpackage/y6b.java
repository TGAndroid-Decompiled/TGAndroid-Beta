package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.LaunchActivity;
public final class y6b {
    public final t6b a;
    public final xa7 b;
    public final gw1 c;
    public final e41 d;
    public final y31 e;
    public final z6b f;
    public final boolean g;
    public long h;
    public long k;
    public boolean l;
    public boolean m;
    public d5b o;
    public final w6b p;
    public final a7b q;
    public boolean i = false;
    public boolean j = false;
    public Long n = null;

    public y6b(a7b a7bVar, t6b t6bVar, xa7 xa7Var, gw1 gw1Var, boolean z) {
        this.q = a7bVar;
        boolean z2 = false;
        w6b w6bVar = new w6b(this, (byte) 0);
        this.p = w6bVar;
        this.a = t6bVar;
        this.b = xa7Var;
        this.c = gw1Var;
        Context q = a7b.q(gw1Var);
        y31 y31Var = new y31(q, gw1Var.Ga);
        this.e = y31Var;
        y31Var.a.f(2131624224, 32, 32, null);
        y31Var.b.setText(d());
        c41 c41Var = new c41(gw1Var.Ga, q, true, false);
        c41Var.e(fi6.M0(2131744583, null));
        c41Var.b = new w6b(this, (byte) 1);
        ?? x31Var = new x31(q, gw1Var.Ga);
        this.f = x31Var;
        x31Var.b = 5000L;
        int i = vxb.pj;
        ew1 ew1Var = gw1Var.Ga;
        gja gjaVar = new gja((byte) 15);
        gja gjaVar2 = new gja((byte) 16);
        int P = xyb.P(i, -1, 0, 0.0f, ew1Var);
        gjaVar2.e(P, x31Var);
        ryb w = xyb.w(101, x31Var);
        w.c(i, -1, 0, 0.0f, ew1Var);
        w.n = gjaVar;
        w.o = gjaVar2;
        w.m = false;
        w.g = P;
        c41Var.addView((View) x31Var, x2f.d(20, 20.0f, 21, 0.0f, 0.0f, 12.0f, 0.0f));
        c41Var.e.setPadding(bm.M(12.0f), bm.M(8.0f), bm.M(30.0f), bm.M(8.0f));
        y31Var.setButton(c41Var);
        e41 b = m41.b0(gw1Var).b(y31Var, -1);
        this.d = b;
        b.s = false;
        if (z) {
            b.k(true);
            this.m = true;
        }
        b.w = w6bVar;
        this.h = 0L;
        System.currentTimeMillis();
        if (xa7Var.k.reactions != null) {
            int i2 = 0;
            while (true) {
                if (i2 >= xa7Var.k.reactions.results.size()) {
                    break;
                } else if (xa7Var.k.reactions.results.get(i2).reaction instanceof TLRPC.TL_reactionPaid) {
                    z2 = xa7Var.k.reactions.results.get(i2).chosen;
                    break;
                } else {
                    i2++;
                }
            }
        }
        this.g = z2;
    }

    public final void a() {
        a7b a7bVar = this.q;
        int i = a7bVar.a;
        bm.r(this.p);
        this.j = true;
        this.d.b();
        d5b d5bVar = this.o;
        if (d5bVar != null) {
            d5bVar.c();
        }
        boolean z = this.g;
        long c = c();
        xa7 xa7Var = this.b;
        xa7Var.f((int) (-this.h), c, z);
        a7bVar.g -= this.h;
        ov7.f(i).k(ov7.B3, new Object[0]);
        ov7.f(i).k(ov7.q1, Long.valueOf(xa7.B0(xa7Var.k)), Integer.valueOf(xa7Var.f1()), xa7Var.k.reactions);
        if (a7bVar.B == this) {
            a7bVar.B = null;
        }
    }

    public final void b() {
        xa7 xa7Var;
        String str;
        int i = ov7.B3;
        bm.r(this.p);
        if (this.l) {
            if (!this.i && !this.j) {
                a7b v = a7b.v(this.q.a, false);
                ij7 s1 = ij7.s1(this.q.a);
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.q.a);
                long j = this.h;
                if (v.e && v.n(null, false, false).amount < j) {
                    this.j = true;
                    this.b.f((int) (-this.h), c(), this.g);
                    a7b a7bVar = this.q;
                    a7bVar.g = 0L;
                    ov7.f(a7bVar.a).k(i, new Object[0]);
                    ov7.f(this.q.a).k(ov7.q1, Long.valueOf(xa7.B0(this.b.k)), Integer.valueOf(this.b.f1()), this.b.k.reactions);
                    int i2 = (this.a.a > 0L ? 1 : (this.a.a == 0L ? 0 : -1));
                    gw1 gw1Var = this.c;
                    if (i2 >= 0) {
                        str = klc.l(gw1Var.getMessagesController().X1(Long.valueOf(this.a.a)));
                    } else {
                        TLRPC.Chat M0 = gw1Var.getMessagesController().M0(Long.valueOf(-this.a.a));
                        if (M0 == null) {
                            str = "";
                        } else {
                            str = M0.title;
                        }
                    }
                    String str2 = str;
                    Context parentActivity = this.c.getParentActivity();
                    if (parentActivity == null) {
                        parentActivity = LaunchActivity.I1;
                    }
                    if (parentActivity == null) {
                        parentActivity = a.b;
                    }
                    new v8b(parentActivity, this.c.getResourceProvider(), j, 5, str2, new x6b(this, j, (byte) 0), 0L).show();
                } else {
                    this.i = true;
                    TLRPC.TL_messages_sendPaidReaction tL_messages_sendPaidReaction = new TLRPC.TL_messages_sendPaidReaction();
                    tL_messages_sendPaidReaction.peer = s1.j1(this.a.a);
                    tL_messages_sendPaidReaction.msg_id = this.a.b;
                    tL_messages_sendPaidReaction.random_id = (Utilities.b.nextLong() & 4294967295L) | (connectionsManager.getCurrentTime() << 32);
                    tL_messages_sendPaidReaction.count = (int) this.h;
                    tL_messages_sendPaidReaction.flags |= 1;
                    long c = c();
                    if (c != 0 && c != wkc.h(this.q.a).e()) {
                        if (c == 2666000) {
                            tL_messages_sendPaidReaction.privacy = new TL_stars.paidReactionPrivacyAnonymous();
                        } else {
                            TL_stars.paidReactionPrivacyPeer paidreactionprivacypeer = new TL_stars.paidReactionPrivacyPeer();
                            tL_messages_sendPaidReaction.privacy = paidreactionprivacypeer;
                            paidreactionprivacypeer.peer = s1.j1(c);
                        }
                    } else {
                        tL_messages_sendPaidReaction.privacy = new TL_stars.paidReactionPrivacyDefault();
                    }
                    this.q.L();
                    connectionsManager.sendRequest(tL_messages_sendPaidReaction, new af7(this, s1, j));
                }
            }
        } else {
            this.j = true;
            this.b.f((int) (-this.h), c(), this.g);
            a7b a7bVar2 = this.q;
            a7bVar2.g -= this.h;
            ov7.f(a7bVar2.a).k(i, new Object[0]);
        }
        this.d.b();
        d5b d5bVar = this.o;
        if (d5bVar != null && (xa7Var = this.b) != null && xa7Var.f1() == d5bVar.c) {
            this.o.c();
        }
        a7b a7bVar3 = this.q;
        if (a7bVar3.B == this) {
            a7bVar3.B = null;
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
            return fi6.M0(2131744589, null);
        }
        if (c() != 0 && c() != wkc.h(this.q.a).e()) {
            return fi6.a0(null, null, 2131744584, ri3.s(c()));
        }
        return fi6.M0(2131744585, null);
    }
}
