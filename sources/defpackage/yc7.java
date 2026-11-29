package defpackage;

import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Wallet.c;
public final class yc7 implements kfc {
    public final byte a = 1;
    public final boolean b;
    public final long c;
    public final kp7 d;
    public final Object e;
    public final Object f;

    public yc7(ye7 ye7Var, long j, e eVar, TLRPC.TL_messages_editChatDefaultBannedRights tL_messages_editChatDefaultBannedRights, boolean z) {
        this.d = ye7Var;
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
        kp7 kp7Var = this.d;
        switch (b) {
            case 0:
                ye7 ye7Var = (ye7) kp7Var;
                e eVar = (e) obj4;
                TLRPC.TL_messages_editChatDefaultBannedRights tL_messages_editChatDefaultBannedRights = (TLRPC.TL_messages_editChatDefaultBannedRights) obj3;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error == null) {
                    ye7Var.getClass();
                    hm.d3(new w97(ye7Var, this.c, (byte) 18), 1000L);
                    return;
                }
                jk.c0(ye7Var.currentAccount, tL_error, eVar, tL_messages_editChatDefaultBannedRights, Boolean.valueOf(z));
                return;
            default:
                jxc jxcVar = (jxc) kp7Var;
                String str = (String) obj4;
                c cVar = (c) obj3;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str2 = (String) obj2;
                if (str2 != null) {
                    jxcVar.e0.setLoading(false);
                    d41.b0(jxcVar).f0(str2, false);
                    return;
                }
                wallettransaction.peer = c.h(jxcVar.f, jxcVar.h, jxcVar.n);
                wallettransaction.comment = str;
                wallettransaction.comment_encrypted = z;
                wallettransaction.date = jxcVar.getConnectionsManager().getCurrentTime();
                hm.t1(jxcVar.I);
                ytc.I0(jxcVar.getParentActivity(), jxcVar.getCurrentAccount(), wallettransaction, new bxc(jxcVar, cVar, this.c, (byte) 1), new zwc(jxcVar, (byte) 4), jxcVar.n0(), null, jxcVar.getResourceProvider());
                hm.d3(new xwc(jxcVar, (byte) 3), 1000L);
                return;
        }
    }

    public yc7(jxc jxcVar, String str, boolean z, c cVar, long j) {
        this.d = jxcVar;
        this.e = str;
        this.b = z;
        this.f = cVar;
        this.c = j;
    }
}
