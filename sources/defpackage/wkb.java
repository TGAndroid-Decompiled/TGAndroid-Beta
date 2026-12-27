package defpackage;

import org.telegram.tgnet.TLRPC;
public final class wkb extends uh2 {
    public final boolean[] g1;
    public final elb h1;
    public final ykb i1;

    public wkb(ykb ykbVar, long j, long j2, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str, boolean z, boolean[] zArr, elb elbVar) {
        super(j, j2, tL_chatAdminRights, null, tL_chatBannedRights, str, 0, true, z, null);
        this.i1 = ykbVar;
        this.g1 = zArr;
        this.h1 = elbVar;
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (!z && z2 && this.g1[0]) {
            elb elbVar = this.h1;
            if (x51.a(elbVar)) {
                x51.C(this.i1.a.first_name, elbVar).j();
            }
        }
    }
}
