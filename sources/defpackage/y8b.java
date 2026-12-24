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
public final class y8b {
    public final t8b a;
    public final fc7 b;
    public final zv1 c;
    public final b41 d;
    public final v31 e;
    public final z8b f;
    public final boolean g;
    public long h;
    public long k;
    public boolean l;
    public boolean m;
    public d7b o;
    public final w8b p;
    public final a9b q;
    public boolean i = false;
    public boolean j = false;
    public Long n = null;

    public y8b(a9b a9bVar, t8b t8bVar, fc7 fc7Var, zv1 zv1Var, boolean z) {
        this.q = a9bVar;
        boolean z2 = false;
        w8b w8bVar = new w8b(this, (byte) 0);
        this.p = w8bVar;
        this.a = t8bVar;
        this.b = fc7Var;
        this.c = zv1Var;
        Context q = a9b.q(zv1Var);
        v31 v31Var = new v31(q, zv1Var.Ia);
        this.e = v31Var;
        v31Var.a.f(2131624225, 32, 32, null);
        v31Var.b.setText(d());
        z31 z31Var = new z31(zv1Var.Ia, q, true, false);
        z31Var.e(wi6.M0(2131744504, null));
        z31Var.b = new w8b(this, (byte) 1);
        ?? u31Var = new u31(q, zv1Var.Ia);
        this.f = u31Var;
        u31Var.b = 5000L;
        int i = p0c.pj;
        xv1 xv1Var = zv1Var.Ia;
        ila ilaVar = new ila((byte) 15);
        ila ilaVar2 = new ila((byte) 16);
        int P = r1c.P(i, -1, 0, 0.0f, xv1Var);
        ilaVar2.d(P, u31Var);
        l1c w = r1c.w(101, u31Var);
        w.c(i, -1, 0, 0.0f, xv1Var);
        w.n = ilaVar;
        w.o = ilaVar2;
        w.m = false;
        w.g = P;
        z31Var.addView((View) u31Var, o6f.d(20, 20.0f, 21, 0.0f, 0.0f, 12.0f, 0.0f));
        z31Var.e.setPadding(bm.M(12.0f), bm.M(8.0f), bm.M(30.0f), bm.M(8.0f));
        v31Var.setButton(z31Var);
        b41 b = j41.b0(zv1Var).b(v31Var, -1);
        this.d = b;
        b.s = false;
        if (z) {
            b.k(true);
            this.m = true;
        }
        b.w = w8bVar;
        this.h = 0L;
        System.currentTimeMillis();
        if (fc7Var.k.reactions != null) {
            int i2 = 0;
            while (true) {
                if (i2 >= fc7Var.k.reactions.results.size()) {
                    break;
                } else if (fc7Var.k.reactions.results.get(i2).reaction instanceof TLRPC.TL_reactionPaid) {
                    z2 = fc7Var.k.reactions.results.get(i2).chosen;
                    break;
                } else {
                    i2++;
                }
            }
        }
        this.g = z2;
    }

    public final void a() {
        a9b a9bVar = this.q;
        int i = a9bVar.a;
        bm.r(this.p);
        this.j = true;
        this.d.b();
        d7b d7bVar = this.o;
        if (d7bVar != null) {
            d7bVar.c();
        }
        boolean z = this.g;
        long c = c();
        fc7 fc7Var = this.b;
        fc7Var.f((int) (-this.h), c, z);
        a9bVar.g -= this.h;
        xw7.f(i).k(xw7.E3, new Object[0]);
        xw7.f(i).k(xw7.q1, Long.valueOf(fc7.E0(fc7Var.k)), Integer.valueOf(fc7Var.i1()), fc7Var.k.reactions);
        if (a9bVar.B == this) {
            a9bVar.B = null;
        }
    }

