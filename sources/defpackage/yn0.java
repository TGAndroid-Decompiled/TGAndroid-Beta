package defpackage;

import android.app.Activity;
import android.text.TextUtils;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import org.json.JSONArray;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.UserInfoActivity;
import org.telegram.ui.Wallet.c;
public final class yn0 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;
    public final Object r;

    public yn0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, byte b) {
        this.a = b;
        this.b = obj;
        this.h = obj2;
        this.c = obj3;
        this.d = obj4;
        this.e = obj5;
        this.n = obj6;
        this.f = obj7;
        this.r = obj8;
    }

    @Override
    public final void run() {
        String str;
        byte b = this.a;
        String str2 = "SERVER_ERROR";
        boolean z = true;
        Object obj = this.r;
        Object obj2 = this.f;
        Object obj3 = this.n;
        Object obj4 = this.e;
        Object obj5 = this.d;
        Object obj6 = this.c;
        Object obj7 = this.b;
        Object obj8 = this.h;
        switch (b) {
            case 0:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj7;
                eo0 eo0Var = (eo0) obj8;
                TLObject tLObject = (TLObject) obj6;
                List list = (List) obj5;
                ri0 ri0Var = (ri0) obj4;
                eo0 eo0Var2 = (eo0) obj3;
                e eVar = (e) obj2;
                TLRPC.TL_inputStorePaymentPremiumGiveaway tL_inputStorePaymentPremiumGiveaway = (TLRPC.TL_inputStorePaymentPremiumGiveaway) obj;
                if (tL_error != null) {
                    eo0Var.a(tL_error);
                    return;
                } else if (tLObject != null) {
                    ni0.h().c(((lt8) list.get(0)).c, new mc0(ri0Var, eo0Var2, (byte) 2));
                    ni0.h().h = new pn0(eo0Var, (byte) 1);
                    ni0 h = ni0.h();
                    Activity parentActivity = eVar.getParentActivity();
                    k5 a = k5.a(yfc.t0);
                    t07 t07Var = new t07((byte) 7, false);
                    t07Var.V((lt8) list.get(0));
                    h.k(parentActivity, a, tL_inputStorePaymentPremiumGiveaway, Collections.singletonList(t07Var.u()));
                    return;
                } else {
                    return;
                }
            case 1:
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj7;
                phc phcVar = (phc) obj8;
                TLObject tLObject2 = (TLObject) obj6;
                List list2 = (List) obj5;
                ri0 ri0Var2 = (ri0) obj4;
                phc phcVar2 = (phc) obj3;
                e eVar2 = (e) obj2;
                TLRPC.TL_inputStorePaymentPremiumGiftCode tL_inputStorePaymentPremiumGiftCode = (TLRPC.TL_inputStorePaymentPremiumGiftCode) obj;
                if (tL_error2 != null) {
                    phcVar.a(tL_error2);
                    return;
                } else if (tLObject2 != null) {
                    ni0.h().c(((lt8) list2.get(0)).c, new mc0(ri0Var2, phcVar2, (byte) 1));
                    ni0.h().h = new un0(phcVar, (byte) 2);
                    ni0 h2 = ni0.h();
                    Activity parentActivity2 = eVar2.getParentActivity();
                    k5 a2 = k5.a(yfc.t0);
                    t07 t07Var2 = new t07((byte) 7, false);
                    t07Var2.V((lt8) list2.get(0));
                    h2.k(parentActivity2, a2, tL_inputStorePaymentPremiumGiftCode, Collections.singletonList(t07Var2.u()));
                    return;
                } else {
                    return;
                }
            case 2:
                String[] strArr = (String[]) obj7;
                HorizontalScrollView horizontalScrollView = (HorizontalScrollView) obj8;
                o51 o51Var = (o51) obj6;
                boolean[] zArr = (boolean[]) obj5;
                c cVar = (c) obj4;
                ImageView imageView = (ImageView) obj3;
                vsb vsbVar = (vsb) obj2;
                int[] iArr = (int[]) obj;
                if (TextUtils.isEmpty(strArr[0].trim())) {
                    horizontalScrollView.setVisibility(8);
                    o51Var.setEnabled(false);
                    return;
                }
                boolean z2 = zArr[0];
                String str3 = strArr[0];
                cVar.a(str3, new l82(str3, strArr, imageView, vsbVar, z2, iArr, o51Var, horizontalScrollView, zArr));
                return;
            case 3:
                x75 x75Var = (x75) obj7;
                s75 s75Var = (s75) obj8;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) obj6;
                String str4 = (String) obj5;
                byte[] bArr = (byte[]) obj4;
                String str5 = ((u75) obj3).a;
                z55 z55Var = (z55) obj2;
                r55 r55Var = (r55) obj;
                if (x75Var.c(s75Var, tonconnectsession, str4, bArr) && ((str = s75Var.e.client_id) == null || str5.equalsIgnoreCase(str))) {
                    TL_wallet.tonConnectRegisterKey tonconnectregisterkey = new TL_wallet.tonConnectRegisterKey();
                    tonconnectregisterkey.session_id = tonconnectsession.id;
                    tonconnectregisterkey.client_id = str5;
                    x75Var.f.sendRequestTyped(tonconnectregisterkey, new hc((byte) 0), new w65(x75Var, z55Var, r55Var, tonconnectsession, str4, bArr, s75Var));
                    return;
                }
                z55Var.a("Wallet or TON Connect session changed. Open the request again.");
                return;
            case 4:
                x75 x75Var2 = (x75) obj7;
                r55 r55Var2 = (r55) obj8;
                TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj6;
                String str6 = (String) obj5;
                byte[] bArr2 = (byte[]) obj4;
                s75 s75Var2 = (s75) obj3;
                TL_wallet.tonConnectChallenge tonconnectchallenge = (TL_wallet.tonConnectChallenge) obj2;
                z55 z55Var2 = (z55) obj;
                x75Var2.getClass();
                try {
                    gl.d3(new ce7(x75Var2, s75Var2, tonconnectsession2, str6, bArr2, x75.r(r55Var2, tonconnectsession2, str6, bArr2, s75Var2.a, s75Var2.b, s75Var2.d, tonconnectchallenge, x75Var2.f.getCurrentTime()), z55Var2, (byte) 9));
                    return;
                } catch (Exception e) {
                    gl.d3(new v65(z55Var2, x75.h("prepare connect challenge", e), (byte) 1));
                    return;
                }
            case 5:
                x75 x75Var3 = (x75) obj7;
                r55 r55Var3 = (r55) obj8;
                TL_wallet.tonConnectSession tonconnectsession3 = (TL_wallet.tonConnectSession) obj6;
                String str7 = (String) obj5;
                byte[] bArr3 = (byte[]) obj4;
                JSONArray jSONArray = (JSONArray) obj3;
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) obj2;
                tf2 tf2Var = (tf2) obj;
                x75Var3.getClass();
                try {
                    gl.d3(new u65(x75Var3, str7, bArr3, tonconnectsession3, x75.s(r55Var3, tonconnectsession3, str7, bArr3, jSONArray, tL_urlAuthResultRequest.domain, null, null, x75Var3.f.getCurrentTime()), tf2Var, r55Var3, jSONArray, tL_urlAuthResultRequest));
                    return;
                } catch (Exception e2) {
                    tf2Var.a(null, x75.h("prepare OAuth identity", e2));
                    return;
                }
            case 6:
                String str8 = (String) obj5;
                x75 x75Var4 = ((c) obj8).g;
                a96 a96Var = new a96((i96) obj7, (String) obj, (byte) 1);
                x75Var4.getClass();
                TL_wallet.tonConnectCreateSession tonconnectcreatesession = new TL_wallet.tonConnectCreateSession();
                tonconnectcreatesession.dapp_client_id = (String) obj6;
                tonconnectcreatesession.manifest_url = str8;
                x75Var4.f.sendRequestTyped(tonconnectcreatesession, new hc((byte) 0), new x65(x75Var4, a96Var, (String) obj4, str8, (String) obj3, (String) obj2, (byte) 0));
                return;
            case 7:
                lt7 notificationsController = ((ui7) obj7).getNotificationsController();
                Collection values = ((HashMap) obj).values();
                notificationsController.getMessagesController().j4((ArrayList) obj4, true);
                notificationsController.getMessagesController().c4((ArrayList) obj3, true);
                notificationsController.getMessagesController().g4((ArrayList) obj2);
                lt7.l0.c(new ft7(notificationsController, (ArrayList) obj6, (fl6) obj8, (ArrayList) obj5, values));
                return;
            case 8:
                mq7 mq7Var = (mq7) obj8;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj7;
                TLObject tLObject3 = (TLObject) obj6;
                TLObject tLObject4 = (TLObject) obj5;
                dn1 dn1Var = (dn1) obj4;
                String str9 = (String) obj3;
                ConnectionsManager connectionsManager = (ConnectionsManager) obj2;
                pt1 pt1Var = (pt1) obj;
                mq7Var.getClass();
                if (tL_error3 == null || !"USERNAME_PURCHASE_AVAILABLE".equals(tL_error3.text)) {
                    z = false;
                }
                if (tLObject3 == null && (tL_error3 != null || !(tLObject4 instanceof TLRPC.TL_boolTrue))) {
                    TLRPC.TL_contacts_resolveUsername tL_contacts_resolveUsername = new TLRPC.TL_contacts_resolveUsername();
                    tL_contacts_resolveUsername.username = str9;
                    pt1Var.b = new du2(connectionsManager, connectionsManager.sendRequest(tL_contacts_resolveUsername, new jj1(mq7Var, dn1Var, z, (byte) 10)), (byte) 3);
                    pt1Var.d();
                    return;
                }
                dn1Var.a(tLObject3, Boolean.valueOf(z));
                return;
            case 9:
                TLObject tLObject5 = (TLObject) obj6;
                lt8 lt8Var = (lt8) obj8;
                ri0 ri0Var3 = (ri0) obj4;
                wx4 wx4Var = (wx4) obj3;
                Activity activity = (Activity) obj2;
                TLRPC.TL_inputStorePaymentStarsGift tL_inputStorePaymentStarsGift = (TLRPC.TL_inputStorePaymentStarsGift) obj;
                List list3 = (List) obj5;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj7;
                if (tLObject5 instanceof TLRPC.TL_boolTrue) {
                    ni0.h().c(lt8Var.c, new mc0(ri0Var3, wx4Var, (byte) 4));
                    ni0.h().h = new t0b(wx4Var, (byte) 2);
                    ni0 h3 = ni0.h();
                    k5 a3 = k5.a(yfc.t0);
                    t07 t07Var3 = new t07((byte) 7, false);
                    t07Var3.V((lt8) list3.get(0));
                    h3.k(activity, a3, tL_inputStorePaymentStarsGift, Collections.singletonList(t07Var3.u()));
                    return;
                }
                boolean z3 = tLObject5 instanceof TLRPC.TL_boolFalse;
                Boolean bool = Boolean.FALSE;
                if (z3) {
                    wx4Var.a(bool, "PURCHASE_FORBIDDEN");
                    return;
                }
                if (tL_error4 != null) {
                    str2 = tL_error4.text;
                }
                wx4Var.a(bool, str2);
                return;
            case 10:
                TLObject tLObject6 = (TLObject) obj6;
                lt8 lt8Var2 = (lt8) obj8;
                ri0 ri0Var4 = (ri0) obj4;
                tf2 tf2Var2 = (tf2) obj3;
                Activity activity2 = (Activity) obj2;
                TLRPC.TL_inputStorePaymentStarsGiveaway tL_inputStorePaymentStarsGiveaway = (TLRPC.TL_inputStorePaymentStarsGiveaway) obj;
                List list4 = (List) obj5;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj7;
                if (tLObject6 instanceof TLRPC.TL_boolTrue) {
                    ni0.h().c(lt8Var2.c, new mc0(ri0Var4, tf2Var2, (byte) 5));
                    ni0.h().h = new y0b(tf2Var2, (byte) 3);
                    ni0 h4 = ni0.h();
                    k5 a4 = k5.a(yfc.t0);
                    t07 t07Var4 = new t07((byte) 7, false);
                    t07Var4.V((lt8) list4.get(0));
                    h4.k(activity2, a4, tL_inputStorePaymentStarsGiveaway, Collections.singletonList(t07Var4.u()));
                    return;
                }
                boolean z4 = tLObject6 instanceof TLRPC.TL_boolFalse;
                Boolean bool2 = Boolean.FALSE;
                if (z4) {
                    tf2Var2.a(bool2, "PURCHASE_FORBIDDEN");
                    return;
                }
                if (tL_error5 != null) {
                    str2 = tL_error5.text;
                }
                tf2Var2.a(bool2, str2);
                return;
            default:
                ((UserInfoActivity) obj8).f0((TLRPC.TL_error) obj7, (TLObject) obj6, (TL_account.TL_birthday) obj5, (TLRPC.UserFull) obj4, (TLObject) obj3, (int[]) obj2, (ArrayList) obj);
                return;
        }
    }

    public yn0(Object obj, TLRPC.TL_error tL_error, TLObject tLObject, TLObject tLObject2, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.h = obj;
        this.b = tL_error;
        this.c = tLObject;
        this.d = tLObject2;
        this.e = obj2;
        this.n = obj3;
        this.f = obj4;
        this.r = obj5;
    }

    public yn0(TLObject tLObject, lt8 lt8Var, ri0 ri0Var, ihc ihcVar, Activity activity, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, List list, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.c = tLObject;
        this.h = lt8Var;
        this.e = ri0Var;
        this.n = ihcVar;
        this.f = activity;
        this.r = inputStorePaymentPurpose;
        this.d = list;
        this.b = tL_error;
    }
}
