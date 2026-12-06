package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;
public final class w85 implements fkc {
    public final byte a;
    public final h95 b;
    public final long c;
    public final int d;
    public final Object e;

    public w85(h95 h95Var, Object obj, long j, int i, byte b) {
        this.a = b;
        this.b = h95Var;
        this.e = obj;
        this.c = j;
        this.d = i;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        final long j;
        final int i;
        final TL_wallet.tonConnectRequest tonconnectrequest;
        TL_wallet.tonConnectSession tonconnectsession;
        byte b = this.a;
        Object obj3 = this.e;
        switch (b) {
            case 0:
                final n85 n85Var = (n85) obj3;
                final TL_wallet.tonConnectPending tonconnectpending = (TL_wallet.tonConnectPending) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                final h95 h95Var = this.b;
                c cVar = h95Var.b;
                byte[] bArr = null;
                if (tL_error == null && tonconnectpending != null) {
                    ArrayList<TL_wallet.tonConnectRequest> arrayList = tonconnectpending.requests;
                    int size = arrayList.size();
                    int i2 = 0;
                    while (true) {
                        j = this.c;
                        i = this.d;
                        if (i2 < size) {
                            TL_wallet.tonConnectRequest tonconnectrequest2 = arrayList.get(i2);
                            i2++;
                            TL_wallet.tonConnectRequest tonconnectrequest3 = tonconnectrequest2;
                            if (tonconnectrequest3.session_id == j && tonconnectrequest3.msg_id == i) {
                                tonconnectrequest = tonconnectrequest3;
                            }
                        } else {
                            tonconnectrequest = null;
                        }
                    }
                    if (tonconnectrequest != null && (tonconnectsession = tonconnectpending.session) != null && tonconnectsession.id == j && tonconnectrequest.expires > h95Var.f.getCurrentTime()) {
                        final String y = cVar.y();
                        if (cVar.E() != null) {
                            bArr = (byte[]) cVar.E().clone();
                        }
                        final byte[] bArr2 = bArr;
                        cVar.F(true, false, false, new fkc() {
                            @Override
                            public final void a(Object obj4, Object obj5) {
                                h95 h95Var2 = h95.this;
                                n85 n85Var2 = n85Var;
                                TL_wallet.tonConnectPending tonconnectpending2 = tonconnectpending;
                                TL_wallet.tonConnectRequest tonconnectrequest4 = tonconnectrequest;
                                String str = y;
                                byte[] bArr3 = bArr2;
                                long j2 = j;
                                int i3 = i;
                                b75 b75Var = (b75) obj4;
                                String str2 = (String) obj5;
                                h95Var2.getClass();
                                if (b75Var != null && str2 == null) {
                                    b75 b2 = b75Var.b();
                                    Utilities.e.b(new ht0(h95Var2, tonconnectpending2, tonconnectrequest4, b2, str, bArr3, new lg2(b2, n85Var2, (byte) 24), j2, i3));
                                    return;
                                }
                                h95Var2.h = false;
                                if (str2 == null) {
                                    str2 = "Recovery phrase is unavailable";
                                }
                                n85Var2.a(null, str2);
                            }
                        });
                        return;
                    }
                    h95Var.h = false;
                    n85Var.a(null, "This request has expired or has already been answered");
                    return;
                }
                h95Var.h = false;
                n85Var.a(null, h95.z(tL_error, "getPending"));
                return;
            default:
                mkc mkcVar = (mkc) obj3;
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (tL_error2 == null && (bool instanceof TLRPC.TL_boolTrue)) {
                    this.b.d(this.d, this.c, mkcVar);
                    return;
                } else {
                    mkcVar.a(h95.z(tL_error2, "closeSession"));
                    return;
                }
        }
    }
}
