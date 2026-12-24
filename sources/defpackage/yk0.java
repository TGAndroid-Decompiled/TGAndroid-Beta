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
    public static final fi9 k;
    public static b69 l;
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
        z53 z53Var = new z53();
        z53Var.c = "subs";
        z53Var.b = "telegram_premium";
        k = z53Var.a();
    }

    public yk0(Context context) {
        qk0 qk0Var;
        ol olVar = new ol(context);
        olVar.a = new Object();
        olVar.c = this;
        if (context != null) {
            if (((yk0) olVar.c) != null) {
                if (((nu7) olVar.a) != null) {
                    ((nu7) olVar.a).getClass();
                    yk0 yk0Var = (yk0) olVar.c;
                    nu7 nu7Var = (nu7) olVar.a;
                    if (yk0Var != null) {
                        yk0 yk0Var2 = (yk0) olVar.c;
                        if (olVar.a()) {
                            qk0Var = new cbe(nu7Var, context, yk0Var2, olVar);
                        } else {
                            qk0Var = new qk0(nu7Var, context, yk0Var2, olVar);
                        }
                    } else if (olVar.a()) {
                        qk0Var = new cbe(nu7Var, context, olVar);
                    } else {
                        qk0Var = new qk0(nu7Var, context, olVar);
                    }
                    this.d = qk0Var;
                    return;
                }
                wo6.j("Pending purchases for one-time products must be supported.");
                throw null;
            }
            wo6.j("Please provide a valid listener for purchases updates.");
            throw null;
        }
        wo6.j("Please provide a valid Context.");
        throw null;
    }

    public static String f(String str, int i, long j, boolean z) {
        if (str != null && !str.isEmpty()) {
            if ("TON".equalsIgnoreCase(str)) {
                return "TON " + (j / 1.0E9d);
            } else if ("XTR".equalsIgnoreCase(str)) {
                return "XTR ".concat(xo6.E(j, ','));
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
        j38.e().m(j38.s5, new Object[0]);
    }

    @Override
    public final void a(bl0 bl0Var) {
        tk4.b("Billing: Setup finished with result " + bl0Var);
        if (bl0Var.a == 0) {
            this.g = false;
            this.j = 3;
            try {
                o(Collections.singletonList(k), new uk0(this, (byte) 1));
            } catch (Exception e) {
                tk4.g(e, true);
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
        tk4.b("Billing: Service disconnected");
        if (this.g) {
            i = 15000;
        } else {
            i = 5000;
        }
        this.g = true;
        cn.h3(new tk0(this, (byte) 1), i);
    }

    public final void c(String str, oy2 oy2Var) {
        this.a.put(str, oy2Var);
    }

    public final void d(Purchase purchase, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, Runnable runnable) {
        if (!(inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentGiftPremium) && !(inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentPremiumGiftCode) && !(inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentStarsTopup) && !(inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentStarsGift) && !(inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentPremiumGiveaway) && !(inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentStarsGiveaway) && !(inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentAuthCode)) {
            return;
        }
        tk4.b("BillingController consumeGiftPurchase " + inputStorePaymentPurpose + " " + purchase.a() + " " + purchase.b());
        String b = purchase.b();
        if (b != null) {
            ?? obj = new Object();
            obj.a = b;
            this.d.a(obj, new eg(inputStorePaymentPurpose, purchase, runnable, (byte) 4));
            return;
        }
        wo6.j("Purchase token must be set");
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

    public final void l(Activity activity, k5 k5Var, TLRPC.InputStorePaymentPurpose inputStorePaymentPurpose, List list, e8e e8eVar, boolean z) {
        String encodeToString;
        if (j() && activity != null) {
            if (((inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentGiftPremium) || (inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentStarsTopup) || (inputStorePaymentPurpose instanceof TLRPC.TL_inputStorePaymentStarsGift)) && !z) {
                tk4.b("BillingController.launchBillingFlow, checking consumables");
                p("inapp", new fj(this, activity, k5Var, inputStorePaymentPurpose, list, e8eVar));
                return;
            }
            if (z) {
                tk4.b("BillingController.launchBillingFlow, consumables checked, launching flow...");
            }
            boolean o2 = hwc.h(k5Var.a).o();
            int i = k5Var.a;
            boolean z2 = false;
            if (o2) {
                encodeToString = Base64.encodeToString(String.valueOf(hwc.h(i).e()).getBytes(rn1.a), 0);
            } else {
                encodeToString = Base64.encodeToString(dg9.m(i, "account-").getBytes(rn1.a), 0);
            }
            long nextLong = Utilities.b.nextLong();
            tk4.b("BillingUtilities.savePurpose id=" + nextLong + " paymentPurpose=" + inputStorePaymentPurpose);
            SerializedData serializedData = new SerializedData(8);
            serializedData.writeInt64(nextLong);
            String f = Utilities.f(serializedData.toByteArray());
            serializedData.cleanup();
            tk4.b("BillingUtilities.savePurpose id_hex=" + f + " paymentPurpose=" + inputStorePaymentPurpose);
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
                tk4.b("BillingUtilities.savePurpose: sending short version, original size is " + tLObject.getObjectSize() + " bytes");
                tLObject.a = 0;
                tLObject.c = null;
            }
            SerializedData serializedData3 = new SerializedData(tLObject.getObjectSize());
            tLObject.serializeToStream(serializedData3);
            String f3 = Utilities.f(serializedData3.toByteArray());
            serializedData3.cleanup();
            a.b.getSharedPreferences("purchases", 0).edit().putString(f, f2).apply();
            tk4.b("BillingUtilities.savePurpose: saved {" + f2 + "} under " + f);
            StringBuilder sb = new StringBuilder("BillingUtilities.savePurpose: but sending {");
            sb.append(f3);
            sb.append("}");
            tk4.b(sb.toString());
            ?? obj2 = new Object();
            obj2.b = (byte) 0;
            obj2.a = true;
            ArrayList arrayList = new ArrayList(list);
            dh3 dh3Var = obj2;
            if (e8eVar != null) {
                ?? obj3 = new Object();
                obj3.c = (String) e8eVar.b;
                obj3.b = e8eVar.a;
                dh3Var = obj3;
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
                        wo6.j("ProductDetailsParams cannot be null.");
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
                boolean isEmpty2 = TextUtils.isEmpty((String) dh3Var.c);
                if (!dh3Var.a && isEmpty2) {
                    wo6.j("Old SKU purchase information(token/id) or original external transaction id must be provided.");
                } else {
                    ?? obj6 = new Object();
                    obj6.b = (String) dh3Var.c;
                    obj6.a = dh3Var.b;
                    obj = obj6;
                }
                obj5.d = obj;
                obj5.f = new ArrayList();
                obj5.e = v7e.p(arrayList);
                int i3 = qk0Var.b(activity, obj5).a;
                if (i3 != 0) {
                    StringBuilder sb2 = new StringBuilder("Billing: Launch Error: ");
                    sb2.append(i3);
                    sb2.append(", ");
                    sb2.append(encodeToString);
                    sb2.append(", ");
                    dg9.s(f3, sb2);
                    return;
                }
                return;
            }
            wo6.j("Details of the products must be provided.");
        }
    }

    public final void m(defpackage.bl0 r19, java.util.List r20, final defpackage.o57 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yk0.m(bl0, java.util.List, o57):void");
    }

    public final void n(bl0 bl0Var, List list) {
        long j;
        tk4.b("Billing: Query product details finished " + bl0Var + ", " + list);
        if (bl0Var.a == 0) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                b69 b69Var = (b69) it.next();
                if (b69Var.c.equals("telegram_premium")) {
                    l = b69Var;
                }
            }
            if (l == null) {
                r();
                return;
            }
            boolean z = n;
            int i = j38.s5;
            if (z) {
                n = false;
                j38.e().m(i, new Object[0]);
            }
            j38.e().m(i, new Object[0]);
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
            eg9 eg9Var = new eg9((byte) 1);
            if (list != null && !list.isEmpty()) {
                HashSet hashSet = new HashSet();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    fi9 fi9Var = (fi9) it.next();
                    if (!"play_pass_subs".equals(fi9Var.b)) {
                        hashSet.add(fi9Var.b);
                    }
                }
                if (hashSet.size() <= 1) {
                    v7e p = v7e.p(list);
                    eg9Var.b = p;
                    if (p != null) {
                        this.d.c(new r39(eg9Var), new wg0(xk0Var, (byte) 4));
                        return;
                    }
                    wo6.j("Product list must be set to a non empty list.");
                    return;
                }
                wo6.j("All products should be of the same product type.");
                return;
            }
            wo6.j("Product list cannot be empty.");
            return;
        }
        w5c.h("Billing: Controller should be ready for this call!");
    }

    public final void p(String str, yf9 yf9Var) {
        qk0 qk0Var = this.d;
        qk0Var.getClass();
        if (qk0.f(new nxd(qk0Var, yf9Var, str), 30000L, new mee(qk0Var, yf9Var, (byte) 16), qk0Var.r(), qk0Var.e()) == null) {
            bl0 u = qk0Var.u();
            qk0Var.x(25, 9, u);
            j7e j7eVar = v7e.b;
            yf9Var.a(u, eae.e);
        }
    }

    public final void q() {
        if (!j()) {
            try {
                dl0.a(this.c);
                if (!g41.b()) {
                    this.d.d(this);
                }
            } catch (Exception e) {
                tk4.g(e, true);
            }
        }
    }
}
