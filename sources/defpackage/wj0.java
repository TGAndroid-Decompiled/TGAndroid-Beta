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
public final class wj0 implements pj0 {
    public static final l59 k;
    public static zt8 l;
    public static wj0 m;
    public static boolean n;
    public static NumberFormat o;
    public final oj0 d;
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
        ?? obj = new Object();
        obj.b = "subs";
        obj.a = "telegram_premium";
        k = obj.a();
    }

    public wj0(Context context) {
        oj0 oj0Var;
        bl blVar = new bl(context);
        blVar.a = new wii((byte) 24);
        blVar.c = this;
        if (context != null) {
            if (((wj0) blVar.c) != null) {
                if (((wii) blVar.a) != null) {
                    ((wii) blVar.a).getClass();
                    wj0 wj0Var = (wj0) blVar.c;
                    wii wiiVar = (wii) blVar.a;
                    if (wj0Var != null) {
                        wj0 wj0Var2 = (wj0) blVar.c;
                        if (blVar.a()) {
                            oj0Var = new awg(wiiVar, context, wj0Var2, blVar);
                        } else {
                            oj0Var = new oj0(wiiVar, context, wj0Var2, blVar);
                        }
                    } else if (blVar.a()) {
                        oj0Var = new awg(wiiVar, context, blVar);
                    } else {
                        oj0Var = new oj0(wiiVar, context, blVar);
                    }
                    this.d = oj0Var;
                    return;
                }
                qf6.j("Pending purchases for one-time products must be supported.");
                throw null;
            }
            qf6.j("Please provide a valid listener for purchases updates.");
            throw null;
        }
        qf6.j("Please provide a valid Context.");
        throw null;
    }

    public static String f(String str, int i, long j, boolean z) {
        if (str != null && !str.isEmpty()) {
            if ("TON".equalsIgnoreCase(str)) {
                return "TON " + (j / 1.0E9d);
            } else if ("XTR".equalsIgnoreCase(str)) {
                return "XTR ".concat(rf6.E(j, ','));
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

    public static wj0 h() {
        wj0 wj0Var = m;
        if (wj0Var == null) {
            wj0 wj0Var2 = new wj0(a.b);
            m = wj0Var2;
            return wj0Var2;
        }
        return wj0Var;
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
        ws7.e().m(ws7.s5, new Object[0]);
    }

    @Override
    public final void a(zj0 zj0Var) {
        qe4.b("Billing: Setup finished with result " + zj0Var);
        if (zj0Var.a == 0) {
            this.g = false;
            this.j = 3;
            try {
                o(Collections.singletonList(k), new sj0(this, (byte) 1));
            } catch (Exception e) {
                qe4.g(e, true);
            }
            p("inapp", new sj0(this, (byte) 2));
            p("subs", new sj0(this, (byte) 2));
            ArrayList arrayList = this.i;
            if (!arrayList.isEmpty()) {
                for (int i = 0; i < arrayList.size(); i++) {
                    pm.h3((Runnable) arrayList.get(i));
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
        qe4.b("Billing: Service disconnected");
        if (this.g) {
            i = 15000;
        } else {
            i = 5000;
        }
        this.g = true;
        pm.i3(new rj0(this, (byte) 1), i);
    }

    public final void c(String str, au2 au2Var) {
        this.a.put(str, au2Var);
    }

    public final void d(Purchase purchase, h7c h7cVar, Runnable runnable) {
        if (!(h7cVar instanceof j7c) && !(h7cVar instanceof k7c) && !(h7cVar instanceof p7c) && !(h7cVar instanceof n7c) && !(h7cVar instanceof l7c) && !(h7cVar instanceof o7c) && !(h7cVar instanceof i7c)) {
            return;
        }
        qe4.b("BillingController consumeGiftPurchase " + h7cVar + " " + purchase.a() + " " + purchase.b());
        String b = purchase.b();
        if (b != null) {
            xt2 xt2Var = new xt2();
            xt2Var.b = b;
            this.d.a(xt2Var, new cg(h7cVar, purchase, runnable, (byte) 4));
            return;
        }
        qf6.j("Purchase token must be set");
    }

    public final String e(long j, String str) {
        return f(str, g(str), j, false);
    }

    public final int g(String str) {
        HashMap hashMap = this.c;
        h3h.a(hashMap);
        return ((Integer) Map.EL.getOrDefault(hashMap, str, 0)).intValue();
    }

    public final boolean j() {
        oj0 oj0Var = this.d;
        oj0Var.getClass();
        return oj0Var.o();
    }

    public final void k(Activity activity, l5 l5Var, h7c h7cVar, List list) {
        l(activity, l5Var, h7cVar, list, null, false);
    }

    public final void l(Activity activity, l5 l5Var, h7c h7cVar, List list, ctg ctgVar, boolean z) {
        String encodeToString;
        if (j() && activity != null) {
            if (((h7cVar instanceof j7c) || (h7cVar instanceof p7c) || (h7cVar instanceof n7c)) && !z) {
                qe4.b("BillingController.launchBillingFlow, checking consumables");
                p("inapp", new wi(this, activity, l5Var, h7cVar, list, ctgVar));
                return;
            }
            if (z) {
                qe4.b("BillingController.launchBillingFlow, consumables checked, launching flow...");
            }
            boolean o2 = zhf.h(l5Var.a).o();
            int i = l5Var.a;
            boolean z2 = false;
            if (o2) {
                encodeToString = Base64.encodeToString(String.valueOf(zhf.h(i).e()).getBytes(il1.a), 0);
            } else {
                encodeToString = Base64.encodeToString(loa.k(i, "account-").getBytes(il1.a), 0);
            }
            long nextLong = Utilities.b.nextLong();
            qe4.b("BillingUtilities.savePurpose id=" + nextLong + " paymentPurpose=" + h7cVar);
            SerializedData serializedData = new SerializedData(8);
            serializedData.writeInt64(nextLong);
            String f = Utilities.f(serializedData.toByteArray());
            serializedData.cleanup();
            qe4.b("BillingUtilities.savePurpose id_hex=" + f + " paymentPurpose=" + h7cVar);
            ?? tLObject = new TLObject();
            tLObject.b = nextLong;
            tLObject.a = 1;
            tLObject.c = h7cVar;
            SerializedData serializedData2 = new SerializedData(tLObject.getObjectSize());
            tLObject.serializeToStream(serializedData2);
            String f2 = Utilities.f(serializedData2.toByteArray());
            serializedData2.cleanup();
            Object obj = null;
            if (tLObject.getObjectSize() > 28) {
                qe4.b("BillingUtilities.savePurpose: sending short version, original size is " + tLObject.getObjectSize() + " bytes");
                tLObject.a = 0;
                tLObject.c = null;
            }
            SerializedData serializedData3 = new SerializedData(tLObject.getObjectSize());
            tLObject.serializeToStream(serializedData3);
            String f3 = Utilities.f(serializedData3.toByteArray());
            serializedData3.cleanup();
            a.b.getSharedPreferences("purchases", 0).edit().putString(f, f2).apply();
            qe4.b("BillingUtilities.savePurpose: saved {" + f2 + "} under " + f);
            StringBuilder sb = new StringBuilder("BillingUtilities.savePurpose: but sending {");
            sb.append(f3);
            sb.append("}");
            qe4.b(sb.toString());
            ?? obj2 = new Object();
            obj2.b = (byte) 0;
            obj2.a = true;
            ArrayList arrayList = new ArrayList(list);
            kc3 kc3Var = obj2;
            if (ctgVar != null) {
                ?? obj3 = new Object();
                obj3.c = (String) ctgVar.b;
                obj3.b = ctgVar.a;
                kc3Var = obj3;
            }
            oj0 oj0Var = this.d;
            boolean isEmpty = arrayList.isEmpty();
            if (!isEmpty) {
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj4 = arrayList.get(i2);
                    i2++;
                    if (((xj0) obj4) == null) {
                        qf6.j("ProductDetailsParams cannot be null.");
                        return;
                    }
                }
                ?? obj5 = new Object();
                if (!isEmpty && !((xj0) arrayList.get(0)).a.b.optString("packageName").isEmpty()) {
                    z2 = true;
                }
                obj5.b = z2;
                obj5.a = encodeToString;
                obj5.c = f3;
                boolean isEmpty2 = TextUtils.isEmpty((String) kc3Var.c);
                if (!kc3Var.a && isEmpty2) {
                    qf6.j("Old SKU purchase information(token/id) or original external transaction id must be provided.");
                } else {
                    ?? obj6 = new Object();
                    obj6.b = (String) kc3Var.c;
                    obj6.a = kc3Var.b;
                    obj = obj6;
                }
                obj5.d = obj;
                obj5.f = new ArrayList();
                obj5.e = tsg.p(arrayList);
                int i3 = oj0Var.b(activity, obj5).a;
                if (i3 != 0) {
                    StringBuilder sb2 = new StringBuilder("Billing: Launch Error: ");
                    sb2.append(i3);
                    sb2.append(", ");
                    sb2.append(encodeToString);
                    sb2.append(", ");
                    dd8.q(f3, sb2);
                    return;
                }
                return;
            }
            qf6.j("Details of the products must be provided.");
        }
    }

    public final void m(defpackage.zj0 r19, java.util.List r20, final defpackage.ft6 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wj0.m(zj0, java.util.List, ft6):void");
    }

    public final void n(zj0 zj0Var, List list) {
        long j;
        qe4.b("Billing: Query product details finished " + zj0Var + ", " + list);
        if (zj0Var.a == 0) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                zt8 zt8Var = (zt8) it.next();
                if (zt8Var.c.equals("telegram_premium")) {
                    l = zt8Var;
                }
            }
            if (l == null) {
                r();
                return;
            }
            boolean z = n;
            int i = ws7.s5;
            if (z) {
                n = false;
                ws7.e().m(i, new Object[0]);
            }
            ws7.e().m(i, new Object[0]);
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
            pm.i3(new rj0(this, (byte) 0), j);
        }
    }

    public final void o(List list, vj0 vj0Var) {
        if (j()) {
            fx6 fx6Var = new fx6((byte) 16, false);
            if (list != null && !list.isEmpty()) {
                HashSet hashSet = new HashSet();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    l59 l59Var = (l59) it.next();
                    if (!"play_pass_subs".equals(l59Var.b)) {
                        hashSet.add(l59Var.b);
                    }
                }
                if (hashSet.size() <= 1) {
                    tsg p = tsg.p(list);
                    fx6Var.b = p;
                    if (p != null) {
                        this.d.c(new m59(fx6Var), new uf0(vj0Var, (byte) 4));
                        return;
                    }
                    qf6.j("Product list must be set to a non empty list.");
                    return;
                }
                qf6.j("All products should be of the same product type.");
                return;
            }
            qf6.j("Product list cannot be empty.");
            return;
        }
        une.b("Billing: Controller should be ready for this call!");
    }

    public final void p(String str, f39 f39Var) {
        oj0 oj0Var = this.d;
        oj0Var.getClass();
        if (oj0.f(new lig(oj0Var, f39Var, str), 30000L, new hzg(oj0Var, f39Var, (byte) 16), oj0Var.r(), oj0Var.e()) == null) {
            zj0 u = oj0Var.u();
            oj0Var.x(25, 9, u);
            hsg hsgVar = tsg.b;
            f39Var.a(u, cvg.e);
        }
    }

    public final void q() {
        if (!j()) {
            try {
                h3h.a(this.c);
                if (!n21.b()) {
                    this.d.d(this);
                }
            } catch (Exception e) {
                qe4.g(e, true);
            }
        }
    }
}
