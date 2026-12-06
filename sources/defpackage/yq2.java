package defpackage;

import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;
public final class yq2 implements Runnable {
    public final byte a;
    public final boolean b;
    public final long c;
    public final Object d;

    public yq2(ut7 ut7Var, boolean z, long j, byte b) {
        this.a = b;
        this.d = ut7Var;
        this.b = z;
        this.c = j;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.b;
        long j = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                ar2 ar2Var = (ar2) obj;
                ar2Var.i = null;
                ar2Var.g.l(j);
                for (int size = ar2Var.j.size() - 1; size >= 0; size--) {
                    if (ai3.n(((TL_communities.CommunityPeerRequest) ar2Var.j.get(size)).peer) == j) {
                        ar2Var.j.remove(size);
                    }
                }
                ar2Var.a();
                zq2 zq2Var = ar2Var.h;
                if (zq2Var != null) {
                    zq2Var.b0();
                }
                qh7 s1 = qh7.s1(ar2Var.d);
                long j2 = ar2Var.e;
                xq2 xq2Var = new xq2(ar2Var, (byte) 2);
                TL_communities.TL_communities_togglePeerLinkRequestApproval tL_communities_togglePeerLinkRequestApproval = new TL_communities.TL_communities_togglePeerLinkRequestApproval();
                tL_communities_togglePeerLinkRequestApproval.community = s1.h1(j2);
                tL_communities_togglePeerLinkRequestApproval.peer = s1.j1(j);
                tL_communities_togglePeerLinkRequestApproval.reject = !z;
                s1.getConnectionsManager().sendRequestTyped(tL_communities_togglePeerLinkRequestApproval, new sc((byte) 0), new gz4(s1, j2, xq2Var, (byte) 3));
                return;
            case 1:
                HashSet hashSet = ((xv7) obj).y;
                if (z) {
                    hashSet.add(Long.valueOf(j));
                    return;
                } else {
                    hashSet.remove(Long.valueOf(j));
                    return;
                }
            case 2:
                t7b t7bVar = (t7b) obj;
                t7bVar.v1 = j;
                t7bVar.u1 = j;
                if (z) {
                    de6 de6Var = t7bVar.w1;
                    de6Var.c = j;
                    t7bVar.x1.set(de6Var);
                }
                t7bVar.C0();
                t7bVar.z1.a(true, true);
                s7b s7bVar = t7bVar.t1;
                if (s7bVar != null) {
                    s7bVar.setMyPrivacy(t7bVar.u1);
                    return;
                }
                return;
            case 3:
                jhb jhbVar = (jhb) obj;
                ohb ohbVar = jhbVar.a0;
                if (z) {
                    int i = ohb.T1;
                    qh7.s1(ohbVar.a).c3(Long.valueOf(j), new k14(jhbVar, j, (byte) 2), 200);
                    return;
                }
                int i2 = ohb.T1;
                qh7.s1(ohbVar.a).e3(0, j, true);
                return;
            default:
                l6c l6cVar = (l6c) obj;
                l6cVar.getUserConfig().j().edit().remove("topics_end_reached_" + j).apply();
                l6cVar.a.l(j);
                l6cVar.b.l(j);
                l6cVar.d.delete(j);
                l6cVar.s.l(j);
                TLRPC.Chat M0 = l6cVar.getMessagesController().M0(Long.valueOf(j));
                if (M0 != null && (M0.forum || M0.monoforum)) {
                    l6cVar.n(0, j, z);
                }
                l6cVar.y(j, true);
                return;
        }
    }

    public yq2(Object obj, long j, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.c = j;
        this.b = z;
    }
}
