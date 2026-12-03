package defpackage;

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;
public final class x55 implements iic {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;

    public x55(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        String str;
        switch (this.a) {
            case 0:
                c cVar = (c) this.c;
                l65 l65Var = (l65) this.d;
                iic iicVar = (iic) this.e;
                boolean z = this.b;
                TL_wallet.proofChallenge proofchallenge = (TL_wallet.proofChallenge) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (proofchallenge == null) {
                    l65Var.close();
                    if (tL_error == null) {
                        str = "NULL_ERROR";
                    } else {
                        str = tL_error.text;
                    }
                    iicVar.a(null, str);
                    return;
                }
                int currentTime = ConnectionsManager.getInstance(cVar.a).getCurrentTime();
                StringBuilder sb = new StringBuilder("received proof challenge, expires at ");
                wt2.w(sb, proofchallenge.expires, ", now = ", currentTime, ", expires in ");
                sb.append(proofchallenge.expires - currentTime);
                sb.append("s");
                c.S(sb.toString());
                Utilities.d.c(new z55(cVar, z, l65Var, proofchallenge, currentTime, iicVar));
                return;
            default:
                r85 r85Var = (r85) this.c;
                st stVar = (st) this.d;
                n85 n85Var = (n85) this.e;
                boolean z2 = this.b;
                l65 l65Var2 = (l65) obj;
                String str2 = (String) obj2;
                if (l65Var2 != null && str2 == null) {
                    l65 b = l65Var2.b();
                    t65 t65Var = new t65(b, stVar, (byte) 5);
                    String str3 = n85Var.e;
                    TL_wallet.tonConnectSession tonconnectsession = n85Var.a;
                    if ("sendTransaction".equals(str3) && yg7.s1(r85Var.a).Y3.contains(r85.k(tonconnectsession.id, n85Var.b).concat(".transfer"))) {
                        r85Var.B(n85Var, b, t65Var);
                        return;
                    }
                    j85 j85Var = new j85(r85Var, n85Var, t65Var, z2, b);
                    if (tonconnectsession.closed) {
                        j85Var.a(null);
                        return;
                    }
                    TL_wallet.tonConnectRegisterKey tonconnectregisterkey = new TL_wallet.tonConnectRegisterKey();
                    tonconnectregisterkey.session_id = tonconnectsession.id;
                    tonconnectregisterkey.client_id = tonconnectsession.client_id;
                    r85Var.f.sendRequestTyped(tonconnectregisterkey, new pc((byte) 0), new lv0(t65Var, b, n85Var, j85Var, (byte) 10));
                    return;
                }
                if (str2 == null) {
                    str2 = "Recovery phrase is unavailable";
                }
                stVar.a(str2);
                return;
        }
    }
}
