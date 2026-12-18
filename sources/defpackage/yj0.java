package defpackage;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.android.billingclient.api.Purchase;
import j$.util.Map;
import j$.util.concurrent.ConcurrentHashMap;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Currency;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class yj0 implements rj0 {
    public static final lg9 k;
    public static n49 l;
    public static yj0 m;
    public static boolean n;
    public static NumberFormat o;
    public final qj0 d;
    public String e;
    public String f;
    public boolean g;
    public Runnable h;
    public final HashMap a = new HashMap();
    public final Set b = Collections.newSetFromMap(new ConcurrentHashMap());
    public final HashMap c = new HashMap();
    public final ArrayList i = new ArrayList();
    public int j = 0;

    static {
        pa5 pa5Var = new pa5();
        pa5Var.c = "subs";
        pa5Var.b = "telegram_premium";
        k = pa5Var.a();
    }

    public yj0(Context context) {
        qj0 qj0Var;
        ok okVar = new ok(context);
        okVar.a = new Object();
        okVar.c = this;
        if (context != null) {
            if (((yj0) okVar.c) != null) {
                if (((bt7) okVar.a) != null) {
                    ((bt7) okVar.a).getClass();
                    yj0 yj0Var = (yj0) okVar.c;
                    bt7 bt7Var = (bt7) okVar.a;
                    if (yj0Var != null) {
                        yj0 yj0Var2 = (yj0) okVar.c;
                        if (okVar.a()) {
                            qj0Var = new n8e(bt7Var, context, yj0Var2, okVar);
                        } else {
                            qj0Var = new qj0(bt7Var, context, yj0Var2, okVar);
                        }
                    } else if (okVar.a()) {
                        qj0Var = new n8e(bt7Var, context, okVar);
                    } else {
                        qj0Var = new qj0(bt7Var, context, okVar);
                    }
                    this.d = qj0Var;
                    return;
                }
                nn6.k("Pending purchases for one-time products must be supported.");
                throw null;
            }
            nn6.k("Please provide a valid listener for purchases updates.");
            throw null;
        }
        nn6.k("Please provide a valid Context.");
        throw null;
    }

    public static String f(String str, int i, long j, boolean z) {
        if (str != null && !str.isEmpty()) {
            if ("TON".equalsIgnoreCase(str)) {
                return "TON " + (j / 1.0E9d);
            } else if ("XTR".equalsIgnoreCase(str)) {
                return "XTR ".concat(on6.E(j, ','));
            } else {
                Currency currency = Currency.getInstance(str);
                if (currency != null) {
                    NumberFormat numberFormat = o;
                    if (numberFormat == null) {
                        numberFormat = NumberFormat.getCurrencyInstance();
                        o = numberFormat;
                    }
                    numberFormat.setCurrency(currency);
                    if (z) {
                        o.setMaximumFractionDigits(0);
                        o.setMinimumFractionDigits(0);
                        return o.format(Math.round(j / Math.pow(10.0d, i)));
                    }
                    int defaultFractionDigits = currency.getDefaultFractionDigits();
                    o.setMinimumFractionDigits(defaultFractionDigits);
                    o.setMaximumFractionDigits(defaultFractionDigits);
                    return o.format(j / Math.pow(10.0d, i));
                }
                return j + " " + str;
            }
        }
        return String.valueOf(j);
    }

    public static yj0 h() {
        yj0 yj0Var = m;
        if (yj0Var == null) {
            yj0 yj0Var2 = new yj0(a.b);
            m = yj0Var2;
            return yj0Var2;
        }
        return yj0Var;
    }

    public static String i(int i) {
        if (i != 12) {
            switch (i) {
                case -3:
                    return "SERVICE_TIMEOUT";
                case -2:
                    return "FEATURE_NOT_SUPPORTED";
                case -1:
                    return "SERVICE_DISCONNECTED";
                case 0:
                    return "OK";
                case 1:
                    return "USER_CANCELED";
                case 2:
                    return "SERVICE_UNAVAILABLE";
                case 3:
                    return "BILLING_UNAVAILABLE";
                case 4:
                    return "ITEM_UNAVAILABLE";
                case 5:
                    return "DEVELOPER_ERROR";
                case 6:
                    return "ERROR";
                case 7:
                    return "ITEM_ALREADY_OWNED";
                case 8:
                    return "ITEM_NOT_OWNED";
                default:
                    return "BILLING_UNKNOWN_ERROR";
            }
        }
        return "NETWORK_ERROR";
    }

    public static void r() {
        if (n) {
            return;
        }
        n = true;
        v18.e().m(v18.o5, new Object[0]);
    }

    @Override
    public final void a(bk0 bk0Var) {
        pj4.b("Billing: Setup finished with result " + bk0Var);
        if (bk0Var.a == 0) {
            this.g = false;
            this.j = 3;
            try {
                o(Collections.singletonList(k), new uj0(this, (byte) 1));
            } catch (Exception e) {
                pj4.g(e, true);
            }
            p("inapp", new uj0(this, (byte) 2));
            p("subs", new uj0(this, (byte) 2));
            ArrayList arrayList = this.i;
            if (!arrayList.isEmpty()) {
                for (int i = 0; i < arrayList.size(); i++) {
                    cm.f3((Runnable) arrayList.get(i));
                }
                arrayList.clear();
            }
        } else if (!this.g) {
            r();
        }
    }

    @Override
    public final void b() {
        int i;
        pj4.b("Billing: Service disconnected");
        if (this.g) {
            i = 15000;
        } else {
            i = 5000;
        }
        this.g = true;
        cm.g3(new tj0(this, (byte) 1), i);
    }

    public final void c(String str, lx2 lx2Var) {
        this.a.put(str, lx2Var);
    }

    public final void d(Purchase purchase, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, Runnable runnable) {
        if (!(inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentGiftPremium) && !(inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentPremiumGiftCode) && !(inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentStarsTopup) && !(inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentStarsGift) && !(inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentPremiumGiveaway) && !(inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentStarsGiveaway) && !(inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentAuthCode)) {
            return;
        }
        pj4.b("BillingController consumeGiftPurchase " + inputStorePaymentPurpose + " " + purchase.a() + " " + purchase.b());
        String b = purchase.b();
        if (b != null) {
            ?? obj = new Object();
            obj.a = b;
            this.d.a(obj, new df(inputStorePaymentPurpose, purchase, runnable, (byte) 4));
            return;
        }
        nn6.k("Purchase token must be set");
    }

    public final String e(long j, String str) {
        return f(str, g(str), j, false);
    }

    public final int g(String str) {
        HashMap hashMap = this.c;
        dk0.a(hashMap);
        return ((Integer) Map.EL.getOrDefault(hashMap, str, 0)).intValue();
    }

    public final boolean j() {
        qj0 qj0Var = this.d;
        qj0Var.getClass();
        return qj0Var.o();
    }

    public final void k(Activity activity, k5 k5Var, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, List list) {
        l(activity, k5Var, inputStorePaymentPurpose, list, null, false);
    }

    public final void l(Activity activity, k5 k5Var, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, List list, p5e p5eVar, boolean z) {
        String encodeToString;
        if (j() && activity != null) {
            if (((inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentGiftPremium) || (inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentStarsTopup) || (inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentStarsGift)) && !z) {
                pj4.b("BillingController.launchBillingFlow, checking consumables");
                p("inapp", new fi(this, activity, k5Var, inputStorePaymentPurpose, list, p5eVar));
                return;
            }
            if (z) {
                pj4.b("BillingController.launchBillingFlow, consumables checked, launching flow...");
            }
            boolean o2 = ztc.h(k5Var.a).o();
            int i = k5Var.a;
            boolean z2 = false;
            if (o2) {
                encodeToString = Base64.encodeToString(String.valueOf(ztc.h(i).e()).getBytes(tm1.a), 0);
            } else {
                encodeToString = Base64.encodeToString(le9.l(i, "account-").getBytes(tm1.a), 0);
            }
            long nextLong = Utilities.b.nextLong();
            pj4.b("BillingUtilities.savePurpose id=" + nextLong + " paymentPurpose=" + inputStorePaymentPurpose);
            SerializedData serializedData = new SerializedData(8);
            serializedData.writeInt64(nextLong);
            String f = Utilities.f(serializedData.toByteArray());
            serializedData.cleanup();
            pj4.b("BillingUtilities.savePurpose id_hex=" + f + " paymentPurpose=" + inputStorePaymentPurpose);
            ?? tLObject = new TLObject();
            tLObject.b = nextLong;
            tLObject.a = 1;
            tLObject.c = inputStorePaymentPurpose;
            SerializedData serializedData2 = new SerializedData(tLObject.getObjectSize());
            tLObject.serializeToStream(serializedData2);
            String f2 = Utilities.f(serializedData2.toByteArray());
            serializedData2.cleanup();
            Object obj = null;
            if (tLObject.getObjectSize() > 28) {
                pj4.b("BillingUtilities.savePurpose: sending short version, original size is " + tLObject.getObjectSize() + " bytes");
                tLObject.a = 0;
                tLObject.c = null;
            }
            SerializedData serializedData3 = new SerializedData(tLObject.getObjectSize());
            tLObject.serializeToStream(serializedData3);
            String f3 = Utilities.f(serializedData3.toByteArray());
            serializedData3.cleanup();
            a.b.getSharedPreferences("purchases", 0).edit().putString(f, f2).apply();
            pj4.b("BillingUtilities.savePurpose: saved {" + f2 + "} under " + f);
            StringBuilder sb = new StringBuilder("BillingUtilities.savePurpose: but sending {");
            sb.append(f3);
            sb.append("}");
            pj4.b(sb.toString());
            ?? obj2 = new Object();
            obj2.b = (byte) 0;
            obj2.a = true;
            ArrayList arrayList = new ArrayList(list);
            zf3 zf3Var = obj2;
            if (p5eVar != null) {
                ?? obj3 = new Object();
                obj3.c = (String) p5eVar.b;
                obj3.b = p5eVar.a;
                zf3Var = obj3;
            }
            qj0 qj0Var = this.d;
            boolean isEmpty = arrayList.isEmpty();
            if (!isEmpty) {
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj4 = arrayList.get(i2);
                    i2++;
                    if (((zj0) obj4) == null) {
                        nn6.k("ProductDetailsParams cannot be null.");
                        return;
                    }
                }
                ?? obj5 = new Object();
                if (!isEmpty && !((zj0) arrayList.get(0)).a.b.optString("packageName").isEmpty()) {
                    z2 = true;
                }
                obj5.b = z2;
                obj5.a = encodeToString;
                obj5.c = f3;
                boolean isEmpty2 = TextUtils.isEmpty((String) zf3Var.c);
                if (!zf3Var.a && isEmpty2) {
                    nn6.k("Old SKU purchase information(token/id) or original external transaction id must be provided.");
                } else {
                    ?? obj6 = new Object();
                    obj6.b = (String) zf3Var.c;
                    obj6.a = zf3Var.b;
                    obj = obj6;
                }
                obj5.d = obj;
                obj5.f = new ArrayList();
                obj5.e = g5e.p(arrayList);
                int i3 = qj0Var.b(activity, obj5).a;
                if (i3 != 0) {
                    StringBuilder sb2 = new StringBuilder("Billing: Launch Error: ");
                    sb2.append(i3);
                    sb2.append(", ");
                    sb2.append(encodeToString);
                    sb2.append(", ");
                    le9.s(f3, sb2);
                    return;
                }
                return;
            }
            nn6.k("Details of the products must be provided.");
        }
    }

    public final void m(defpackage.bk0 r19, java.util.List r20, final defpackage.e47 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yj0.m(bk0, java.util.List, e47):void");
    }

    public final void n(bk0 bk0Var, List list) {
        long j;
        pj4.b("Billing: Query product details finished " + bk0Var + ", " + list);
        if (bk0Var.a == 0) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                n49 n49Var = (n49) it.next();
                if (n49Var.c.equals("telegram_premium")) {
                    l = n49Var;
                }
            }
            if (l == null) {
                r();
                return;
            }
            boolean z = n;
            int i = v18.o5;
            if (z) {
                n = false;
                v18.e().m(i, new Object[0]);
            }
            v18.e().m(i, new Object[0]);
            return;
        }
        r();
        int i2 = this.j - 1;
        this.j = i2;
        if (i2 > 0) {
            if (i2 == 2) {
                j = 1000;
            } else {
                j = 10000;
            }
            cm.g3(new tj0(this, (byte) 0), j);
        }
    }

    public final void o(List list, xj0 xj0Var) {
        if (j()) {
            kf8 kf8Var = new kf8((byte) 11);
            if (list != null && !list.isEmpty()) {
                HashSet hashSet = new HashSet();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    lg9 lg9Var = (lg9) it.next();
                    if (!"play_pass_subs".equals(lg9Var.b)) {
                        hashSet.add(lg9Var.b);
                    }
                }
                if (hashSet.size() <= 1) {
                    g5e p = g5e.p(list);
                    kf8Var.b = p;
                    if (p != null) {
                        this.d.c(new d99(kf8Var), new xh0(xj0Var, (byte) 2));
                        return;
                    }
                    nn6.k("Product list must be set to a non empty list.");
                    return;
                }
                nn6.k("All products should be of the same product type.");
                return;
            }
            nn6.k("Product list cannot be empty.");
            return;
        }
        wzb.b("Billing: Controller should be ready for this call!");
    }

    public final void p(String str, ge9 ge9Var) {
        qj0 qj0Var = this.d;
        qj0Var.getClass();
        if (qj0.f(new zud(qj0Var, ge9Var, str), 30000L, new vbe(qj0Var, ge9Var, (byte) 16), qj0Var.r(), qj0Var.e()) == null) {
            bk0 u = qj0Var.u();
            qj0Var.x(25, 9, u);
            u4e u4eVar = g5e.b;
            ge9Var.a(u, p7e.e);
        }
    }

    public final void q() {
        if (!j()) {
            try {
                dk0.a(this.c);
                if (!g31.b()) {
                    this.d.d(this);
                }
            } catch (Exception e) {
                pj4.g(e, true);
            }
        }
    }
}
