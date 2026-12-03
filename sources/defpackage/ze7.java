package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.c;
public final class ze7 implements jic {
    public final byte a = 0;
    public final boolean b;
    public final long c;
    public final as7 d;
    public final Object e;
    public final Object f;

    public ze7(ah7 ah7Var, long j, e eVar, TLRPC.TL_messages_editChatDefaultBannedRights tL_messages_editChatDefaultBannedRights, boolean z) {
        this.d = ah7Var;
        this.c = j;
        this.e = eVar;
        this.f = tL_messages_editChatDefaultBannedRights;
        this.b = z;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        Object obj3 = this.f;
        boolean z = this.b;
        Object obj4 = this.e;
        as7 as7Var = this.d;
        switch (b) {
            case 0:
                ah7 ah7Var = (ah7) as7Var;
                e eVar = (e) obj4;
                TLRPC.TL_messages_editChatDefaultBannedRights tL_messages_editChatDefaultBannedRights = (TLRPC.TL_messages_editChatDefaultBannedRights) obj3;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error == null) {
                    ah7Var.getClass();
                    pl.f3(new wb7(ah7Var, this.c, (byte) 18), 1000L);
                    return;
                }
                rj.c0(ah7Var.currentAccount, tL_error, eVar, tL_messages_editChatDefaultBannedRights, Boolean.valueOf(z));
                return;
            default:
                k0d k0dVar = (k0d) as7Var;
                String str = (String) obj4;
                c cVar = (c) obj3;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str2 = (String) obj2;
                if (str2 != null) {
                    k0dVar.e0.setLoading(false);
                    c41.b0(k0dVar).f0(str2, false);
                    return;
                }
                wallettransaction.peer = c.h(k0dVar.f, k0dVar.h, k0dVar.n);
                wallettransaction.comment = str;
                wallettransaction.comment_encrypted = z;
                wallettransaction.date = k0dVar.getConnectionsManager().getCurrentTime();
                pl.v1(k0dVar.I);
                ywc.L0(k0dVar.getParentActivity(), k0dVar.getCurrentAccount(), wallettransaction, new b0d(k0dVar, cVar, this.c, (byte) 1), new zzc(k0dVar, (byte) 4), k0dVar.n0(), null, k0dVar.getResourceProvider());
                pl.f3(new xzc(k0dVar, (byte) 3), 1000L);
                return;
        }
    }

    public ze7(k0d k0dVar, String str, boolean z, c cVar, long j) {
        this.d = k0dVar;
        this.e = str;
        this.b = z;
        this.f = cVar;
        this.c = j;
    }
}
