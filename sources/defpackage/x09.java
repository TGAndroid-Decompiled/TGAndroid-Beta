package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;
public final class x09 extends mf2 {
    public final boolean[] g1;
    public final k2d h1;
    public final ProfileActivity i1;

    public x09(ProfileActivity profileActivity, long j, long j2, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, TLRPC.TL_chatBannedRights tL_chatBannedRights2, String str, int i, boolean[] zArr, k2d k2dVar) {
        super(j, j2, tL_chatAdminRights, tL_chatBannedRights, tL_chatBannedRights2, str, i, true, false, null);
        this.i1 = profileActivity;
        this.g1 = zArr;
        this.h1 = k2dVar;
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (!z && z2 && this.g1[0]) {
            ProfileActivity profileActivity = this.i1;
            if (v41.a(profileActivity)) {
                v41.C(this.h1.first_name, profileActivity).j();
            }
        }
    }
}
