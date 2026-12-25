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
public final class yk0 implements rk0 {
    public static final fh9 k;
    public static c59 l;
    public static yk0 m;
    public static boolean n;
    public static NumberFormat o;
    public final qk0 d;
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
        x53 x53Var = new x53();
        x53Var.c = "subs";
        x53Var.b = "telegram_premium";
        k = x53Var.a();
    }

    public yk0(Context context) {
        qk0 qk0Var;
        ol olVar = new ol(context);
        olVar.a = new Object();
        olVar.c = this;
        if (context != null) {
            if (((yk0) olVar.c) != null) {
                if (((zt7) olVar.a) != null) {
                    ((zt7) olVar.a).getClass();
                    yk0 yk0Var = (yk0) olVar.c;
                    zt7 zt7Var = (zt7) olVar.a;
                    if (yk0Var != null) {
                        yk0 yk0Var2 = (yk0) olVar.c;
                        if (olVar.a()) {
                            qk0Var = new t9e(zt7Var, context, yk0Var2, olVar);
                        } else {
                            qk0Var = new qk0(zt7Var, context, yk0Var2, olVar);
                        }
                    } else if (olVar.a()) {
                        qk0Var = new t9e(zt7Var, context, olVar);
                    } else {
                        qk0Var = new qk0(zt7Var, context, olVar);
                    }
                    this.d = qk0Var;
                    return;
                }
                to6.k("Pending purchases for one-time products must be supported.");
                throw null;
            }
            to6.k("Please provide a valid listener for purchases updates.");
            throw null;
        }
        to6.k("Please provide a valid Context.");
        throw null;
    }

    public static String f(String str, int i, long j, boolean z) {
        if (str != null && !str.isEmpty()) {
            if ("TON".equalsIgnoreCase(str)) {
                return "TON " + (j / 1.0E9d);
            } else if ("XTR".equalsIgnoreCase(str)) {
                return "XTR ".concat(uo6.E(j, ','));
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

    public static yk0 h() {
        yk0 yk0Var = m;
        if (yk0Var == null) {
            yk0 yk0Var2 = new yk0(a.b);
            m = yk0Var2;
            return yk0Var2;
        }
        return yk0Var;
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
        v28.e().m(v28.s5, new Object[0]);
    }

    @Override
    public final void a(bl0 bl0Var) {
        rk4.b("Billing: Setup finished with result " + bl0Var);
        if (bl0Var.a == 0) {
            this.g = false;
            this.j = 3;
            try {
                o(Collections.singletonList(k), new uk0(this, (byte) 1));
            } catch (Exception e) {
                rk4.g(e, true);
            }
            p("inapp", new uk0(this, (byte) 2));
            p("subs", new uk0(this, (byte) 2));
            ArrayList arrayList = this.i;
            if (!arrayList.isEmpty()) {
                for (int i = 0; i < arrayList.size(); i++) {
                    cn.g3((Runnable) arrayList.get(i));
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
        rk4.b("Billing: Service disconnected");
        if (this.g) {
            i = 15000;
        } else {
            i = 5000;
        }
        this.g = true;
        cn.h3(new tk0(this, (byte) 1), i);
    }

    public final void c(String str, my2 my2Var) {
        this.a.put(str, my2Var);
    }

    public final void d(Purchase purchase, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, Runnable runnable) {
        if (!(inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentGiftPremium) && !(inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentPremiumGiftCode) && !(inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentStarsTopup) && !(inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentStarsGift) && !(inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentPremiumGiveaway) && !(inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentStarsGiveaway) && !(inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentAuthCode)) {
            return;
        }
        rk4.b("BillingController consumeGiftPurchase " + inputStorePaymentPurpose + " " + purchase.a() + " " + purchase.b());
        String b = purchase.b();
        if (b != null) {
            ?? obj = new Object();
            obj.a = b;
            this.d.a(obj, new eg(inputStorePaymentPurpose, purchase, runnable, (byte) 4));
            return;
        }
        to6.k("Purchase token must be set");
    }

    public final String e(long j, String str) {
        return f(str, g(str), j, false);
    }

    public final int g(String str) {
        HashMap hashMap = this.c;
        dl0.a(hashMap);
        return ((Integer) Map.EL.getOrDefault(hashMap, str, 0)).intValue();
    }

    public final boolean j() {
        qk0 qk0Var = this.d;
        qk0Var.getClass();
        return qk0Var.o();
    }

    public final void k(Activity activity, k5 k5Var, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, List list) {
        l(activity, k5Var, inputStorePaymentPurpose, list, null, false);
    }

    public final void l(Activity activity, k5 k5Var, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, List list, v6e v6eVar, boolean z) {
        String encodeToString;
        if (j() && activity != null) {
            if (((inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentGiftPremium) || (inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentStarsTopup) || (inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentStarsGift)) && !z) {
                rk4.b("BillingController.launchBillingFlow, checking consumables");
                p("inapp", new fj(this, activity, k5Var, inputStorePaymentPurpose, list, v6eVar));
                return;
            }
            if (z) {
                rk4.b("BillingController.launchBillingFlow, consumables checked, launching flow...");
            }
            boolean o2 = yuc.h(k5Var.a).o();
            int i = k5Var.a;
            boolean z2 = false;
            if (o2) {
                encodeToString = Base64.encodeToString(String.valueOf(yuc.h(i).e()).getBytes(pn1.a), 0);
            } else {
                encodeToString = Base64.encodeToString(bxb.i(i, "account-").getBytes(pn1.a), 0);
            }
            long nextLong = Utilities.b.nextLong();
            rk4.b("BillingUtilities.savePurpose id=" + nextLong + " paymentPurpose=" + inputStorePaymentPurpose);
            SerializedData serializedData = new SerializedData(8);
            serializedData.writeInt64(nextLong);
            String f = Utilities.f(serializedData.toByteArray());
            serializedData.cleanup();
            rk4.b("BillingUtilities.savePurpose id_hex=" + f + " paymentPurpose=" + inputStorePaymentPurpose);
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
                rk4.b("BillingUtilities.savePurpose: sending short version, original size is " + tLObject.getObjectSize() + " bytes");
                tLObject.a = 0;
                tLObject.c = null;
            }
            SerializedData serializedData3 = new SerializedData(tLObject.getObjectSize());
            tLObject.serializeToStream(serializedData3);
            String f3 = Utilities.f(serializedData3.toByteArray());
            serializedData3.cleanup();
            a.b.getSharedPreferences("purchases", 0).edit().putString(f, f2).apply();
            rk4.b("BillingUtilities.savePurpose: saved {" + f2 + "} under " + f);
            StringBuilder sb = new StringBuilder("BillingUtilities.savePurpose: but sending {");
            sb.append(f3);
            sb.append("}");
            rk4.b(sb.toString());
            ?? obj2 = new Object();
            obj2.b = (byte) 0;
            obj2.a = true;
            ArrayList arrayList = new ArrayList(list);
            bh3 bh3Var = obj2;
            if (v6eVar != null) {
                ?? obj3 = new Object();
                obj3.c = (String) v6eVar.b;
                obj3.b = v6eVar.a;
                bh3Var = obj3;
            }
            qk0 qk0Var = this.d;
            boolean isEmpty = arrayList.isEmpty();
            if (!isEmpty) {
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj4 = arrayList.get(i2);
                    i2++;
                    if (((zk0) obj4) == null) {
                        to6.k("ProductDetailsParams cannot be null.");
                        return;
                    }
                }
                ?? obj5 = new Object();
                if (!isEmpty && !((zk0) arrayList.get(0)).a.b.optString("packageName").isEmpty()) {
                    z2 = true;
                }
                obj5.b = z2;
                obj5.a = encodeToString;
                obj5.c = f3;
                boolean isEmpty2 = TextUtils.isEmpty((String) bh3Var.c);
                if (!bh3Var.a && isEmpty2) {
                    to6.k("Old SKU purchase information(token/id) or original external transaction id must be provided.");
                } else {
                    ?? obj6 = new Object();
                    obj6.b = (String) bh3Var.c;
                    obj6.a = bh3Var.b;
                    obj = obj6;
                }
                obj5.d = obj;
                obj5.f = new ArrayList();
                obj5.e = m6e.p(arrayList);
                int i3 = qk0Var.b(activity, obj5).a;
                if (i3 != 0) {
                    StringBuilder sb2 = new StringBuilder("Billing: Launch Error: ");
                    sb2.append(i3);
                    sb2.append(", ");
                    sb2.append(encodeToString);
                    sb2.append(", ");
                    hd9.r(f3, sb2);
                    return;
                }
                return;
            }
            to6.k("Details of the products must be provided.");
        }
    }

    public final void m(defpackage.bl0 r19, java.util.List r20, final defpackage.z47 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yk0.m(bl0, java.util.List, z47):void");
    }

    public final void n(bl0 bl0Var, List list) {
        long j;
        rk4.b("Billing: Query product details finished " + bl0Var + ", " + list);
        if (bl0Var.a == 0) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                c59 c59Var = (c59) it.next();
                if (c59Var.c.equals("telegram_premium")) {
                    l = c59Var;
                }
            }
            if (l == null) {
                r();
                return;
            }
            boolean z = n;
            int i = v28.s5;
            if (z) {
                n = false;
                v28.e().m(i, new Object[0]);
            }
            v28.e().m(i, new Object[0]);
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
            cn.h3(new tk0(this, (byte) 0), j);
        }
    }

    public final void o(List list, xk0 xk0Var) {
        if (j()) {
            ef9 ef9Var = new ef9((byte) 1);
            if (list != null && !list.isEmpty()) {
                HashSet hashSet = new HashSet();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    fh9 fh9Var = (fh9) it.next();
                    if (!"play_pass_subs".equals(fh9Var.b)) {
                        hashSet.add(fh9Var.b);
                    }
                }
                if (hashSet.size() <= 1) {
                    m6e p = m6e.p(list);
                    ef9Var.b = p;
                    if (p != null) {
                        this.d.c(new r29(ef9Var), new wg0(xk0Var, (byte) 4));
                        return;
                    }
                    to6.k("Product list must be set to a non empty list.");
                    return;
                }
                to6.k("All products should be of the same product type.");
                return;
            }
            to6.k("Product list cannot be empty.");
            return;
        }
        qac.g("Billing: Controller should be ready for this call!");
    }

    public final void p(String str, ze9 ze9Var) {
        qk0 qk0Var = this.d;
        qk0Var.getClass();
        if (qk0.f(new ewd(qk0Var, ze9Var, str), 30000L, new dde(qk0Var, ze9Var, (byte) 16), qk0Var.r(), qk0Var.e()) == null) {
            bl0 u = qk0Var.u();
            qk0Var.x(25, 9, u);
            a6e a6eVar = m6e.b;
            ze9Var.a(u, v8e.e);
        }
    }

    public final void q() {
        if (!j()) {
            try {
                dl0.a(this.c);
                if (!e41.b()) {
                    this.d.d(this);
                }
            } catch (Exception e) {
                rk4.g(e, true);
            }
        }
    }
}
