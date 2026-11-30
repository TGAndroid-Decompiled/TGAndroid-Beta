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
public final class zjd extends jy6 {
    public static final rg6 f = new rg6("MRDiscoveryCallback", null);
    public final gbb e;
    public final Map c = DesugarCollections.synchronizedMap(new HashMap());
    public final LinkedHashSet d = new LinkedHashSet();
    public final Set b = DesugarCollections.synchronizedSet(new LinkedHashSet());
    public final wjd a = new wjd(this);

    public zjd(Context context) {
        this.e = new gbb(context);
    }

    @Override
    public final void d(oy6 oy6Var) {
        f.b("MediaRouterDiscoveryCallback.onRouteAdded.", new Object[0]);
        o(oy6Var, true);
    }

    @Override
    public final void e(oy6 oy6Var) {
        f.b("MediaRouterDiscoveryCallback.onRouteChanged.", new Object[0]);
        o(oy6Var, true);
    }

    @Override
    public final void f(oy6 oy6Var) {
        f.b("MediaRouterDiscoveryCallback.onRouteRemoved.", new Object[0]);
        o(oy6Var, false);
    }

    public final void m() {
        rg6 rg6Var = f;
        rg6Var.b(se4.o(this.d.size(), "Starting RouteDiscovery with ", " IDs"), new Object[0]);
        rg6Var.b("appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(this.c.keySet())), new Object[0]);
        if (Looper.myLooper() == Looper.getMainLooper()) {
            n();
        } else {
            new qc9(Looper.getMainLooper(), (byte) 3).post(new djd(this, (byte) 1));
        }
    }

    public final void n() {
        gbb gbbVar = this.e;
        qy6 qy6Var = (qy6) gbbVar.c;
        if (qy6Var == null) {
            qy6Var = qy6.d((Context) gbbVar.b);
            gbbVar.c = qy6Var;
        }
        qy6Var.h(this);
        synchronized (this.d) {
            Iterator it = this.d.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                String a = yzd.a(str);
                ArrayList<String> arrayList = new ArrayList<>();
                if (!arrayList.contains(a)) {
                    arrayList.add(a);
                }
                Bundle bundle = new Bundle();
                bundle.putStringArrayList("controlCategories", arrayList);
                iy6 iy6Var = new iy6(bundle, arrayList);
                if (((qjd) this.c.get(str)) == null) {
                    this.c.put(str, new qjd(iy6Var));
                }
                rg6 rg6Var = f;
                String a2 = yzd.a(str);
                rg6Var.b("Adding mediaRouter callback for control category " + a2, new Object[0]);
                gbb gbbVar2 = this.e;
                qy6 qy6Var2 = (qy6) gbbVar2.c;
                if (qy6Var2 == null) {
                    qy6Var2 = qy6.d((Context) gbbVar2.b);
                    gbbVar2.c = qy6Var2;
                }
                qy6Var2.a(iy6Var, this, 4);
            }
        }
        Map map = this.c;
        f.b("appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(map.keySet())), new Object[0]);
    }

    public final void o(oy6 oy6Var, boolean z) {
        boolean z2;
        Set z3;
        boolean remove;
        rg6 rg6Var = f;
        rg6Var.b("MediaRouterDiscoveryCallback.updateRouteToAppIds (add=%b) route %s", Boolean.valueOf(z), oy6Var);
        synchronized (this.c) {
            rg6Var.b("appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(this.c.keySet())), new Object[0]);
            z2 = false;
            for (Map.Entry entry : this.c.entrySet()) {
                String str = (String) entry.getKey();
                qjd qjdVar = (qjd) entry.getValue();
                if (oy6Var.h(qjdVar.b)) {
                    rg6 rg6Var2 = f;
                    if (z) {
                        rg6Var2.b("Adding/updating route for appId " + str, new Object[0]);
                        remove = qjdVar.a.add(oy6Var);
                        if (!remove) {
                            Log.w(rg6Var2.a, rg6Var2.d("Route " + String.valueOf(oy6Var) + " already exists for appId " + str, new Object[0]));
                        }
                    } else {
                        rg6Var2.b("Removing route for appId " + str, new Object[0]);
                        remove = qjdVar.a.remove(oy6Var);
                        if (!remove) {
                            Log.w(rg6Var2.a, rg6Var2.d("Route " + String.valueOf(oy6Var) + " already removed from appId " + str, new Object[0]));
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
                        qjd qjdVar2 = (qjd) this.c.get(waf.a(str2));
                        if (qjdVar2 == null) {
                            int i = xde.r;
                            z3 = mge.G;
                        } else {
                            LinkedHashSet linkedHashSet = qjdVar2.a;
                            int i2 = xde.r;
                            Object[] array = linkedHashSet.toArray();
                            z3 = xde.z(array.length, array);
                        }
                        if (!z3.isEmpty()) {
                            hashMap.put(str2, z3);
                        }
                    }
                }
                ngd.b(hashMap.entrySet());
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
