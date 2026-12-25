package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class yj2 implements yh2 {
    public final TLObject a;
    public final long b;
    public final boolean c;
    public final ok2 d;

    public yj2(ok2 ok2Var, TLObject tLObject, long j, boolean z) {
        this.d = ok2Var;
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
        ok2 ok2Var = this.d;
        hk2 hk2Var = ok2Var.p1;
        if (hk2Var != null) {
            long j = this.b;
            if (i == 1) {
                hk2Var.b(j);
            } else {
                hk2Var.c(j, tLObject);
            }
        }
        if (this.c) {
            ok2Var.removeSelfFromStack();
        }
    }
}
