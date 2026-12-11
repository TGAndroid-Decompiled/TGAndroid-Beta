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
                    mj0.h().c(((ow8) list.get(0)).c, new kd0(qj0Var, cp0Var2, (byte) 2));
                    mj0.h().h = new no0(cp0Var, (byte) 1);
                    mj0 h = mj0.h();
                    Activity parentActivity = eVar.getParentActivity();
                    k5 a = k5.a(djc.t0);
                    w27 w27Var = new w27((byte) 7, false);
                    w27Var.T((ow8) list.get(0));
                    h.k(parentActivity, a, tL_inputStorePaymentPremiumGiveaway, Collections.singletonList(w27Var.o()));
                    return;
                } else {
                    return;
                }
            case 1:
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj7;
                xkc xkcVar = (xkc) obj8;
                TLObject tLObject2 = (TLObject) obj6;
                List list2 = (List) obj5;
                qj0 qj0Var2 = (qj0) obj4;
                xkc xkcVar2 = (xkc) obj3;
                e eVar2 = (e) obj2;
                TLRPC.TL_inputStorePaymentPremiumGiftCode tL_inputStorePaymentPremiumGiftCode = (TLRPC.TL_inputStorePaymentPremiumGiftCode) obj;
                if (tL_error2 != null) {
                    xkcVar.a(tL_error2);
                    return;
                } else if (tLObject2 != null) {
                    mj0.h().c(((ow8) list2.get(0)).c, new kd0(qj0Var2, xkcVar2, (byte) 1));
                    mj0.h().h = new so0(xkcVar, (byte) 2);
                    mj0 h2 = mj0.h();
                    Activity parentActivity2 = eVar2.getParentActivity();
                    k5 a2 = k5.a(djc.t0);
                    w27 w27Var2 = new w27((byte) 7, false);
                    w27Var2.T((ow8) list2.get(0));
                    h2.k(parentActivity2, a2, tL_inputStorePaymentPremiumGiftCode, Collections.singletonList(w27Var2.o()));
                    return;
                } else {
                    return;
                }
            case 2:
                String[] strArr = (String[]) obj7;
                HorizontalScrollView horizontalScrollView = (HorizontalScrollView) obj8;
                l61 l61Var = (l61) obj6;
                boolean[] zArr = (boolean[]) obj5;
                c cVar = (c) obj4;
                ImageView imageView = (ImageView) obj3;
                ewb ewbVar = (ewb) obj2;
                int[] iArr = (int[]) obj;
                if (TextUtils.isEmpty(strArr[0].trim())) {
                    horizontalScrollView.setVisibility(8);
                    l61Var.setEnabled(false);
                    return;
                }
                boolean z2 = zArr[0];
                String str3 = strArr[0];
                cVar.a(str3, new f92(str3, strArr, imageView, ewbVar, z2, iArr, l61Var, horizontalScrollView, zArr));
                return;
            case 3:
                la5 la5Var = (la5) obj7;
                ga5 ga5Var = (ga5) obj8;
                TL_wallet.tonConnectSession tonconnectsession = (TL_wallet.tonConnectSession) obj6;
                String str4 = (String) obj5;
                byte[] bArr = (byte[]) obj4;
                String str5 = ((ia5) obj3).a;
                t75 t75Var = (t75) obj2;
                g85 g85Var = (g85) obj;
                if (la5Var.c(ga5Var, tonconnectsession, str4, bArr) && ((str = ga5Var.e.client_id) == null || str5.equalsIgnoreCase(str))) {
                    TL_wallet.tonConnectRegisterKey tonconnectregisterkey = new TL_wallet.tonConnectRegisterKey();
                    tonconnectregisterkey.session_id = tonconnectsession.id;
                    tonconnectregisterkey.client_id = str5;
                    la5Var.f.sendRequestTyped(tonconnectregisterkey, new sc((byte) 0), new k95(la5Var, t75Var, g85Var, tonconnectsession, str4, bArr, ga5Var));
                    return;
                }
                t75Var.a("Wallet or TON Connect session changed. Open the request again.");
                return;
            case 4:
                la5 la5Var2 = (la5) obj7;
                g85 g85Var2 = (g85) obj8;
                TL_wallet.tonConnectSession tonconnectsession2 = (TL_wallet.tonConnectSession) obj6;
                String str6 = (String) obj5;
                byte[] bArr2 = (byte[]) obj4;
                ga5 ga5Var2 = (ga5) obj3;
                TL_wallet.tonConnectChallenge tonconnectchallenge = (TL_wallet.tonConnectChallenge) obj2;
                t75 t75Var2 = (t75) obj;
                la5Var2.getClass();
                try {
                    am.f3(new eg7(la5Var2, ga5Var2, tonconnectsession2, str6, bArr2, la5.r(g85Var2, tonconnectsession2, str6, bArr2, ga5Var2.a, ga5Var2.b, ga5Var2.d, tonconnectchallenge, la5Var2.f.getCurrentTime()), t75Var2, (byte) 9));
                    return;
                } catch (Exception e) {
                    am.f3(new j95(t75Var2, la5.h("prepare connect challenge", e), (byte) 1));
                    return;
                }
            case 5:
                la5 la5Var3 = (la5) obj7;
                g85 g85Var3 = (g85) obj8;
                TL_wallet.tonConnectSession tonconnectsession3 = (TL_wallet.tonConnectSession) obj6;
                String str7 = (String) obj5;
                byte[] bArr3 = (byte[]) obj4;
                JSONArray jSONArray = (JSONArray) obj3;
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) obj2;
                og2 og2Var = (og2) obj;
                la5Var3.getClass();
                try {
                    am.f3(new i95(la5Var3, str7, bArr3, tonconnectsession3, la5.s(g85Var3, tonconnectsession3, str7, bArr3, jSONArray, tL_urlAuthResultRequest.domain, null, null, la5Var3.f.getCurrentTime()), og2Var, g85Var3, jSONArray, tL_urlAuthResultRequest));
                    return;
                } catch (Exception e2) {
                    og2Var.a(null, la5.h("prepare OAuth identity", e2));
                    return;
                }
            case 6:
                String str8 = (String) obj5;
                la5 la5Var4 = ((c) obj8).g;
                qb6 qb6Var = new qb6((wb6) obj7, (String) obj, (byte) 1);
                la5Var4.getClass();
                TL_wallet.tonConnectCreateSession tonconnectcreatesession = new TL_wallet.tonConnectCreateSession();
                tonconnectcreatesession.dapp_client_id = (String) obj6;
                tonconnectcreatesession.manifest_url = str8;
                la5Var4.f.sendRequestTyped(tonconnectcreatesession, new sc((byte) 0), new l95(la5Var4, qb6Var, (String) obj4, str8, (String) obj3, (String) obj2, (byte) 0));
                return;
            case 7:
                pw7 notificationsController = ((zk7) obj7).getNotificationsController();
                Collection values = ((HashMap) obj).values();
                notificationsController.getMessagesController().k4((ArrayList) obj4, true);
                notificationsController.getMessagesController().d4((ArrayList) obj3, true);
                notificationsController.getMessagesController().h4((ArrayList) obj2);
                pw7.l0.b(new v15(notificationsController, (ArrayList) obj6, (vn6) obj8, (ArrayList) obj5, values, (byte) 29));
                return;
            case 8:
                bt7 bt7Var = (bt7) obj8;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj7;
                TLObject tLObject3 = (TLObject) obj6;
                TLObject tLObject4 = (TLObject) obj5;
                yn1 yn1Var = (yn1) obj4;
                String str9 = (String) obj3;
                ConnectionsManager connectionsManager = (ConnectionsManager) obj2;
                iu1 iu1Var = (iu1) obj;
                bt7Var.getClass();
                if (tL_error3 == null || !"USERNAME_PURCHASE_AVAILABLE".equals(tL_error3.text)) {
                    z = false;
                }
                if (tLObject3 == null && (tL_error3 != null || !(tLObject4 instanceof TLRPC.TL_boolTrue))) {
                    TLRPC.TL_contacts_resolveUsername tL_contacts_resolveUsername = new TLRPC.TL_contacts_resolveUsername();
                    tL_contacts_resolveUsername.username = str9;
                    iu1Var.b = new ev2(connectionsManager, connectionsManager.sendRequest(tL_contacts_resolveUsername, new fk1(bt7Var, yn1Var, z, (byte) 12)), (byte) 3);
                    iu1Var.d();
                    return;
                }
                yn1Var.a(tLObject3, Boolean.valueOf(z));
                return;
            case 9:
                TLObject tLObject5 = (TLObject) obj6;
                ow8 ow8Var = (ow8) obj8;
                qj0 qj0Var3 = (qj0) obj4;
                iz4 iz4Var = (iz4) obj3;
                Activity activity = (Activity) obj2;
                TLRPC.TL_inputStorePaymentStarsGift tL_inputStorePaymentStarsGift = (TLRPC.TL_inputStorePaymentStarsGift) obj;
                List list3 = (List) obj5;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj7;
                if (tLObject5 instanceof TLRPC.TL_boolTrue) {
                    mj0.h().c(ow8Var.c, new kd0(qj0Var3, iz4Var, (byte) 4));
                    mj0.h().h = new d4b(iz4Var, (byte) 2);
                    mj0 h3 = mj0.h();
                    k5 a3 = k5.a(djc.t0);
                    w27 w27Var3 = new w27((byte) 7, false);
                    w27Var3.T((ow8) list3.get(0));
                    h3.k(activity, a3, tL_inputStorePaymentStarsGift, Collections.singletonList(w27Var3.o()));
                    return;
                }
                boolean z3 = tLObject5 instanceof TLRPC.TL_boolFalse;
                Boolean bool = Boolean.FALSE;
                if (z3) {
                    iz4Var.a(bool, "PURCHASE_FORBIDDEN");
                    return;
                }
                if (tL_error4 != null) {
                    str2 = tL_error4.text;
                }
                iz4Var.a(bool, str2);
                return;
            case 10:
                TLObject tLObject6 = (TLObject) obj6;
                ow8 ow8Var2 = (ow8) obj8;
                qj0 qj0Var4 = (qj0) obj4;
                og2 og2Var2 = (og2) obj3;
                Activity activity2 = (Activity) obj2;
                TLRPC.TL_inputStorePaymentStarsGiveaway tL_inputStorePaymentStarsGiveaway = (TLRPC.TL_inputStorePaymentStarsGiveaway) obj;
                List list4 = (List) obj5;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj7;
                if (tLObject6 instanceof TLRPC.TL_boolTrue) {
                    mj0.h().c(ow8Var2.c, new kd0(qj0Var4, og2Var2, (byte) 5));
                    mj0.h().h = new i4b(og2Var2, (byte) 3);
                    mj0 h4 = mj0.h();
                    k5 a4 = k5.a(djc.t0);
                    w27 w27Var4 = new w27((byte) 7, false);
                    w27Var4.T((ow8) list4.get(0));
                    h4.k(activity2, a4, tL_inputStorePaymentStarsGiveaway, Collections.singletonList(w27Var4.o()));
                    return;
                }
                boolean z4 = tLObject6 instanceof TLRPC.TL_boolFalse;
                Boolean bool2 = Boolean.FALSE;
                if (z4) {
                    og2Var2.a(bool2, "PURCHASE_FORBIDDEN");
                    return;
                }
                if (tL_error5 != null) {
                    str2 = tL_error5.text;
                }
                og2Var2.a(bool2, str2);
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

    public wo0(TLObject tLObject, ow8 ow8Var, qj0 qj0Var, qkc qkcVar, Activity activity, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, List list, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.c = tLObject;
        this.h = ow8Var;
        this.e = qj0Var;
        this.n = qkcVar;
        this.f = activity;
        this.r = inputStorePaymentPurpose;
        this.d = list;
        this.b = tL_error;
    }
}
