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
public final class x0e extends c87 {
    public static final jq6 f = new jq6("MRDiscoveryCallback", null);
    public final hsa e;
    public final Map c = DesugarCollections.synchronizedMap(new HashMap());
    public final LinkedHashSet d = new LinkedHashSet();
    public final Set b = DesugarCollections.synchronizedSet(new LinkedHashSet());
    public final u0e a = new u0e(this);

    public x0e(Context context) {
        this.e = new hsa(context, (byte) 18);
    }

    @Override
    public final void d(h87 h87Var) {
        f.b("MediaRouterDiscoveryCallback.onRouteAdded.", new Object[0]);
        o(h87Var, true);
    }

    @Override
    public final void e(h87 h87Var) {
        f.b("MediaRouterDiscoveryCallback.onRouteChanged.", new Object[0]);
        o(h87Var, true);
    }

    @Override
    public final void f(h87 h87Var) {
        f.b("MediaRouterDiscoveryCallback.onRouteRemoved.", new Object[0]);
        o(h87Var, false);
    }

    public final void m() {
        jq6 jq6Var = f;
        jq6Var.b(nk4.p(this.d.size(), "Starting RouteDiscovery with ", " IDs"), new Object[0]);
        jq6Var.b("appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(this.c.keySet())), new Object[0]);
        if (Looper.myLooper() == Looper.getMainLooper()) {
            n();
        } else {
            new yo9(Looper.getMainLooper(), (byte) 3).post(new b0e(this, (byte) 1));
        }
    }

    public final void n() {
        hsa hsaVar = this.e;
        j87 j87Var = (j87) hsaVar.c;
        if (j87Var == null) {
            j87Var = j87.d((Context) hsaVar.b);
            hsaVar.c = j87Var;
        }
        j87Var.h(this);
        synchronized (this.d) {
            Iterator it = this.d.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                String a = ehe.a(str);
                ArrayList<String> arrayList = new ArrayList<>();
                if (!arrayList.contains(a)) {
                    arrayList.add(a);
                }
                Bundle bundle = new Bundle();
                bundle.putStringArrayList("controlCategories", arrayList);
                b87 b87Var = new b87(bundle, arrayList);
                if (((o0e) this.c.get(str)) == null) {
                    this.c.put(str, new o0e(b87Var));
                }
                jq6 jq6Var = f;
                String a2 = ehe.a(str);
                jq6Var.b("Adding mediaRouter callback for control category " + a2, new Object[0]);
                hsa hsaVar2 = this.e;
                j87 j87Var2 = (j87) hsaVar2.c;
                if (j87Var2 == null) {
                    j87Var2 = j87.d((Context) hsaVar2.b);
                    hsaVar2.c = j87Var2;
                }
                j87Var2.a(b87Var, this, 4);
            }
        }
        Map map = this.c;
        f.b("appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(map.keySet())), new Object[0]);
    }

    public final void o(h87 h87Var, boolean z) {
        boolean z2;
        Set z3;
        boolean remove;
        jq6 jq6Var = f;
        jq6Var.b("MediaRouterDiscoveryCallback.updateRouteToAppIds (add=%b) route %s", Boolean.valueOf(z), h87Var);
        synchronized (this.c) {
            jq6Var.b("appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(this.c.keySet())), new Object[0]);
            z2 = false;
            for (Map.Entry entry : this.c.entrySet()) {
                String str = (String) entry.getKey();
                o0e o0eVar = (o0e) entry.getValue();
                if (h87Var.h(o0eVar.b)) {
                    jq6 jq6Var2 = f;
                    if (z) {
                        jq6Var2.b("Adding/updating route for appId " + str, new Object[0]);
                        remove = o0eVar.a.add(h87Var);
                        if (!remove) {
                            Log.w(jq6Var2.a, jq6Var2.d("Route " + String.valueOf(h87Var) + " already exists for appId " + str, new Object[0]));
                        }
                    } else {
                        jq6Var2.b("Removing route for appId " + str, new Object[0]);
                        remove = o0eVar.a.remove(h87Var);
                        if (!remove) {
                            Log.w(jq6Var2.a, jq6Var2.d("Route " + String.valueOf(h87Var) + " already removed from appId " + str, new Object[0]));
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
                        o0e o0eVar2 = (o0e) this.c.get(gsf.a(str2));
                        if (o0eVar2 == null) {
                            int i = sue.r;
                            z3 = gxe.J;
                        } else {
                            LinkedHashSet linkedHashSet = o0eVar2.a;
                            int i2 = sue.r;
                            Object[] array = linkedHashSet.toArray();
                            z3 = sue.z(array.length, array);
                        }
                        if (!z3.isEmpty()) {
                            hashMap.put(str2, z3);
                        }
                    }
                }
                mxd.b(hashMap.entrySet());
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
