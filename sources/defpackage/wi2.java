package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class wi2 implements xg2 {
    public final TLObject a;
    public final long b;
    public final boolean c;
    public final mj2 d;

    public wi2(mj2 mj2Var, TLObject tLObject, long j, boolean z) {
        this.d = mj2Var;
        this.a = tLObject;
        this.b = j;
        this.c = z;
    }

    @Override
    public final void a(TLRPC.User user) {
        this.d.E0(user);
    }

    @Override
    public final void b(int i, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str) {
        TLObject tLObject = this.a;
        if (tLObject instanceof TLRPC.ChannelParticipant) {
            TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) tLObject;
            channelParticipant.admin_rights = tL_chatAdminRights;
            channelParticipant.banned_rights = tL_chatBannedRights;
            channelParticipant.rank = str;
        }
        mj2 mj2Var = this.d;
        fj2 fj2Var = mj2Var.p1;
        if (fj2Var != null) {
            long j = this.b;
            if (i == 1) {
                fj2Var.b(j);
            } else {
                fj2Var.c(j, tLObject);
            }
        }
        if (this.c) {
            mj2Var.removeSelfFromStack();
        }
    }
}
