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
public final class x45 implements zec {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public x45(x55 x55Var, s45 s45Var, z35 z35Var, TL_wallet.tonConnectSession tonconnectsession, String str, byte[] bArr) {
        this.a = (byte) 3;
        this.b = x55Var;
        this.d = s45Var;
        this.e = z35Var;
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
                x55 x55Var = (x55) this.b;
                a76 a76Var = (a76) this.d;
                String str = (String) this.c;
                String str2 = (String) this.e;
                String str3 = (String) this.f;
                String str4 = (String) this.g;
                TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                x55Var.getClass();
                if (tL_error == null && tonconnectsession2 != null) {
                    ArrayList arrayList = x55Var.d;
                    int size = arrayList.size();
                    while (i < size) {
                        Object obj3 = arrayList.get(i);
                        i++;
                        TL_wallet.tonConnectSession tonconnectsession3 = (TL_wallet.tonConnectSession) obj3;
                        if (tonconnectsession3.id == tonconnectsession2.id && (tonconnectsession3.manifest != null || tonconnectsession3.manifest_error != null || tonconnectsession3.closed || tonconnectsession3.closing)) {
                            tonconnectsession = tonconnectsession3;
                            x55Var.p(tonconnectsession);
                            a76Var.a(new s55(tonconnectsession, str, str2, str3, str4), null);
                            return;
                        }
                    }
                    tonconnectsession = tonconnectsession2;
                    x55Var.p(tonconnectsession);
                    a76Var.a(new s55(tonconnectsession, str, str2, str3, str4), null);
                    return;
                }
                a76Var.a(null, x55.z(tL_error, "createSession"));
                return;
            case 1:
                x55 x55Var2 = (x55) this.b;
                s45 s45Var = (s45) this.d;
                TL_wallet.tonConnectSession tonconnectsession4 = (TL_wallet.tonConnectSession) this.e;
                String str5 = (String) this.c;
                byte[] bArr = (byte[]) this.f;
                s55 s55Var = (s55) this.g;
                z35 z35Var = (z35) obj;
                String str6 = (String) obj2;
                x55Var2.getClass();
                if (str6 == null) {
                    if (z35Var == null) {
                        str6 = "Recovery phrase is unavailable";
                    } else {
                        z35 b = z35Var.b();
                        Utilities.e.c(new zb7(x55Var2, b, tonconnectsession4, str5, bArr, s55Var, new s45(b, s45Var, (byte) 0), (byte) 8));
                        return;
                    }
                }
                s45Var.a(str6);
                return;
            case 2:
                x55 x55Var3 = (x55) this.b;
                ze2 ze2Var = (ze2) this.d;
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) this.e;
                String str7 = (String) this.c;
                byte[] bArr2 = (byte[]) this.f;
                JSONArray jSONArray = (JSONArray) this.g;
                TL_wallet.tonConnectSession tonconnectsession5 = (TL_wallet.tonConnectSession) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                c cVar = x55Var3.b;
                if (tL_error2 == null && tonconnectsession5 != null) {
                    if (tonconnectsession5.id == tL_urlAuthResultRequest.tc_session_id && tL_urlAuthResultRequest.tc_client_id.equals(tonconnectsession5.dapp_client_id) && !tonconnectsession5.closed && !tonconnectsession5.closing && tonconnectsession5.nonce != null && TextUtils.equals(str7, cVar.x()) && Arrays.equals(bArr2, cVar.D())) {
                        cVar.E(true, false, false, new w45(x55Var3, ze2Var, tonconnectsession5, str7, bArr2, jSONArray, tL_urlAuthResultRequest));
                        return;
                    } else {
                        ze2Var.a(null, "Wallet or TON Connect session changed. Open the request again.");
                        return;
                    }
                }
                ze2Var.a(null, x55.z(tL_error2, "createSession"));
                return;
            case 3:
                x55 x55Var4 = (x55) this.b;
                s45 s45Var2 = (s45) this.d;
                z35 z35Var2 = (z35) this.e;
                TL_wallet.tonConnectSession tonconnectsession6 = (TL_wallet.tonConnectSession) this.f;
                String str8 = (String) this.c;
                byte[] bArr3 = (byte[]) this.g;
                TL_wallet.tonConnectNextEventId tonconnectnexteventid = (TL_wallet.tonConnectNextEventId) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                x55Var4.getClass();
                if (tL_error3 == null && tonconnectnexteventid != null) {
                    Utilities.e.c(new zb7(x55Var4, z35Var2, tonconnectsession6, str8, bArr3, tonconnectnexteventid, s45Var2, (byte) 10));
                    return;
                } else {
                    s45Var2.a(x55.z(tL_error3, "getNextEventId"));
                    return;
                }
            case 4:
                k65 k65Var = (k65) this.b;
                int[] iArr = (int[]) this.d;
                c cVar2 = (c) this.c;
                TextView textView = (TextView) this.e;
                w55 w55Var = (w55) this.f;
                co1 co1Var = (co1) this.g;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str9 = (String) obj2;
                if (!k65Var.e && !k65Var.d) {
                    if (wallettransaction != null && wallettransaction.traceSucceeded && !wallettransaction.traceIncomplete) {
                        iArr[0] = 1;
                        SpannableStringBuilder r = c.r(wallettransaction.fee, true);
                        CharSequence q = cVar2.q(wallettransaction.fee, true);
                        if (TextUtils.isEmpty(q)) {
                            V = sc6.V(null, null, 2131742762, r);
                        } else {
                            V = sc6.V(null, null, 2131742761, r, q);
                        }
                        textView.setText(V);
                    } else if (cVar2.z() < w55Var.c) {
                        iArr[0] = 2;
                        textView.setText(sc6.M0(2131742708, null));
                    } else {
                        iArr[0] = 3;
                        textView.setText(sc6.M0(2131742609, null));
                        if (str9 != null) {
                            x55.m("widget preview", str9);
                        }
                    }
                    co1Var.run();
                    return;
                }
                return;
            default:
                kxa kxaVar = (kxa) this.b;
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
                    if (c.C(kxaVar.a).z() < stargiftdepositpayload.amount) {
                        textView2.setVisibility(8);
                        return;
                    } else {
                        runnableArr[0] = c.C(kxaVar.a).j(stargiftdepositpayload, new qb7(textView2, jArr, (byte) 10));
                        return;
                    }
                }
                return;
        }
    }

    public x45(x55 x55Var, Object obj, TLObject tLObject, String str, byte[] bArr, Object obj2, byte b) {
        this.a = b;
        this.b = x55Var;
        this.d = obj;
        this.e = tLObject;
        this.c = str;
        this.f = bArr;
        this.g = obj2;
    }

    public x45(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = obj3;
        this.e = obj4;
        this.f = obj5;
        this.g = obj6;
    }
}
