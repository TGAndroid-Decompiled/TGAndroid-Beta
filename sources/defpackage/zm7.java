package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.c;
public final class zm7 implements rvc {
    public final byte a = 0;
    public final boolean b;
    public final long c;
    public final r18 d;
    public final Object e;
    public final Object f;

    public zm7(ep7 ep7Var, long j, e eVar, TLRPC.TL_messages_editChatDefaultBannedRights tL_messages_editChatDefaultBannedRights, boolean z) {
        this.d = ep7Var;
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
        r18 r18Var = this.d;
        switch (b) {
            case 0:
                ep7 ep7Var = (ep7) r18Var;
                e eVar = (e) obj4;
                TLRPC.TL_messages_editChatDefaultBannedRights tL_messages_editChatDefaultBannedRights = (TLRPC.TL_messages_editChatDefaultBannedRights) obj3;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error == null) {
                    ep7Var.getClass();
                    cm.g3(new bk7(ep7Var, this.c, (byte) 20), 1000L);
                    return;
                }
                ek.c0(ep7Var.currentAccount, tL_error, eVar, tL_messages_editChatDefaultBannedRights, Boolean.valueOf(z));
                return;
            default:
                ffd ffdVar = (ffd) r18Var;
                String str = (String) obj4;
                c cVar = (c) obj3;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str2 = (String) obj2;
                if (str2 != null) {
                    ffdVar.h0.setLoading(false);
                    d51.b0(ffdVar).f0(str2, false);
                    return;
                }
                wallettransaction.peer = c.h(ffdVar.f, ffdVar.h, ffdVar.n);
                wallettransaction.comment = str;
                wallettransaction.comment_encrypted = z;
                wallettransaction.date = ffdVar.getConnectionsManager().getCurrentTime();
                cm.w1(ffdVar.L);
                vbd.T0(ffdVar.getParentActivity(), ffdVar.getCurrentAccount(), wallettransaction, new xed(ffdVar, cVar, this.c, (byte) 1), new ved(ffdVar, (byte) 4), ffdVar.u0(), null, ffdVar.getResourceProvider());
                cm.g3(new ted(ffdVar, (byte) 3), 1000L);
                return;
        }
    }

    public zm7(ffd ffdVar, String str, boolean z, c cVar, long j) {
        this.d = ffdVar;
        this.e = str;
        this.b = z;
        this.f = cVar;
        this.c = j;
    }
}
