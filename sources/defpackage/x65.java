package defpackage;

import org.json.JSONArray;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
public final class x65 implements lhc {
    public final byte a = 0;
    public final y75 b;
    public final TL_wallet.tonConnectSession c;
    public final String d;
    public final byte[] e;
    public final Object f;
    public final Object g;
    public final Object h;

    public x65(y75 y75Var, tf2 tf2Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, JSONArray jSONArray, TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest) {
        this.b = y75Var;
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
        y75 y75Var = this.b;
        switch (b) {
            case 0:
                a65 a65Var = (a65) this.f;
                s55 s55Var = (s55) this.g;
                TL_wallet.tonConnectSession tonconnectsession = this.c;
                String str = this.d;
                byte[] bArr = this.e;
                t75 t75Var = (t75) this.h;
                TL_wallet.tonConnectChallenge tonconnectchallenge = (TL_wallet.tonConnectChallenge) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                y75Var.getClass();
                if (tL_error == null && tonconnectchallenge != null) {
                    Utilities.e.c(new yn0(y75Var, s55Var, tonconnectsession, str, bArr, t75Var, tonconnectchallenge, a65Var, (byte) 4));
                    return;
                } else {
                    a65Var.a(y75.z(tL_error, "registerKey"));
                    return;
                }
            default:
                tf2 tf2Var = (tf2) this.f;
                TL_wallet.tonConnectSession tonconnectsession2 = this.c;
                String str2 = this.d;
                byte[] bArr2 = this.e;
                JSONArray jSONArray = (JSONArray) this.g;
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) this.h;
                s55 s55Var2 = (s55) obj;
                String str3 = (String) obj2;
                y75Var.getClass();
                if (str3 == null && s55Var2 != null) {
                    s55 b2 = s55Var2.b();
                    Utilities.e.c(new yn0(y75Var, b2, tonconnectsession2, str2, bArr2, jSONArray, tL_urlAuthResultRequest, new tf2(b2, tf2Var, (byte) 23), (byte) 5));
                    return;
                }
                if (str3 == null) {
                    str3 = "Recovery phrase is unavailable";
                }
                tf2Var.a(null, str3);
                return;
        }
    }

    public x65(y75 y75Var, a65 a65Var, s55 s55Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, t75 t75Var) {
        this.b = y75Var;
        this.f = a65Var;
        this.g = s55Var;
        this.c = tonconnectsession;
        this.d = str;
        this.e = bArr;
        this.h = t75Var;
    }
}
