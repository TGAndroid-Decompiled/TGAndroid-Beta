package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_communities;
public final class xq2 implements fkc {
    public final byte a;
    public final ar2 b;

    public xq2(ar2 ar2Var, byte b) {
        this.a = b;
        this.b = ar2Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        boolean z = false;
        ar2 ar2Var = this.b;
        switch (b) {
            case 0:
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                ar2Var.q.dismiss();
                ar2Var.q = null;
                ar2Var.r = 0;
                if (tL_error != null) {
                    ar2Var.c.g0(tL_error, false);
                    return;
                }
                zq2 zq2Var = ar2Var.h;
                if (zq2Var != null) {
                    zq2Var.close();
                    return;
                }
                return;
            case 1:
                TL_communities.PeerLinkRequests peerLinkRequests = (TL_communities.PeerLinkRequests) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                ar2Var.m = false;
                if (peerLinkRequests != null) {
                    ar2Var.j.addAll(peerLinkRequests.requests);
                    String str = peerLinkRequests.next_offset;
                    ar2Var.k = str;
                    ar2Var.l = peerLinkRequests.total_count;
                    if (str == null) {
                        z = true;
                    }
                    ar2Var.n = z;
                    ar2Var.a();
                    zq2 zq2Var2 = ar2Var.h;
                    if (zq2Var2 != null) {
                        zq2Var2.b0();
                        return;
                    }
                    return;
                }
                return;
            default:
                TLRPC.Bool bool2 = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (tL_error3 != null) {
                    ar2Var.c.g0(tL_error3, false);
                    return;
                }
                return;
        }
    }
}
