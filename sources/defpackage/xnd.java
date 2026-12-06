package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
public final class xnd extends s07 {
    public static final zi6 f = new zi6("MRDiscoveryCallback", null);
    public final cxa e;
    public final Map c = DesugarCollections.synchronizedMap(new HashMap());
    public final LinkedHashSet d = new LinkedHashSet();
    public final Set b = DesugarCollections.synchronizedSet(new LinkedHashSet());
    public final und a = new und(this);

    public xnd(Context context) {
        this.e = new cxa(context, (byte) 16);
    }

    @Override
    public final void d(x07 x07Var) {
        f.b("MediaRouterDiscoveryCallback.onRouteAdded.", new Object[0]);
        o(x07Var, true);
    }

    @Override
    public final void e(x07 x07Var) {
        f.b("MediaRouterDiscoveryCallback.onRouteChanged.", new Object[0]);
        o(x07Var, true);
    }

    @Override
    public final void f(x07 x07Var) {
        f.b("MediaRouterDiscoveryCallback.onRouteRemoved.", new Object[0]);
        o(x07Var, false);
    }

    public final void m() {
        zi6 zi6Var = f;
        zi6Var.b(xg4.n(this.d.size(), "Starting RouteDiscovery with ", " IDs"), new Object[0]);
        zi6Var.b("appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(this.c.keySet())), new Object[0]);
        if (Looper.myLooper() == Looper.getMainLooper()) {
            n();
        } else {
            new ag9(Looper.getMainLooper(), (byte) 3).post(new bnd(this, (byte) 1));
        }
    }

    public final void n() {
        cxa cxaVar = this.e;
        z07 z07Var = (z07) cxaVar.c;
        if (z07Var == null) {
            z07Var = z07.d((Context) cxaVar.b);
            cxaVar.c = z07Var;
        }
        z07Var.h(this);
        synchronized (this.d) {
            Iterator it = this.d.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                String a = w3e.a(str);
                ArrayList<String> arrayList = new ArrayList<>();
                if (!arrayList.contains(a)) {
                    arrayList.add(a);
                }
                Bundle bundle = new Bundle();
                bundle.putStringArrayList("controlCategories", arrayList);
                r07 r07Var = new r07(bundle, arrayList);
                if (((ond) this.c.get(str)) == null) {
                    this.c.put(str, new ond(r07Var));
                }
                zi6 zi6Var = f;
                String a2 = w3e.a(str);
                zi6Var.b("Adding mediaRouter callback for control category " + a2, new Object[0]);
                cxa cxaVar2 = this.e;
                z07 z07Var2 = (z07) cxaVar2.c;
                if (z07Var2 == null) {
                    z07Var2 = z07.d((Context) cxaVar2.b);
                    cxaVar2.c = z07Var2;
                }
                z07Var2.a(r07Var, this, 4);
            }
        }
        Map map = this.c;
        f.b("appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(map.keySet())), new Object[0]);
    }

    public final void o(x07 x07Var, boolean z) {
        boolean z2;
        Set z3;
        boolean remove;
        zi6 zi6Var = f;
        zi6Var.b("MediaRouterDiscoveryCallback.updateRouteToAppIds (add=%b) route %s", Boolean.valueOf(z), x07Var);
        synchronized (this.c) {
            zi6Var.b("appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(this.c.keySet())), new Object[0]);
            z2 = false;
            for (Map.Entry entry : this.c.entrySet()) {
                String str = (String) entry.getKey();
                ond ondVar = (ond) entry.getValue();
                if (x07Var.h(ondVar.b)) {
                    zi6 zi6Var2 = f;
                    if (z) {
                        zi6Var2.b("Adding/updating route for appId " + str, new Object[0]);
                        remove = ondVar.a.add(x07Var);
                        if (!remove) {
                            Log.w(zi6Var2.a, zi6Var2.d("Route " + String.valueOf(x07Var) + " already exists for appId " + str, new Object[0]));
                        }
                    } else {
                        zi6Var2.b("Removing route for appId " + str, new Object[0]);
                        remove = ondVar.a.remove(x07Var);
                        if (!remove) {
                            Log.w(zi6Var2.a, zi6Var2.d("Route " + String.valueOf(x07Var) + " already removed from appId " + str, new Object[0]));
                        }
                    }
                    z2 = remove;
                }
            }
        }
        if (z2) {
            f.b("Invoking callback.onRouteUpdated.", new Object[0]);
            synchronized (this.b) {
                HashMap hashMap = new HashMap();
                synchronized (this.c) {
                    for (String str2 : this.c.keySet()) {
                        ond ondVar2 = (ond) this.c.get(xef.a(str2));
                        if (ondVar2 == null) {
                            int i = the.r;
                            z3 = ike.G;
                        } else {
                            LinkedHashSet linkedHashSet = ondVar2.a;
                            int i2 = the.r;
                            Object[] array = linkedHashSet.toArray();
                            z3 = the.z(array.length, array);
                        }
                        if (!z3.isEmpty()) {
                            hashMap.put(str2, z3);
                        }
                    }
                }
                kkd.b(hashMap.entrySet());
                Iterator it = this.b.iterator();
                if (it.hasNext()) {
                    if (it.next() == null) {
                        throw null;
                    }
                    throw new ClassCastException();
                }
            }
        }
    }
}
