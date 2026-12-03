package defpackage;

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;
public final class z55 implements jic {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;

    public z55(Object obj, Object obj2, Object obj3, boolean z, byte b) {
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
                n65 n65Var = (n65) this.d;
                jic jicVar = (jic) this.e;
                boolean z = this.b;
                TL_wallet.proofChallenge proofchallenge = (TL_wallet.proofChallenge) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (proofchallenge == null) {
                    n65Var.close();
                    if (tL_error == null) {
                        str = "NULL_ERROR";
                    } else {
                        str = tL_error.text;
                    }
                    jicVar.a(null, str);
                    return;
                }
                int currentTime = ConnectionsManager.getInstance(cVar.a).getCurrentTime();
                StringBuilder sb = new StringBuilder("received proof challenge, expires at ");
                zt2.w(sb, proofchallenge.expires, ", now = ", currentTime, ", expires in ");
                sb.append(proofchallenge.expires - currentTime);
                sb.append("s");
                c.S(sb.toString());
                Utilities.d.b(new b65(cVar, z, n65Var, proofchallenge, currentTime, jicVar));
                return;
            default:
                t85 t85Var = (t85) this.c;
                tt ttVar = (tt) this.d;
                p85 p85Var = (p85) this.e;
                boolean z2 = this.b;
                n65 n65Var2 = (n65) obj;
                String str2 = (String) obj2;
                if (n65Var2 != null && str2 == null) {
                    n65 b = n65Var2.b();
                    v65 v65Var = new v65(b, ttVar, (byte) 5);
                    String str3 = p85Var.e;
                    TL_wallet.tonConnectSession tonconnectsession = p85Var.a;
                    if ("sendTransaction".equals(str3) && ah7.s1(t85Var.a).a4.contains(t85.k(tonconnectsession.id, p85Var.b).concat(".transfer"))) {
                        t85Var.B(p85Var, b, v65Var);
                        return;
                    }
                    l85 l85Var = new l85(t85Var, p85Var, v65Var, z2, b);
                    if (tonconnectsession.closed) {
                        l85Var.a(null);
                        return;
                    }
                    TL_wallet.tonConnectRegisterKey tonconnectregisterkey = new TL_wallet.tonConnectRegisterKey();
                    tonconnectregisterkey.session_id = tonconnectsession.id;
                    tonconnectregisterkey.client_id = tonconnectsession.client_id;
                    t85Var.f.sendRequestTyped(tonconnectregisterkey, new qc((byte) 0), new mv0(v65Var, b, p85Var, l85Var, (byte) 10));
                    return;
                }
                if (str2 == null) {
                    str2 = "Recovery phrase is unavailable";
                }
                ttVar.a(str2);
                return;
        }
    }
}
