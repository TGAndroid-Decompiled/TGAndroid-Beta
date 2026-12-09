package defpackage;

import org.telegram.tgnet.TLRPC;
public final class y9b extends pf2 {
    public final boolean[] d1;
    public final hab e1;
    public final aab f1;

    public y9b(aab aabVar, long j, long j2, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str, boolean z, boolean[] zArr, hab habVar) {
        super(j, j2, tL_chatAdminRights, null, tL_chatBannedRights, str, 0, true, z, null);
        this.f1 = aabVar;
        this.d1 = zArr;
        this.e1 = habVar;
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (!z && z2 && this.d1[0]) {
            hab habVar = this.e1;
            if (m41.a(habVar)) {
                m41.C(this.f1.a.first_name, habVar).j();
            }
        }
    }
}
