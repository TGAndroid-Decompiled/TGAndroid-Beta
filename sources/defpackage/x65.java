package defpackage;

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Arrays;
import org.json.JSONArray;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.Wallet.c;
public final class x65 implements ihc {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public x65(x75 x75Var, z55 z55Var, r55 r55Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr) {
        this.a = (byte) 3;
        this.b = x75Var;
        this.d = z55Var;
        this.e = r55Var;
        this.f = tonconnectsession;
        this.c = str;
        this.g = bArr;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        TL_wallet.tonConnectSession tonconnectsession;
        CharSequence V;
        int i = 0;
        switch (this.a) {
            case 0:
                x75 x75Var = (x75) this.b;
                a96 a96Var = (a96) this.d;
                String str = (String) this.c;
                String str2 = (String) this.e;
                String str3 = (String) this.f;
                String str4 = (String) this.g;
                TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                x75Var.getClass();
                if (tL_error == null && tonconnectsession2 != null) {
                    ArrayList arrayList = x75Var.d;
                    int size = arrayList.size();
                    while (i < size) {
                        Object obj3 = arrayList.get(i);
                        i++;
                        TL_wallet.tonConnectSession tonconnectsession3 = (TL_wallet.tonConnectSession) obj3;
                        if (tonconnectsession3.id == tonconnectsession2.id && (tonconnectsession3.manifest != null || tonconnectsession3.manifest_error != null || tonconnectsession3.closed || tonconnectsession3.closing)) {
                            tonconnectsession = tonconnectsession3;
                            x75Var.p(tonconnectsession);
                            a96Var.a(new s75(tonconnectsession, str, str2, str3, str4), null);
                            return;
                        }
                    }
                    tonconnectsession = tonconnectsession2;
                    x75Var.p(tonconnectsession);
                    a96Var.a(new s75(tonconnectsession, str, str2, str3, str4), null);
                    return;
                }
                a96Var.a(null, x75.z(tL_error, "createSession"));
                return;
            case 1:
                x75 x75Var2 = (x75) this.b;
                z55 z55Var = (z55) this.d;
                TL_wallet.tonConnectSession tonconnectsession4 = (TL_wallet.tonConnectSession) this.e;
                String str5 = (String) this.c;
                byte[] bArr = (byte[]) this.f;
                s75 s75Var = (s75) this.g;
                r55 r55Var = (r55) obj;
                String str6 = (String) obj2;
                x75Var2.getClass();
                if (str6 == null) {
                    if (r55Var == null) {
                        str6 = "Recovery phrase is unavailable";
                    } else {
                        r55 b = r55Var.b();
                        Utilities.e.c(new ce7(x75Var2, b, tonconnectsession4, str5, bArr, s75Var, new z55(b, z55Var, (byte) 1), (byte) 8));
                        return;
                    }
                }
                z55Var.a(str6);
                return;
            case 2:
                x75 x75Var3 = (x75) this.b;
                tf2 tf2Var = (tf2) this.d;
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) this.e;
                String str7 = (String) this.c;
                byte[] bArr2 = (byte[]) this.f;
                JSONArray jSONArray = (JSONArray) this.g;
                TL_wallet.tonConnectSession tonconnectsession5 = (TL_wallet.tonConnectSession) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                c cVar = x75Var3.b;
                if (tL_error2 == null && tonconnectsession5 != null) {
                    if (tonconnectsession5.id == tL_urlAuthResultRequest.tc_session_id && tL_urlAuthResultRequest.tc_client_id.equals(tonconnectsession5.dapp_client_id) && !tonconnectsession5.closed && !tonconnectsession5.closing && tonconnectsession5.nonce != null && TextUtils.equals(str7, cVar.y()) && Arrays.equals(bArr2, cVar.E())) {
                        cVar.F(true, false, false, new w65(x75Var3, tf2Var, tonconnectsession5, str7, bArr2, jSONArray, tL_urlAuthResultRequest));
                        return;
                    } else {
                        tf2Var.a(null, "Wallet or TON Connect session changed. Open the request again.");
                        return;
                    }
                }
                tf2Var.a(null, x75.z(tL_error2, "createSession"));
                return;
            case 3:
                x75 x75Var4 = (x75) this.b;
                z55 z55Var2 = (z55) this.d;
                r55 r55Var2 = (r55) this.e;
                TL_wallet.tonConnectSession tonconnectsession6 = (TL_wallet.tonConnectSession) this.f;
                String str8 = (String) this.c;
                byte[] bArr3 = (byte[]) this.g;
                TL_wallet.tonConnectNextEventId tonconnectnexteventid = (TL_wallet.tonConnectNextEventId) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                x75Var4.getClass();
                if (tL_error3 == null && tonconnectnexteventid != null) {
                    Utilities.e.c(new ce7(x75Var4, r55Var2, tonconnectsession6, str8, bArr3, tonconnectnexteventid, z55Var2, (byte) 10));
                    return;
                } else {
                    z55Var2.a(x75.z(tL_error3, "getNextEventId"));
                    return;
                }
            case 4:
                k85 k85Var = (k85) this.b;
                int[] iArr = (int[]) this.d;
                c cVar2 = (c) this.c;
                TextView textView = (TextView) this.e;
                w75 w75Var = (w75) this.f;
                po1 po1Var = (po1) this.g;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str9 = (String) obj2;
                if (!k85Var.e && !k85Var.d) {
                    if (wallettransaction != null && wallettransaction.traceSucceeded && !wallettransaction.traceIncomplete) {
                        iArr[0] = 1;
                        SpannableStringBuilder r = c.r(wallettransaction.fee, true);
                        CharSequence q = cVar2.q(wallettransaction.fee, true);
                        if (TextUtils.isEmpty(q)) {
                            V = ue6.V(null, null, 2131742762, r);
                        } else {
                            V = ue6.V(null, null, 2131742761, r, q);
                        }
                        textView.setText(V);
                    } else if (cVar2.A() < w75Var.c) {
                        iArr[0] = 2;
                        textView.setText(ue6.M0(2131742708, null));
                    } else {
                        iArr[0] = 3;
                        textView.setText(ue6.M0(2131742550, null));
                        if (str9 != null) {
                            x75.m("widget preview", str9);
                        }
                    }
                    po1Var.run();
                    return;
                }
                return;
            default:
                tza tzaVar = (tza) this.b;
                TextView textView2 = (TextView) this.c;
                TL_stars.starGiftDepositPayload[] stargiftdepositpayloadArr = (TL_stars.starGiftDepositPayload[]) this.e;
                Runnable[] runnableArr = (Runnable[]) this.f;
                long[] jArr = (long[]) this.g;
                TL_stars.starGiftDepositPayload stargiftdepositpayload = (TL_stars.starGiftDepositPayload) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                if (!((boolean[]) this.d)[0]) {
                    if (stargiftdepositpayload == null) {
                        textView2.setVisibility(8);
                        return;
                    }
                    stargiftdepositpayloadArr[0] = stargiftdepositpayload;
                    if (c.D(tzaVar.a).A() < stargiftdepositpayload.amount) {
                        textView2.setVisibility(8);
                        return;
                    } else {
                        runnableArr[0] = c.D(tzaVar.a).j(stargiftdepositpayload, new td7(textView2, jArr, (byte) 11));
                        return;
                    }
                }
                return;
        }
    }

    public x65(x75 x75Var, Object obj, TLObject tLObject, String str, byte[] bArr, Object obj2, byte b) {
        this.a = b;
        this.b = x75Var;
        this.d = obj;
        this.e = tLObject;
        this.c = str;
        this.f = bArr;
        this.g = obj2;
    }

    public x65(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = obj3;
        this.e = obj4;
        this.f = obj5;
        this.g = obj6;
    }
}
