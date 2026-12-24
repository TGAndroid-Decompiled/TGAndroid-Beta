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
public final class yt2 implements vs2 {
    public final Context a;
    public final h8c b;
    public final d61 c;
    public final int d;
    public final long e;
    public final TLRPC.Chat f;
    public xt2 h;
    public wt2 i;
    public String k;
    public int l;
    public boolean m;
    public boolean n;
    public long o;
    public int p;
    public ef q;
    public int r;
    public final mv6 g = new mv6();
    public final ArrayList j = new ArrayList();

    public yt2(Context context, h8c h8cVar, d61 d61Var, int i, long j) {
        this.a = context;
        this.b = h8cVar;
        this.c = d61Var;
        this.d = i;
        this.e = j;
        this.f = pq7.v1(i).N0(Long.valueOf(j));
        this.o = pq7.v1(i).d4.getLong(yz6.l(j, "community_requests_last_view_time_"), 0L);
    }

    public final void a() {
        TL_communities.CommunityPeerRequest communityPeerRequest;
        this.p = 0;
        ArrayList arrayList = this.j;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (!this.g.d(km3.n(((TL_communities.CommunityPeerRequest) arrayList.get(i)).peer))) {
                if (communityPeerRequest.date <= this.o) {
                    return;
                }
                this.p++;
            }
        }
    }

    public final void b(yuc yucVar) {
        if (!this.m && !this.n && yucVar.i3.M0() + 10 > yucVar.j3.H.size()) {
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
                    long n = km3.n(communityPeerRequest.peer);
                    if (!this.g.d(n)) {
                        TLRPC.User a2 = pq7.v1(this.d).a2(Long.valueOf(communityPeerRequest.requested_by));
                        boolean z2 = !communityPeerRequest.visible;
                        if (i < size - 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        int i2 = xs2.b;
                        htc M = htc.M(xs2.class);
                        M.H = new ws2(n, a2, z2);
                        M.I = this;
                        M.j = !z;
                        arrayList.add(M);
                    }
                }
            }
            if (!this.n) {
                arrayList.add(htc.p(29));
            }
        }
    }

    public final void d() {
        if (!this.m && !this.n && hh2.y(27, this.f)) {
            this.m = true;
            pq7 v1 = pq7.v1(this.d);
            String str = this.k;
            vt2 vt2Var = new vt2(this, (byte) 1);
            TLMethod_communities_getPeerLinkRequests tLMethod_communities_getPeerLinkRequests = new TLMethod_communities_getPeerLinkRequests();
            tLMethod_communities_getPeerLinkRequests.community = v1.i1(this.e);
            tLMethod_communities_getPeerLinkRequests.offset = str;
            tLMethod_communities_getPeerLinkRequests.limit = 100;
            v1.getConnectionsManager().sendRequestTyped(tLMethod_communities_getPeerLinkRequests, new oc((byte) 0), new nn7(v1, vt2Var, (byte) 2));
        }
    }

    public final void e() {
        int i = this.d;
        long currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
        this.o = currentTime;
        pq7.v1(i).d4.edit().putLong("community_requests_last_view_time_" + this.e, currentTime).apply();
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
                String M0 = xo6.M0(i, null);
                if (z) {
                    str = "CommunityAddAllChatsMessage";
                } else {
                    str = "CommunityDeclineAllMessage";
                }
                SpannableStringBuilder W2 = cn.W2(xo6.G(this.l, str, new Object[0]));
                if (z) {
                    i2 = 2131754479;
                } else {
                    i2 = 2131751527;
                }
                ef M = el.M(this.a, this.b, M0, W2, xo6.M0(i2, null), new gwc((byte) 13, this, z));
                M.show();
                if (!z && (textView = (TextView) M.d(-1)) != null) {
                    n9c.X(textView, l8c.k7, null);
                    return;
                }
                return;
            }
            wt2 wt2Var = this.i;
            if (wt2Var != null) {
                wt2Var.run();
            }
            this.i = null;
            ef efVar = new ef(3, this.b, this.a);
            this.q = efVar;
            efVar.setOnCancelListener(new zu0(this, (byte) 8));
            this.q.r(500L);
            pq7 v1 = pq7.v1(this.d);
            vt2 vt2Var = new vt2(this, (byte) 0);
            TLMethod_communities_toggleAllPeerLinkRequestApproval tLMethod_communities_toggleAllPeerLinkRequestApproval = new TLMethod_communities_toggleAllPeerLinkRequestApproval();
            long j = this.e;
            tLMethod_communities_toggleAllPeerLinkRequestApproval.community = v1.i1(j);
            tLMethod_communities_toggleAllPeerLinkRequestApproval.reject = !z;
            this.r = v1.getConnectionsManager().sendRequestTyped(tLMethod_communities_toggleAllPeerLinkRequestApproval, new oc((byte) 0), new g55(v1, j, vt2Var, (byte) 2));
        }
    }

    public final void g(long j, boolean z) {
        int i;
        int i2;
        this.g.k(j, null);
        this.l--;
        a();
        xt2 xt2Var = this.h;
        if (xt2Var != null) {
            xt2Var.y();
        }
        if (z) {
            i = 2131751803;
        } else {
            i = 2131751802;
        }
        int i3 = this.d;
        SpannableStringBuilder W2 = cn.W2(xo6.a0(null, null, i, km3.r(i3, j)));
        wt2 wt2Var = this.i;
        if (wt2Var != null) {
            wt2Var.run();
        }
        this.i = new wt2(this, j, z, (byte) 0);
        h8c h8cVar = this.b;
        Context context = this.a;
        v51 v51Var = new v51(h8cVar, context, false);
        TLObject e2 = pq7.v1(i3).e2(j);
        df0 df0Var = v51Var.a;
        if (e2 != null) {
            df0Var.setCount(1);
            df0Var.b(0, hwc.w0, e2);
            i2 = 1;
        } else {
            i2 = 0;
        }
        df0Var.setTranslationX(cn.M(7.0f));
        df0Var.setScaleX(1.333f);
        df0Var.setScaleY(1.333f);
        df0Var.a(false);
        vj6 vj6Var = v51Var.b;
        vj6Var.setSingleLine(false);
        vj6Var.setMaxLines(2);
        vj6Var.setTextSize(1, 14.0f);
        vj6Var.setText(W2);
        if (vj6Var.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
            int M = cn.M(74 - ((3 - i2) * 12));
            if (xo6.a0) {
                ((ViewGroup.MarginLayoutParams) vj6Var.getLayoutParams()).rightMargin = M;
            } else {
                ((ViewGroup.MarginLayoutParams) vj6Var.getLayoutParams()).leftMargin = M;
            }
        }
        if (xo6.a0) {
            df0Var.setTranslationX(cn.M(32 - ((i2 - 1) * 12)));
        }
        u51 u51Var = new u51(h8cVar, context, true, true);
        u51Var.e(xo6.M0(2131743331, null));
        u51Var.b = new jv(this, j, (byte) 11);
        u51Var.c = this.i;
        v51Var.setButton(u51Var);
        this.c.b(v51Var, 5000).j();
    }
}
