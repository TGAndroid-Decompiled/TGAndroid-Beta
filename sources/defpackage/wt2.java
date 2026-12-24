package defpackage;

import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;
import org.telegram.tlgen.TLMethod_communities_togglePeerLinkRequestApproval;
public final class wt2 implements Runnable {
    public final byte a;
    public final long b;
    public final boolean c;
    public final Object d;

    public wt2(f38 f38Var, boolean z, long j, byte b) {
        this.a = b;
        this.d = f38Var;
        this.c = z;
        this.b = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        long j = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                yt2 yt2Var = (yt2) obj;
                yt2Var.i = null;
                yt2Var.g.l(j);
                for (int size = yt2Var.j.size() - 1; size >= 0; size--) {
                    if (km3.n(((TL_communities.CommunityPeerRequest) yt2Var.j.get(size)).peer) == j) {
                        yt2Var.j.remove(size);
                    }
                }
                yt2Var.a();
                xt2 xt2Var = yt2Var.h;
                if (xt2Var != null) {
                    xt2Var.y();
                }
                pq7 v1 = pq7.v1(yt2Var.d);
                long j2 = yt2Var.e;
                vt2 vt2Var = new vt2(yt2Var, (byte) 2);
                TLMethod_communities_togglePeerLinkRequestApproval tLMethod_communities_togglePeerLinkRequestApproval = new TLMethod_communities_togglePeerLinkRequestApproval();
                tLMethod_communities_togglePeerLinkRequestApproval.community = v1.i1(j2);
                tLMethod_communities_togglePeerLinkRequestApproval.peer = v1.m1(j);
                tLMethod_communities_togglePeerLinkRequestApproval.reject = !z;
                v1.getConnectionsManager().sendRequestTyped(tLMethod_communities_togglePeerLinkRequestApproval, new oc((byte) 0), new g55(v1, j2, vt2Var, (byte) 3));
                return;
            case 1:
                ((fx7) ((lo4) obj).b).d.i(j, z);
                return;
            case 2:
                HashSet hashSet = ((h58) obj).y;
                if (z) {
                    hashSet.add(Long.valueOf(j));
                    return;
                } else {
                    hashSet.remove(Long.valueOf(j));
                    return;
                }
            case 3:
                ((r5b) ((pl2) obj).c).d.i(j, z);
                return;
            case 4:
                ujb ujbVar = (ujb) obj;
                ujbVar.y1 = j;
                ujbVar.x1 = j;
                if (z) {
                    vm6 vm6Var = ujbVar.z1;
                    vm6Var.c = j;
                    ujbVar.A1.set(vm6Var);
                }
                ujbVar.D0();
                ujbVar.C1.a(true, true);
                tjb tjbVar = ujbVar.w1;
                if (tjbVar != null) {
                    tjbVar.setMyPrivacy(ujbVar.x1);
                    return;
                }
                return;
            case 5:
                rtb rtbVar = (rtb) obj;
                wtb wtbVar = rtbVar.d0;
                if (z) {
                    int i = wtb.W1;
                    pq7.v1(wtbVar.a).f3(Long.valueOf(j), new f64(rtbVar, j, (byte) 2), 200);
                    return;
                }
                int i2 = wtb.W1;
                pq7.v1(wtbVar.a).i3(0, j, true);
                return;
            default:
                qjc qjcVar = (qjc) obj;
                qjcVar.getUserConfig().j().edit().remove("topics_end_reached_" + j).apply();
                qjcVar.a.l(j);
                qjcVar.b.l(j);
                qjcVar.d.delete(j);
                qjcVar.b(j);
                TLRPC.Chat N0 = qjcVar.getMessagesController().N0(Long.valueOf(j));
                if (N0 != null && (N0.forum || N0.monoforum)) {
                    qjcVar.o(0, j, z);
                }
                qjcVar.z(j, true);
                return;
        }
    }

    public wt2(Object obj, long j, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = z;
    }
}
