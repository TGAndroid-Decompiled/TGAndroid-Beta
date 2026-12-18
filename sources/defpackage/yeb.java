package defpackage;

import android.content.Context;
import android.view.View;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.LaunchActivity;
public final class yeb {
    public final teb a;
    public final ug7 b;
    public final zw1 c;
    public final w41 d;
    public final q41 e;
    public final zeb f;
    public final boolean g;
    public long h;
    public long k;
    public boolean l;
    public boolean m;
    public ddb o;
    public final web p;
    public final afb q;
    public boolean i = false;
    public boolean j = false;
    public Long n = null;

    public yeb(afb afbVar, teb tebVar, ug7 ug7Var, zw1 zw1Var, boolean z) {
        this.q = afbVar;
        boolean z2 = false;
        web webVar = new web(this, (byte) 0);
        this.p = webVar;
        this.a = tebVar;
        this.b = ug7Var;
        this.c = zw1Var;
        Context q = afb.q(zw1Var);
        q41 q41Var = new q41(q, zw1Var.Ka);
        this.e = q41Var;
        q41Var.a.f(2131624237, 32, 32, null);
        q41Var.b.setText(d());
        u41 u41Var = new u41(zw1Var.Ka, q, true, false);
        u41Var.e(on6.M0(2131744547, null));
        u41Var.b = new web(this, (byte) 1);
        ?? p41Var = new p41(q, zw1Var.Ka);
        this.f = p41Var;
        p41Var.b = 5000L;
        int i = j6c.pj;
        xw1 xw1Var = zw1Var.Ka;
        ffa ffaVar = new ffa((byte) 20);
        ffa ffaVar2 = new ffa((byte) 21);
        int P = m7c.P(i, -1, 0, 0.0f, xw1Var);
        ffaVar2.d(P, p41Var);
        g7c w = m7c.w(101, p41Var);
        w.c(i, -1, 0, 0.0f, xw1Var);
        w.n = ffaVar;
        w.o = ffaVar2;
        w.m = false;
        w.g = P;
        u41Var.addView((View) p41Var, zdf.d(20, 20.0f, 21, 0.0f, 0.0f, 12.0f, 0.0f));
        u41Var.e.setPadding(cm.M(12.0f), cm.M(8.0f), cm.M(30.0f), cm.M(8.0f));
        q41Var.setButton(u41Var);
        w41 b = d51.b0(zw1Var).b(q41Var, -1);
        this.d = b;
        b.s = false;
        if (z) {
            b.k(true);
            this.m = true;
        }
        b.w = webVar;
        this.h = 0L;
        System.currentTimeMillis();
        if (ug7Var.k.reactions != null) {
            int i2 = 0;
            while (true) {
                if (i2 >= ug7Var.k.reactions.results.size()) {
                    break;
                } else if (ug7Var.k.reactions.results.get(i2).reaction instanceof TLRPC.TL_reactionPaid) {
                    z2 = ug7Var.k.reactions.results.get(i2).chosen;
                    break;
                } else {
                    i2++;
                }
            }
        }
        this.g = z2;
    }

    public final void a() {
        afb afbVar = this.q;
        int i = afbVar.a;
        cm.r(this.p);
        this.j = true;
        this.d.b();
        ddb ddbVar = this.o;
        if (ddbVar != null) {
            ddbVar.c();
        }
        boolean z = this.g;
        long c = c();
        ug7 ug7Var = this.b;
        ug7Var.f((int) (-this.h), c, z);
        afbVar.g -= this.h;
        v18.f(i).k(v18.B3, new Object[0]);
        v18.f(i).k(v18.q1, Long.valueOf(ug7.B0(ug7Var.k)), Integer.valueOf(ug7Var.f1()), ug7Var.k.reactions);
        if (afbVar.B == this) {
            afbVar.B = null;
        }
    }

    public final void b() {
        ug7 ug7Var;
        String str;
        int i = v18.B3;
        cm.r(this.p);
        if (this.l) {
            if (!this.i && !this.j) {
                afb v = afb.v(this.q.a, false);
                ep7 s1 = ep7.s1(this.q.a);
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(this.q.a);
                long j = this.h;
                if (v.e && v.n(null, false, false).amount < j) {
                    this.j = true;
                    this.b.f((int) (-this.h), c(), this.g);
                    afb afbVar = this.q;
                    afbVar.g = 0L;
                    v18.f(afbVar.a).k(i, new Object[0]);
                    v18.f(this.q.a).k(v18.q1, Long.valueOf(ug7.B0(this.b.k)), Integer.valueOf(this.b.f1()), this.b.k.reactions);
                    int i2 = (this.a.a > 0L ? 1 : (this.a.a == 0L ? 0 : -1));
                    zw1 zw1Var = this.c;
                    if (i2 >= 0) {
                        str = muc.l(zw1Var.getMessagesController().X1(Long.valueOf(this.a.a)));
                    } else {
                        TLRPC.Chat M0 = zw1Var.getMessagesController().M0(Long.valueOf(-this.a.a));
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
                    new ugb(parentActivity, this.c.getResourceProvider(), j, 5, str2, new xeb(this, j, (byte) 0), 0L).show();
                } else {
                    this.i = true;
                    TLRPC.TL_messages_sendPaidReaction tL_messages_sendPaidReaction = new TLRPC.TL_messages_sendPaidReaction();
                    tL_messages_sendPaidReaction.peer = s1.j1(this.a.a);
                    tL_messages_sendPaidReaction.msg_id = this.a.b;
                    tL_messages_sendPaidReaction.random_id = (Utilities.b.nextLong() & 4294967295L) | (connectionsManager.getCurrentTime() << 32);
                    tL_messages_sendPaidReaction.count = (int) this.h;
                    tL_messages_sendPaidReaction.flags |= 1;
                    long c = c();
                    if (c != 0 && c != ztc.h(this.q.a).e()) {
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
                    connectionsManager.sendRequest(tL_messages_sendPaidReaction, new vk7(this, s1, j));
                }
            }
        } else {
            this.j = true;
            this.b.f((int) (-this.h), c(), this.g);
            afb afbVar2 = this.q;
            afbVar2.g -= this.h;
            v18.f(afbVar2.a).k(i, new Object[0]);
        }
        this.d.b();
        ddb ddbVar = this.o;
        if (ddbVar != null && (ug7Var = this.b) != null && ug7Var.f1() == ddbVar.c) {
            this.o.c();
        }
        afb afbVar3 = this.q;
        if (afbVar3.B == this) {
            afbVar3.B = null;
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
            return on6.M0(2131744553, null);
        }
        if (c() != 0 && c() != ztc.h(this.q.a).e()) {
            return on6.a0(null, null, 2131744548, gl3.s(c()));
        }
        return on6.M0(2131744549, null);
    }
}
