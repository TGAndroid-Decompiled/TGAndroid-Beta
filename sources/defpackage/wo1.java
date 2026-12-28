package defpackage;

import android.content.Context;
import android.util.Base64;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PasskeysActivity;
import org.telegram.ui.Wallet.c;
public final class wo1 implements w7f {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public wo1(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        e T;
        byte b = this.a;
        ezc ezcVar = null;
        int i = this.b;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                yv1 yv1Var = (yv1) obj4;
                yv1Var.getClass();
                nm.h3(new qd7(yv1Var, this.b, (Boolean) obj, (j2d) obj2, (r0e) obj3, (byte) 8));
                return;
            case 1:
                LaunchActivity launchActivity = (LaunchActivity) obj4;
                j66 j66Var = (j66) obj3;
                rad radVar = (rad) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                String str = LaunchActivity.I1;
                if (radVar instanceof sad) {
                    ezcVar = ((sad) radVar).updates;
                    gj7.w1(launchActivity.S).f4(ezcVar, false);
                } else if (radVar instanceof tad) {
                    nm.h3(new j66(launchActivity, (tad) radVar, (byte) 2));
                }
                nm.h3(new qd7(launchActivity, j66Var, tL_error, ezcVar, this.b, (byte) 18));
                return;
            case 2:
                PasskeysActivity passkeysActivity = (PasskeysActivity) obj4;
                uhc uhcVar = (uhc) obj3;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                ArrayList arrayList = passkeysActivity.b;
                if (emb.d(hqb.boolFalse, (TLEnumObject) obj)) {
                    u41.b0(passkeysActivity).f0("FALSE", false);
                    arrayList.add(Utilities.j(i, arrayList.size(), 0), uhcVar);
                    passkeysActivity.a.j3.O(true);
                    return;
                } else if (tL_error2 != null) {
                    u41.b0(passkeysActivity).g0(tL_error2, false);
                    arrayList.add(Utilities.j(i, arrayList.size(), 0), uhcVar);
                    passkeysActivity.a.j3.O(true);
                    return;
                } else {
                    return;
                }
            case 3:
                w7f w7fVar = (w7f) obj4;
                Context context = (Context) obj3;
                z23 z23Var = (z23) obj;
                Throwable th = (Throwable) obj2;
                if (!(th instanceof q23) && !(th instanceof u23)) {
                    if (th instanceof v23) {
                        nm.h3(new q95(w7fVar, (byte) 2));
                        return;
                    } else if (th != null) {
                        tg4.g(th, true);
                        nm.h3(new wu7(w7fVar, th, (byte) 19));
                        return;
                    } else {
                        ?? tLMethod = new TLMethod();
                        try {
                            JSONObject jSONObject = new JSONObject(z23Var.a.getString("androidx.credentials.BUNDLE_KEY_REGISTRATION_RESPONSE_JSON"));
                            ?? tLObject = new TLObject();
                            tLMethod.credential = tLObject;
                            tLObject.id = jSONObject.getString("id");
                            tLMethod.credential.raw_id = jSONObject.getString("rawId");
                            JSONObject jSONObject2 = jSONObject.getJSONObject("response");
                            ?? tLObject2 = new TLObject();
                            ?? tLObject3 = new TLObject();
                            tLObject2.client_data = tLObject3;
                            tLObject3.data = new String(Base64.decode(jSONObject2.getString("clientDataJSON"), 8));
                            tLObject2.attestation_object = Base64.decode(jSONObject2.getString("attestationObject"), 8);
                            StringBuilder sb = new StringBuilder();
                            sb.append("AAGUID: ");
                            byte[] copyOfRange = Arrays.copyOfRange(tLObject2.attestation_object, 67, 83);
                            StringBuilder sb2 = new StringBuilder(copyOfRange.length << 1);
                            int length = copyOfRange.length;
                            for (int i2 = 0; i2 < length; i2++) {
                                sb2.append(String.format("%02x", Byte.valueOf(copyOfRange[i2])));
                            }
                            sb.append(sb2.toString());
                            tg4.b(sb.toString());
                            tLMethod.credential.response = tLObject2;
                            nm.h3(new ua6(context, this.b, (Object) tLMethod, w7fVar, (byte) 18));
                            return;
                        } catch (Exception e) {
                            tg4.g(e, true);
                            nm.h3(new s95(w7fVar, e, (byte) 3));
                            return;
                        }
                    }
                }
                nm.h3(new q95(w7fVar, (byte) 1));
                return;
            case 4:
                d8f d8fVar = (d8f) obj3;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                HashSet hashSet = ((i0f) obj4).L;
                if (tL_textWithEntities != null) {
                    hashSet.remove(Integer.valueOf(i));
                    d8fVar.a(tL_textWithEntities);
                    return;
                } else if (tL_error3 != null) {
                    if ("SUMMARY_FLOOD_PREMIUM".equalsIgnoreCase(tL_error3.text) && (T = LaunchActivity.T()) != null) {
                        n41 K = u41.b0(T).K(2131624228, ki6.M0(2131743780, null), ki6.M0(2131743779, null), new q09(T, (byte) 9));
                        K.j = 5000;
                        K.k(true);
                    }
                    hashSet.remove(Integer.valueOf(i));
                    d8fVar.a(null);
                    return;
                } else {
                    return;
                }
            default:
                hqf hqfVar = (hqf) obj4;
                TL_wallet.card cardVar = (TL_wallet.card) obj3;
                TL_wallet.card cardVar2 = (TL_wallet.card) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                hqfVar.j1 = 0;
                if (cardVar2 != null) {
                    hqf.g0(i, cardVar2);
                    if (!hqfVar.e1) {
                        if (hqfVar.h1) {
                            hqfVar.f1 = cardVar2;
                            hqfVar.g1 = hqf.U(cardVar2);
                            hqfVar.R();
                            return;
                        }
                        hqfVar.d(cardVar2);
                        return;
                    }
                    return;
                }
                if (cardVar != null) {
                    hqf.g0(i, cardVar);
                }
                if (!hqfVar.e1) {
                    if (tL_error4 != null) {
                        u41.b0(hqfVar.a).g0(tL_error4, false);
                        if ("WALLET_NFT_NOT_OWNED".equals(tL_error4.text)) {
                            hqfVar.H1 = true;
                            c.F(i).D().d();
                        }
                    }
                    hqfVar.h1 = false;
                    TL_wallet.card cardVar3 = hqfVar.f1;
                    if (cardVar3 != null) {
                        hqfVar.d(cardVar3);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public wo1(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