    public final void b() {
        fc7 fc7Var;
        String str;
        int i = xw7.E3;
        bm.r(this.p);
        if (this.l) {
            if (!this.i && !this.j) {
                a9b v = a9b.v(this.q.a, false);
                pk7 u1 = pk7.u1(this.q.a);
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.q.a);
                long j = this.h;
                if (v.e && v.n(null, false, false).amount < j) {
                    this.j = true;
                    this.b.f((int) (-this.h), c(), this.g);
                    a9b a9bVar = this.q;
                    a9bVar.g = 0L;
                    xw7.f(a9bVar.a).k(i, new Object[0]);
                    xw7.f(this.q.a).k(xw7.q1, Long.valueOf(fc7.E0(this.b.k)), Integer.valueOf(this.b.i1()), this.b.k.reactions);
                    int i2 = (this.a.a > 0L ? 1 : (this.a.a == 0L ? 0 : -1));
                    zv1 zv1Var = this.c;
                    if (i2 >= 0) {
                        str = moc.l(zv1Var.getMessagesController().Z1(Long.valueOf(this.a.a)));
                    } else {
                        TLRPC.Chat M0 = zv1Var.getMessagesController().M0(Long.valueOf(-this.a.a));
                        if (M0 == null) {
                            str = "";
                        } else {
                            str = M0.title;
                        }
                    }
                    String str2 = str;
                    Context parentActivity = this.c.getParentActivity();
                    if (parentActivity == null) {
                        parentActivity = LaunchActivity.L1;
                    }
                    if (parentActivity == null) {
                        parentActivity = a.b;
                    }
                    new uab(parentActivity, this.c.getResourceProvider(), j, 5, str2, new x8b(this, j, (byte) 0), 0L).show();
                } else {
                    this.i = true;
                    TLMethod_messages_sendPaidReaction tLMethod_messages_sendPaidReaction = new TLMethod_messages_sendPaidReaction();
                    tLMethod_messages_sendPaidReaction.peer = u1.l1(this.a.a);
                    tLMethod_messages_sendPaidReaction.msg_id = this.a.b;
                    tLMethod_messages_sendPaidReaction.random_id = (Utilities.b.nextLong() & 4294967295L) | (connectionsManager.getCurrentTime() << 32);
                    tLMethod_messages_sendPaidReaction.count = (int) this.h;
                    long c = c();
                    if (c != 0 && c != znc.h(this.q.a).e()) {
                        if (c == 2666000) {
                            tLMethod_messages_sendPaidReaction.isPrivate = new TL_stars.paidReactionPrivacyAnonymous();
                        } else {
                            TL_stars.paidReactionPrivacyPeer paidreactionprivacypeer = new TL_stars.paidReactionPrivacyPeer();
                            tLMethod_messages_sendPaidReaction.isPrivate = paidreactionprivacypeer;
                            paidreactionprivacypeer.peer = u1.l1(c);
                        }
                    } else {
                        tLMethod_messages_sendPaidReaction.isPrivate = new TL_stars.paidReactionPrivacyDefault();
                    }
                    this.q.L();
                    connectionsManager.sendRequest(tLMethod_messages_sendPaidReaction, new ig7(this, u1, j));
                }
            }
        } else {
            this.j = true;
            this.b.f((int) (-this.h), c(), this.g);
            a9b a9bVar2 = this.q;
            a9bVar2.g -= this.h;
            xw7.f(a9bVar2.a).k(i, new Object[0]);
        }
        this.d.b();
        d7b d7bVar = this.o;
        if (d7bVar != null && (fc7Var = this.b) != null && fc7Var.i1() == d7bVar.c) {
            this.o.c();
        }
        a9b a9bVar3 = this.q;
        if (a9bVar3.B == this) {
            a9bVar3.B = null;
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
            return wi6.M0(2131744510, null);
        }
        if (c() != 0 && c() != znc.h(this.q.a).e()) {
            return wi6.a0(null, null, 2131744505, qi3.s(c()));
        }
        return wi6.M0(2131744506, null);
    }
}
