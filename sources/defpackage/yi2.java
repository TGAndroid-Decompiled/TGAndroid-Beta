package defpackage;

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class yi2 implements xg2 {
    public final TLObject a;
    public final mj2 b;

    public yi2(mj2 mj2Var, TLObject tLObject) {
        this.b = mj2Var;
        this.a = tLObject;
    }

    @Override
    public final void a(TLRPC.User user) {
        this.b.E0(user);
    }

    @Override
    public final void b(int i, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str) {
        TLObject tLObject = this.a;
        if (tLObject instanceof TLRPC.ChannelParticipant) {
            TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) tLObject;
            channelParticipant.admin_rights = tL_chatAdminRights;
            channelParticipant.banned_rights = tL_chatBannedRights;
            channelParticipant.rank = str;
            this.b.M0(channelParticipant, tL_chatAdminRights, tL_chatBannedRights);
        }
    }
}
