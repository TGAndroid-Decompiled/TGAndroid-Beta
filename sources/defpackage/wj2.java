package defpackage;

import org.telegram.tgnet.TLRPC;
public final class wj2 extends bi2 {
    public final boolean[] g1;
    public final long h1;
    public final ok2 i1;

    public wj2(ok2 ok2Var, long j, long j2, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, TLRPC.TL_chatBannedRights tL_chatBannedRights2, String str, int i, boolean[] zArr, long j3) {
        super(j, j2, tL_chatAdminRights, tL_chatBannedRights, tL_chatBannedRights2, str, i, true, false, null);
        this.i1 = ok2Var;
        this.g1 = zArr;
        this.h1 = j3;
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (!z && z2 && this.g1[0]) {
            ok2 ok2Var = this.i1;
            if (b61.a(ok2Var)) {
                long j = this.h1;
                if (j > 0) {
                    TLRPC.User b2 = getMessagesController().b2(Long.valueOf(j));
                    if (b2 != null) {
                        b61.C(b2.first_name, ok2Var).j();
                        return;
                    }
                    return;
                }
                TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(-j));
                if (O0 != null) {
                    b61.C(O0.title, ok2Var).j();
                }
            }
        }
    }
}
