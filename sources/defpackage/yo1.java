package defpackage;

import android.content.Context;
import android.util.Base64;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import org.json.JSONObject;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PasskeysActivity;
import org.telegram.ui.Wallet.c;
public final class yo1 implements vmc {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;

    public yo1(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        e S;
        byte b = this.a;
        TLRPC.Updates updates = null;
        int i = this.b;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                gw1 gw1Var = (gw1) obj4;
                gw1Var.getClass();
                bm.f3(new de7(gw1Var, this.b, (Boolean) obj, (TLRPC.WebPage) obj2, (TL_account.getWebPagePreview) obj3, (byte) 8));
                return;
            case 1:
                LaunchActivity launchActivity = (LaunchActivity) obj4;
                d86 d86Var = (d86) obj3;
                TLRPC.ChatInviteJoinResult chatInviteJoinResult = (TLRPC.ChatInviteJoinResult) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                String str = LaunchActivity.D1;
                if (chatInviteJoinResult instanceof TLRPC.TL_chatInviteJoinResultOk) {
                    updates = ((TLRPC.TL_chatInviteJoinResultOk) chatInviteJoinResult).updates;
                    oj7.s1(launchActivity.P).Z3(updates, false);
                } else if (chatInviteJoinResult instanceof TLRPC.TL_chatInviteJoinResultWebView) {
                    bm.f3(new uj5(launchActivity, (TLRPC.TL_chatInviteJoinResultWebView) chatInviteJoinResult, (byte) 22));
                }
                bm.f3(new de7(launchActivity, d86Var, tL_error, updates, this.b, (byte) 19));
                return;
            case 2:
                PasskeysActivity passkeysActivity = (PasskeysActivity) obj4;
                TL_account.Passkey passkey = (TL_account.Passkey) obj3;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                ArrayList arrayList = passkeysActivity.b;
                if (((TLRPC.Bool) obj) instanceof TLRPC.TL_boolFalse) {
                    m41.b0(passkeysActivity).f0("FALSE", false);
                    arrayList.add(Utilities.j(i, arrayList.size(), 0), passkey);
                    passkeysActivity.a.h3.O(true);
                    return;
                } else if (tL_error2 != null) {
                    m41.b0(passkeysActivity).g0(tL_error2, false);
                    arrayList.add(Utilities.j(i, arrayList.size(), 0), passkey);
                    passkeysActivity.a.h3.O(true);
                    return;
                } else {
                    return;
                }
            case 3:
                vmc vmcVar = (vmc) obj4;
                Context context = (Context) obj3;
                w33 w33Var = (w33) obj;
                Throwable th = (Throwable) obj2;
                if (!(th instanceof m33) && !(th instanceof q33)) {
                    if (th instanceof r33) {
                        bm.f3(new e85(vmcVar, (byte) 2));
                        return;
                    } else if (th != null) {
                        cg4.g(th, true);
                        bm.f3(new k28(vmcVar, th, (byte) 7));
                        return;
                    } else {
                        TL_account.registerPasskey registerpasskey = new TL_account.registerPasskey();
                        try {
                            JSONObject jSONObject = new JSONObject(w33Var.a.getString("androidx.credentials.BUNDLE_KEY_REGISTRATION_RESPONSE_JSON"));
                            TL_account.inputPasskeyCredentialPublicKey inputpasskeycredentialpublickey = new TL_account.inputPasskeyCredentialPublicKey();
                            registerpasskey.credential = inputpasskeycredentialpublickey;
                            inputpasskeycredentialpublickey.id = jSONObject.getString("id");
                            registerpasskey.credential.raw_id = jSONObject.getString("rawId");
                            JSONObject jSONObject2 = jSONObject.getJSONObject("response");
                            TL_account.inputPasskeyResponseRegister inputpasskeyresponseregister = new TL_account.inputPasskeyResponseRegister();
                            TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
                            inputpasskeyresponseregister.client_data = tL_dataJSON;
                            tL_dataJSON.data = new String(Base64.decode(jSONObject2.getString("clientDataJSON"), 8));
                            inputpasskeyresponseregister.attestation_object = Base64.decode(jSONObject2.getString("attestationObject"), 8);
                            StringBuilder sb = new StringBuilder();
                            sb.append("AAGUID: ");
                            byte[] copyOfRange = Arrays.copyOfRange(inputpasskeyresponseregister.attestation_object, 67, 83);
                            StringBuilder sb2 = new StringBuilder(copyOfRange.length << 1);
                            int length = copyOfRange.length;
                            for (int i2 = 0; i2 < length; i2++) {
                                sb2.append(String.format("%02x", Byte.valueOf(copyOfRange[i2])));
                            }
                            sb.append(sb2.toString());
                            cg4.b(sb.toString());
                            registerpasskey.credential.response = inputpasskeyresponseregister;
                            bm.f3(new qa6(context, this.b, registerpasskey, vmcVar, (byte) 20));
                            return;
                        } catch (Exception e) {
                            cg4.g(e, true);
                            bm.f3(new f85(vmcVar, e, (byte) 3));
                            return;
                        }
                    }
                }
                bm.f3(new e85(vmcVar, (byte) 1));
                return;
            case 4:
                cnc cncVar = (cnc) obj3;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                HashSet hashSet = ((lfc) obj4).H;
                if (tL_textWithEntities != null) {
                    hashSet.remove(Integer.valueOf(i));
                    cncVar.a(tL_textWithEntities);
                    return;
                } else if (tL_error3 != null) {
                    if ("SUMMARY_FLOOD_PREMIUM".equalsIgnoreCase(tL_error3.text) && (S = LaunchActivity.S()) != null) {
                        e41 K = m41.b0(S).K(2131624214, ki6.M0(2131743887, null), ki6.M0(2131743886, null), new k19(S, (byte) 9));
                        K.j = 5000;
                        K.k(true);
                    }
                    hashSet.remove(Integer.valueOf(i));
                    cncVar.a(null);
                    return;
                } else {
                    return;
                }
            default:
                r3d r3dVar = (r3d) obj4;
                TL_wallet.card cardVar = (TL_wallet.card) obj3;
                TL_wallet.card cardVar2 = (TL_wallet.card) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                r3dVar.g1 = 0;
                if (cardVar2 != null) {
                    r3d.g0(i, cardVar2);
                    if (!r3dVar.b1) {
                        if (r3dVar.e1) {
                            r3dVar.c1 = cardVar2;
                            r3dVar.d1 = r3d.U(cardVar2);
                            r3dVar.R();
                            return;
                        }
                        r3dVar.d(cardVar2);
                        return;
                    }
                    return;
                }
                if (cardVar != null) {
                    r3d.g0(i, cardVar);
                }
                if (!r3dVar.b1) {
                    if (tL_error4 != null) {
                        m41.b0(r3dVar.a).g0(tL_error4, false);
                        if ("WALLET_NFT_NOT_OWNED".equals(tL_error4.text)) {
                            r3dVar.E1 = true;
                            c.D(i).B().d();
                        }
                    }
                    r3dVar.e1 = false;
                    TL_wallet.card cardVar3 = r3dVar.c1;
                    if (cardVar3 != null) {
                        r3dVar.d(cardVar3);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public yo1(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
