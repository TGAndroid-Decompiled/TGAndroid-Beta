package defpackage;

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;
public final class y55 implements jic {
    public final byte a;
    public final boolean b;
    public final Object c;
    public final Object d;
    public final Object e;

    public y55(Object obj, Object obj2, Object obj3, boolean z, byte b) {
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
                m65 m65Var = (m65) this.d;
                jic jicVar = (jic) this.e;
                boolean z = this.b;
                TL_wallet.proofChallenge proofchallenge = (TL_wallet.proofChallenge) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (proofchallenge == null) {
                    m65Var.close();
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
                wt2.w(sb, proofchallenge.expires, ", now = ", currentTime, ", expires in ");
                sb.append(proofchallenge.expires - currentTime);
                sb.append("s");
                c.S(sb.toString());
                Utilities.d.c(new a65(cVar, z, m65Var, proofchallenge, currentTime, jicVar));
                return;
            default:
                s85 s85Var = (s85) this.c;
                st stVar = (st) this.d;
                o85 o85Var = (o85) this.e;
                boolean z2 = this.b;
                m65 m65Var2 = (m65) obj;
                String str2 = (String) obj2;
                if (m65Var2 != null && str2 == null) {
                    m65 b = m65Var2.b();
                    u65 u65Var = new u65(b, stVar, (byte) 5);
                    String str3 = o85Var.e;
                    TL_wallet.tonConnectSession tonconnectsession = o85Var.a;
                    if ("sendTransaction".equals(str3) && zg7.s1(s85Var.a).Y3.contains(s85.k(tonconnectsession.id, o85Var.b).concat(".transfer"))) {
                        s85Var.B(o85Var, b, u65Var);
                        return;
                    }
                    k85 k85Var = new k85(s85Var, o85Var, u65Var, z2, b);
                    if (tonconnectsession.closed) {
                        k85Var.a(null);
                        return;
                    }
                    TL_wallet.tonConnectRegisterKey tonconnectregisterkey = new TL_wallet.tonConnectRegisterKey();
                    tonconnectregisterkey.session_id = tonconnectsession.id;
                    tonconnectregisterkey.client_id = tonconnectsession.client_id;
                    s85Var.f.sendRequestTyped(tonconnectregisterkey, new pc((byte) 0), new lv0(u65Var, b, o85Var, k85Var, (byte) 10));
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
