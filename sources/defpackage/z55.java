package defpackage;

import org.json.JSONArray;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
public final class z55 implements ggc {
    public final byte a = 1;
    public final a75 b;
    public final TL_wallet.tonConnectSession c;
    public final String d;
    public final byte[] e;
    public final Object f;
    public final Object g;
    public final Object h;

    public z55(a75 a75Var, af2 af2Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, JSONArray jSONArray, TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest) {
        this.b = a75Var;
        this.f = af2Var;
        this.c = tonconnectsession;
        this.d = str;
        this.e = bArr;
        this.g = jSONArray;
        this.h = tL_urlAuthResultRequest;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        a75 a75Var = this.b;
        switch (b) {
            case 0:
                c55 c55Var = (c55) this.f;
                u45 u45Var = (u45) this.g;
                TL_wallet.tonConnectSession tonconnectsession = this.c;
                String str = this.d;
                byte[] bArr = this.e;
                v65 v65Var = (v65) this.h;
                TL_wallet.tonConnectChallenge tonconnectchallenge = (TL_wallet.tonConnectChallenge) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                a75Var.getClass();
                if (tL_error == null && tonconnectchallenge != null) {
                    Utilities.e.c(new nn0(a75Var, u45Var, tonconnectsession, str, bArr, v65Var, tonconnectchallenge, c55Var, (byte) 4));
                    return;
                } else {
                    c55Var.a(a75.z(tL_error, "registerKey"));
                    return;
                }
            default:
                af2 af2Var = (af2) this.f;
                TL_wallet.tonConnectSession tonconnectsession2 = this.c;
                String str2 = this.d;
                byte[] bArr2 = this.e;
                JSONArray jSONArray = (JSONArray) this.g;
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) this.h;
                u45 u45Var2 = (u45) obj;
                String str3 = (String) obj2;
                a75Var.getClass();
                if (str3 == null && u45Var2 != null) {
                    u45 b2 = u45Var2.b();
                    Utilities.e.c(new nn0(a75Var, b2, tonconnectsession2, str2, bArr2, jSONArray, tL_urlAuthResultRequest, new af2(b2, af2Var, (byte) 23), (byte) 5));
                    return;
                }
                if (str3 == null) {
                    str3 = "Recovery phrase is unavailable";
                }
                af2Var.a(null, str3);
                return;
        }
    }

    public z55(a75 a75Var, c55 c55Var, u45 u45Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr, v65 v65Var) {
        this.b = a75Var;
        this.f = c55Var;
        this.g = u45Var;
        this.c = tonconnectsession;
        this.d = str;
        this.e = bArr;
        this.h = v65Var;
    }
}
