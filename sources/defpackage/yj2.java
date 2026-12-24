package defpackage;

import org.telegram.tgnet.TLRPC;
public final class yj2 extends di2 {
    public final boolean[] g1;
    public final long h1;
    public final qk2 i1;

    public yj2(qk2 qk2Var, long j, long j2, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, TLRPC.TL_chatBannedRights tL_chatBannedRights2, String str, int i, boolean[] zArr, long j3) {
        super(j, j2, tL_chatAdminRights, tL_chatBannedRights, tL_chatBannedRights2, str, i, true, false, null);
        this.i1 = qk2Var;
        this.g1 = zArr;
        this.h1 = j3;
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (!z && z2 && this.g1[0]) {
            qk2 qk2Var = this.i1;
            if (d61.a(qk2Var)) {
                long j = this.h1;
                if (j > 0) {
                    TLRPC.User a2 = getMessagesController().a2(Long.valueOf(j));
                    if (a2 != null) {
                        d61.C(a2.first_name, qk2Var).j();
                        return;
                    }
                    return;
                }
                TLRPC.Chat N0 = getMessagesController().N0(Long.valueOf(-j));
                if (N0 != null) {
                    d61.C(N0.title, qk2Var).j();
                }
            }
        }
    }
}
