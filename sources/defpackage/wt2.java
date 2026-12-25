package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;
import org.telegram.tlgen.TLMethod_communities_getPeerLinkRequests;
import org.telegram.tlgen.TLMethod_communities_toggleAllPeerLinkRequestApproval;
public final class wt2 implements ts2 {
    public final Context a;
    public final z6c b;
    public final b61 c;
    public final int d;
    public final long e;
    public final TLRPC.Chat f;
    public vt2 h;
    public ut2 i;
    public String k;
    public int l;
    public boolean m;
    public boolean n;
    public long o;
    public int p;
    public ef q;
    public int r;
    public final jv6 g = new jv6();
    public final ArrayList j = new ArrayList();

    public wt2(Context context, z6c z6cVar, b61 b61Var, int i, long j) {
        this.a = context;
        this.b = z6cVar;
        this.c = b61Var;
        this.d = i;
        this.e = j;
        this.f = cq7.w1(i).O0(Long.valueOf(j));
        this.o = cq7.w1(i).d4.getLong(jz6.m(j, "community_requests_last_view_time_"), 0L);
    }

    public final void a() {
        TL_communities.CommunityPeerRequest communityPeerRequest;
        this.p = 0;
        ArrayList arrayList = this.j;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (!this.g.d(im3.n(((TL_communities.CommunityPeerRequest) arrayList.get(i)).peer))) {
                if (communityPeerRequest.date <= this.o) {
                    return;
                }
                this.p++;
            }
        }
    }

    public final void b(ptc ptcVar) {
        if (!this.m && !this.n && ptcVar.i3.M0() + 10 > ptcVar.j3.H.size()) {
            d();
        }
    }

    public final void c(ArrayList arrayList) {
        boolean z;
        ArrayList arrayList2 = this.j;
        if (!arrayList2.isEmpty()) {
            if (!arrayList2.isEmpty()) {
                int size = arrayList2.size();
                for (int i = 0; i < size; i++) {
                    TL_communities.CommunityPeerRequest communityPeerRequest = (TL_communities.CommunityPeerRequest) arrayList2.get(i);
                    long n = im3.n(communityPeerRequest.peer);
                    if (!this.g.d(n)) {
                        TLRPC.User b2 = cq7.w1(this.d).b2(Long.valueOf(communityPeerRequest.requested_by));
                        boolean z2 = !communityPeerRequest.visible;
                        if (i < size - 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        int i2 = vs2.b;
                        yrc M = yrc.M(vs2.class);
                        M.H = new us2(n, b2, z2);
                        M.I = this;
                        M.j = !z;
                        arrayList.add(M);
                    }
                }
            }
            if (!this.n) {
                arrayList.add(yrc.p(29));
            }
        }
    }

    public final void d() {
        if (!this.m && !this.n && fh2.y(27, this.f)) {
            this.m = true;
            cq7 w1 = cq7.w1(this.d);
            String str = this.k;
            tt2 tt2Var = new tt2(this, (byte) 1);
            TLMethod_communities_getPeerLinkRequests tLMethod_communities_getPeerLinkRequests = new TLMethod_communities_getPeerLinkRequests();
            tLMethod_communities_getPeerLinkRequests.community = w1.j1(this.e);
            tLMethod_communities_getPeerLinkRequests.offset = str;
            tLMethod_communities_getPeerLinkRequests.limit = 100;
            w1.getConnectionsManager().sendRequestTyped(tLMethod_communities_getPeerLinkRequests, new oc((byte) 0), new ym7(w1, tt2Var, (byte) 2));
        }
    }

    public final void e() {
        int i = this.d;
        long currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
        this.o = currentTime;
        cq7.w1(i).d4.edit().putLong("community_requests_last_view_time_" + this.e, currentTime).apply();
        a();
    }

    public final void f(boolean z, boolean z2) {
        int i;
        String str;
        int i2;
        TextView textView;
        if (this.q == null && this.r == 0) {
            if (z2) {
                if (z) {
                    i = 2131751906;
                } else {
                    i = 2131751858;
                }
                String M0 = uo6.M0(i, null);
                if (z) {
                    str = "CommunityAddAllChatsMessage";
                } else {
                    str = "CommunityDeclineAllMessage";
                }
                SpannableStringBuilder W2 = cn.W2(uo6.G(this.l, str, new Object[0]));
                if (z) {
                    i2 = 2131754479;
                } else {
                    i2 = 2131751527;
                }
                ef M = el.M(this.a, this.b, M0, W2, uo6.M0(i2, null), new xuc((byte) 13, this, z));
                M.show();
                if (!z && (textView = (TextView) M.d(-1)) != null) {
                    f8c.X(textView, d7c.k7, null);
                    return;
                }
                return;
            }
            ut2 ut2Var = this.i;
            if (ut2Var != null) {
                ut2Var.run();
            }
            this.i = null;
            ef efVar = new ef(3, this.b, this.a);
            this.q = efVar;
            efVar.setOnCancelListener(new yu0(this, (byte) 8));
            this.q.r(500L);
            cq7 w1 = cq7.w1(this.d);
            tt2 tt2Var = new tt2(this, (byte) 0);
            TLMethod_communities_toggleAllPeerLinkRequestApproval tLMethod_communities_toggleAllPeerLinkRequestApproval = new TLMethod_communities_toggleAllPeerLinkRequestApproval();
            long j = this.e;
            tLMethod_communities_toggleAllPeerLinkRequestApproval.community = w1.j1(j);
            tLMethod_communities_toggleAllPeerLinkRequestApproval.reject = !z;
            this.r = w1.getConnectionsManager().sendRequestTyped(tLMethod_communities_toggleAllPeerLinkRequestApproval, new oc((byte) 0), new e55(w1, j, tt2Var, (byte) 2));
        }
    }

    public final void g(long j, boolean z) {
        int i;
        int i2;
        this.g.k(j, null);
        this.l--;
        a();
        vt2 vt2Var = this.h;
        if (vt2Var != null) {
            vt2Var.y();
        }
        if (z) {
            i = 2131751803;
        } else {
            i = 2131751802;
        }
        int i3 = this.d;
        SpannableStringBuilder W2 = cn.W2(uo6.a0(null, null, i, im3.r(i3, j)));
        ut2 ut2Var = this.i;
        if (ut2Var != null) {
            ut2Var.run();
        }
        this.i = new ut2(this, j, z, (byte) 0);
        z6c z6cVar = this.b;
        Context context = this.a;
        t51 t51Var = new t51(z6cVar, context, false);
        TLObject f2 = cq7.w1(i3).f2(j);
        df0 df0Var = t51Var.a;
        if (f2 != null) {
            df0Var.setCount(1);
            df0Var.b(0, yuc.w0, f2);
            i2 = 1;
        } else {
            i2 = 0;
        }
        df0Var.setTranslationX(cn.M(7.0f));
        df0Var.setScaleX(1.333f);
        df0Var.setScaleY(1.333f);
        df0Var.a(false);
        tj6 tj6Var = t51Var.b;
        tj6Var.setSingleLine(false);
        tj6Var.setMaxLines(2);
        tj6Var.setTextSize(1, 14.0f);
        tj6Var.setText(W2);
        if (tj6Var.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
            int M = cn.M(74 - ((3 - i2) * 12));
            if (uo6.a0) {
                ((ViewGroup.MarginLayoutParams) tj6Var.getLayoutParams()).rightMargin = M;
            } else {
                ((ViewGroup.MarginLayoutParams) tj6Var.getLayoutParams()).leftMargin = M;
            }
        }
        if (uo6.a0) {
            df0Var.setTranslationX(cn.M(32 - ((i2 - 1) * 12)));
        }
        s51 s51Var = new s51(z6cVar, context, true, true);
        s51Var.e(uo6.M0(2131743334, null));
        s51Var.b = new jv(this, j, (byte) 11);
        s51Var.c = this.i;
        t51Var.setButton(s51Var);
        this.c.b(t51Var, 5000).j();
    }
}
