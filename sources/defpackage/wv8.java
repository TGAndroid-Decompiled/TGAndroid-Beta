package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ProfileActivity;
public final class wv8 extends ce2 {
    public final boolean[] g1;
    public final s8d h1;
    public final ProfileActivity i1;

    public wv8(ProfileActivity profileActivity, long j, long j2, jqb jqbVar, TLRPC.TL_chatBannedRights tL_chatBannedRights, TLRPC.TL_chatBannedRights tL_chatBannedRights2, String str, int i, boolean[] zArr, s8d s8dVar) {
        super(j, j2, jqbVar, tL_chatBannedRights, tL_chatBannedRights2, str, i, true, false, null);
        this.i1 = profileActivity;
        this.g1 = zArr;
        this.h1 = s8dVar;
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (!z && z2 && this.g1[0]) {
            ProfileActivity profileActivity = this.i1;
            if (j41.a(profileActivity)) {
                j41.C(this.h1.first_name, profileActivity).j();
            }
        }
    }
}
