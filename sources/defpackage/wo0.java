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
public final class wo0 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;
    public final Object n;
    public final Object r;

    public wo0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, byte b) {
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
                cp0 cp0Var = (cp0) obj8;
                TLObject tLObject = (TLObject) obj6;
                List list = (List) obj5;
                qj0 qj0Var = (qj0) obj4;
                cp0 cp0Var2 = (cp0) obj3;
                e eVar = (e) obj2;
                TLRPC.TL_inputStorePaymentPremiumGiveaway tL_inputStorePaymentPremiumGiveaway = (TLRPC.TL_inputStorePaymentPremiumGiveaway) obj;
                if (tL_error != null) {
                    cp0Var.a(tL_error);
                    return;
                } else if (tLObject != null) {
                    mj0.h().c(((ux8) list.get(0)).c, new ld0(qj0Var, cp0Var2, (byte) 2));
                    mj0.h().h = new no0(cp0Var, (byte) 1);
                    mj0 h = mj0.h();
                    Activity parentActivity = eVar.getParentActivity();
                    k5 a = k5.a(ilc.t0);
                    x37 x37Var = new x37((byte) 7, false);
                    x37Var.T((ux8) list.get(0));
                    h.k(parentActivity, a, tL_inputStorePaymentPremiumGiveaway, Collections.singletonList(x37Var.h()));
                    return;
                } else {
                    return;
                }
            case 1:
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj7;
                cnc cncVar = (cnc) obj8;
                TLObject tLObject2 = (TLObject) obj6;
                List list2 = (List) obj5;
                qj0 qj0Var2 = (qj0) obj4;
                cnc cncVar2 = (cnc) obj3;
                e eVar2 = (e) obj2;
                TLRPC.TL_inputStorePaymentPremiumGiftCode tL_inputStorePaymentPremiumGiftCode = (TLRPC.TL_inputStorePaymentPremiumGiftCode) obj;
                if (tL_error2 != null) {
                    cncVar.a(tL_error2);
                    return;
                } else if (tLObject2 != null) {
                    mj0.h().c(((ux8) list2.get(0)).c, new ld0(qj0Var2, cncVar2, (byte) 1));
                    mj0.h().h = new so0(cncVar, (byte) 2);
                    mj0 h2 = mj0.h();
                    Activity parentActivity2 = eVar2.getParentActivity();
                    k5 a2 = k5.a(ilc.t0);
                    x37 x37Var2 = new x37((byte) 7, false);
                    x37Var2.T((ux8) list2.get(0));
                    h2.k(parentActivity2, a2, tL_inputStorePaymentPremiumGiftCode, Collections.singletonList(x37Var2.h()));
                    return;
                } else {
                    return;
                }
            case 2:
                String[] strArr = (String[]) obj7;
                HorizontalScrollView horizontalScrollView = (HorizontalScrollView) obj8;
                o61 o61Var = (o61) obj6;
                boolean[] zArr = (boolean[]) obj5;
                c cVar = (c) obj4;
                ImageView imageView = (ImageView) obj3;
                cyb cybVar = (cyb) obj2;
                int[] iArr = (int[]) obj;
                if (TextUtils.isEmpty(strArr[0].trim())) {
                    horizontalScrollView.setVisibility(8);
                    o61Var.setEnabled(false);
                    return;
                }
                boolean z2 = zArr[0];
                String str3 = strArr[0];
                cVar.a(str3, new f92(str3, strArr, imageView, cybVar, z2, iArr, o61Var, horizontalScrollView, zArr));
                return;
            case 3:
                ib5 ib5Var = (ib5) obj7;
                db5 db5Var = (db5) obj8;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) obj6;
                String str4 = (String) obj5;
                byte[] bArr = (byte[]) obj4;
                String str5 = ((fb5) obj3).a;
                o85 o85Var = (o85) obj2;
                b95 b95Var = (b95) obj;
                if (ib5Var.c(db5Var, tonconnectsession, str4, bArr) && ((str = db5Var.e.client_id) == null || str5.equalsIgnoreCase(str))) {
                    TL_wallet.tonConnectRegisterKey tonconnectregisterkey = new TL_wallet.tonConnectRegisterKey();
                    tonconnectregisterkey.session_id = tonconnectsession.id;
                    tonconnectregisterkey.client_id = str5;
                    ib5Var.f.sendRequestTyped(tonconnectregisterkey, new tc((byte) 0), new ga5(ib5Var, o85Var, b95Var, tonconnectsession, str4, bArr, db5Var));
                    return;
                }
                o85Var.a("Wallet or TON Connect session changed. Open the request again.");
                return;
            case 4:
                ib5 ib5Var2 = (ib5) obj7;
                b95 b95Var2 = (b95) obj8;
                TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj6;
                String str6 = (String) obj5;
                byte[] bArr2 = (byte[]) obj4;
                db5 db5Var2 = (db5) obj3;
                TL_wallet.tonConnectChallenge tonconnectchallenge = (TL_wallet.tonConnectChallenge) obj2;
                o85 o85Var2 = (o85) obj;
                ib5Var2.getClass();
                try {
                    bm.f3(new hh7(ib5Var2, db5Var2, tonconnectsession2, str6, bArr2, ib5.r(b95Var2, tonconnectsession2, str6, bArr2, db5Var2.a, db5Var2.b, db5Var2.d, tonconnectchallenge, ib5Var2.f.getCurrentTime()), o85Var2, (byte) 9));
                    return;
                } catch (Exception e) {
                    bm.f3(new fa5(o85Var2, ib5.h("prepare connect challenge", e), (byte) 1));
                    return;
                }
            case 5:
                ib5 ib5Var3 = (ib5) obj7;
                b95 b95Var3 = (b95) obj8;
                TL_wallet.tonConnectSession tonconnectsession3 = (TL_wallet.tonConnectSession) obj6;
                String str7 = (String) obj5;
                byte[] bArr3 = (byte[]) obj4;
                JSONArray jSONArray = (JSONArray) obj3;
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) obj2;
                xg2 xg2Var = (xg2) obj;
                ib5Var3.getClass();
                try {
                    bm.f3(new ea5(ib5Var3, str7, bArr3, tonconnectsession3, ib5.s(b95Var3, tonconnectsession3, str7, bArr3, jSONArray, tL_urlAuthResultRequest.domain, null, null, ib5Var3.f.getCurrentTime()), xg2Var, b95Var3, jSONArray, tL_urlAuthResultRequest));
                    return;
                } catch (Exception e2) {
                    xg2Var.a(null, ib5.h("prepare OAuth identity", e2));
                    return;
                }
            case 6:
                String str8 = (String) obj5;
                ib5 ib5Var4 = ((c) obj8).g;
                rc6 rc6Var = new rc6((xc6) obj7, (String) obj, (byte) 1);
                ib5Var4.getClass();
                TL_wallet.tonConnectCreateSession tonconnectcreatesession = new TL_wallet.tonConnectCreateSession();
                tonconnectcreatesession.dapp_client_id = (String) obj6;
                tonconnectcreatesession.manifest_url = str8;
                ib5Var4.f.sendRequestTyped(tonconnectcreatesession, new tc((byte) 0), new ha5(ib5Var4, rc6Var, (String) obj4, str8, (String) obj3, (String) obj2, (byte) 0));
                return;
            case 7:
                sx7 notificationsController = ((cm7) obj7).getNotificationsController();
                Collection values = ((HashMap) obj).values();
                notificationsController.getMessagesController().k4((ArrayList) obj4, true);
                notificationsController.getMessagesController().d4((ArrayList) obj3, true);
                notificationsController.getMessagesController().h4((ArrayList) obj2);
                sx7.l0.b(new o25(notificationsController, (ArrayList) obj6, (wo6) obj8, (ArrayList) obj5, values, (byte) 29));
                return;
            case 8:
                eu7 eu7Var = (eu7) obj8;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj7;
                TLObject tLObject3 = (TLObject) obj6;
                TLObject tLObject4 = (TLObject) obj5;
                xn1 xn1Var = (xn1) obj4;
                String str9 = (String) obj3;
                ConnectionsManager connectionsManager = (ConnectionsManager) obj2;
                hu1 hu1Var = (hu1) obj;
                eu7Var.getClass();
                if (tL_error3 == null || !"USERNAME_PURCHASE_AVAILABLE".equals(tL_error3.text)) {
                    z = false;
                }
                if (tLObject3 == null && (tL_error3 != null || !(tLObject4 instanceof TLRPC.TL_boolTrue))) {
                    TLRPC.TL_contacts_resolveUsername tL_contacts_resolveUsername = new TLRPC.TL_contacts_resolveUsername();
                    tL_contacts_resolveUsername.username = str9;
                    hu1Var.b = new rv2(connectionsManager, connectionsManager.sendRequest(tL_contacts_resolveUsername, new ik1(eu7Var, xn1Var, z, (byte) 12)), (byte) 3);
                    hu1Var.d();
                    return;
                }
                xn1Var.a(tLObject3, Boolean.valueOf(z));
                return;
            case 9:
                TLObject tLObject5 = (TLObject) obj6;
                ux8 ux8Var = (ux8) obj8;
                qj0 qj0Var3 = (qj0) obj4;
                b05 b05Var = (b05) obj3;
                Activity activity = (Activity) obj2;
                TLRPC.TL_inputStorePaymentStarsGift tL_inputStorePaymentStarsGift = (TLRPC.TL_inputStorePaymentStarsGift) obj;
                List list3 = (List) obj5;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj7;
                if (tLObject5 instanceof TLRPC.TL_boolTrue) {
                    mj0.h().c(ux8Var.c, new ld0(qj0Var3, b05Var, (byte) 4));
                    mj0.h().h = new v5b(b05Var, (byte) 2);
                    mj0 h3 = mj0.h();
                    k5 a3 = k5.a(ilc.t0);
                    x37 x37Var3 = new x37((byte) 7, false);
                    x37Var3.T((ux8) list3.get(0));
                    h3.k(activity, a3, tL_inputStorePaymentStarsGift, Collections.singletonList(x37Var3.h()));
                    return;
                }
                boolean z3 = tLObject5 instanceof TLRPC.TL_boolFalse;
                Boolean bool = Boolean.FALSE;
                if (z3) {
                    b05Var.a(bool, "PURCHASE_FORBIDDEN");
                    return;
                }
                if (tL_error4 != null) {
                    str2 = tL_error4.text;
                }
                b05Var.a(bool, str2);
                return;
            case 10:
                TLObject tLObject6 = (TLObject) obj6;
                ux8 ux8Var2 = (ux8) obj8;
                qj0 qj0Var4 = (qj0) obj4;
                xg2 xg2Var2 = (xg2) obj3;
                Activity activity2 = (Activity) obj2;
                TLRPC.TL_inputStorePaymentStarsGiveaway tL_inputStorePaymentStarsGiveaway = (TLRPC.TL_inputStorePaymentStarsGiveaway) obj;
                List list4 = (List) obj5;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj7;
                if (tLObject6 instanceof TLRPC.TL_boolTrue) {
                    mj0.h().c(ux8Var2.c, new ld0(qj0Var4, xg2Var2, (byte) 5));
                    mj0.h().h = new a6b(xg2Var2, (byte) 3);
                    mj0 h4 = mj0.h();
                    k5 a4 = k5.a(ilc.t0);
                    x37 x37Var4 = new x37((byte) 7, false);
                    x37Var4.T((ux8) list4.get(0));
                    h4.k(activity2, a4, tL_inputStorePaymentStarsGiveaway, Collections.singletonList(x37Var4.h()));
                    return;
                }
                boolean z4 = tLObject6 instanceof TLRPC.TL_boolFalse;
                Boolean bool2 = Boolean.FALSE;
                if (z4) {
                    xg2Var2.a(bool2, "PURCHASE_FORBIDDEN");
                    return;
                }
                if (tL_error5 != null) {
                    str2 = tL_error5.text;
                }
                xg2Var2.a(bool2, str2);
                return;
            default:
                ((UserInfoActivity) obj8).h0((TLRPC.TL_error) obj7, (TLObject) obj6, (TL_account.TL_birthday) obj5, (TLRPC.UserFull) obj4, (TLObject) obj3, (int[]) obj2, (ArrayList) obj);
                return;
        }
    }

    public wo0(Object obj, TLRPC.TL_error tL_error, TLObject tLObject, TLObject tLObject2, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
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

    public wo0(TLObject tLObject, ux8 ux8Var, qj0 qj0Var, vmc vmcVar, Activity activity, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, List list, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.c = tLObject;
        this.h = ux8Var;
        this.e = qj0Var;
        this.n = vmcVar;
        this.f = activity;
        this.r = inputStorePaymentPurpose;
        this.d = list;
        this.b = tL_error;
    }
}
