package defpackage;

import org.json.JSONArray;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
public final class w65 implements ihc {
    public final byte a = 1;
    public final x75 b;
    public final TL_wallet.tonConnectSession c;
    public final String d;
    public final byte[] e;
    public final Object f;
    public final Object g;
    public final Object h;

    public w65(x75 x75Var, tf2 tf2Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, JSONArray jSONArray, TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest) {
        this.b = x75Var;
        this.f = tf2Var;
        this.c = tonconnectsession;
        this.d = str;
        this.e = bArr;
        this.g = jSONArray;
        this.h = tL_urlAuthResultRequest;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        x75 x75Var = this.b;
        switch (b) {
            case 0:
                z55 z55Var = (z55) this.f;
                r55 r55Var = (r55) this.g;
                TL_wallet.tonConnectSession tonconnectsession = this.c;
                String str = this.d;
                byte[] bArr = this.e;
                s75 s75Var = (s75) this.h;
                TL_wallet.tonConnectChallenge tonconnectchallenge = (TL_wallet.tonConnectChallenge) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                x75Var.getClass();
                if (tL_error == null && tonconnectchallenge != null) {
                    Utilities.e.c(new yn0(x75Var, r55Var, tonconnectsession, str, bArr, s75Var, tonconnectchallenge, z55Var, (byte) 4));
                    return;
                } else {
                    z55Var.a(x75.z(tL_error, "registerKey"));
                    return;
                }
            default:
                tf2 tf2Var = (tf2) this.f;
                TL_wallet.tonConnectSession tonconnectsession2 = this.c;
                String str2 = this.d;
                byte[] bArr2 = this.e;
                JSONArray jSONArray = (JSONArray) this.g;
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) this.h;
                r55 r55Var2 = (r55) obj;
                String str3 = (String) obj2;
                x75Var.getClass();
                if (str3 == null && r55Var2 != null) {
                    r55 b2 = r55Var2.b();
                    Utilities.e.c(new yn0(x75Var, b2, tonconnectsession2, str2, bArr2, jSONArray, tL_urlAuthResultRequest, new tf2(b2, tf2Var, (byte) 23), (byte) 5));
                    return;
                }
                if (str3 == null) {
                    str3 = "Recovery phrase is unavailable";
                }
                tf2Var.a(null, str3);
                return;
        }
    }

    public w65(x75 x75Var, z55 z55Var, r55 r55Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, s75 s75Var) {
        this.b = x75Var;
        this.f = z55Var;
        this.g = r55Var;
        this.c = tonconnectsession;
        this.d = str;
        this.e = bArr;
        this.h = s75Var;
    }
}
