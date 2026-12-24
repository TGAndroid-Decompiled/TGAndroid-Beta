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
public final class xtd extends n37 {
    public static final ql6 f = new ql6("MRDiscoveryCallback", null);
    public final awb e;
    public final Map c = DesugarCollections.synchronizedMap(new HashMap());
    public final LinkedHashSet d = new LinkedHashSet();
    public final Set b = DesugarCollections.synchronizedSet(new LinkedHashSet());
    public final utd a = new utd(this);

    public xtd(Context context) {
        this.e = new awb(context, (byte) 13);
    }

    @Override
    public final void d(s37 s37Var) {
        f.b("MediaRouterDiscoveryCallback.onRouteAdded.", new Object[0]);
        o(s37Var, true);
    }

    @Override
    public final void e(s37 s37Var) {
        f.b("MediaRouterDiscoveryCallback.onRouteChanged.", new Object[0]);
        o(s37Var, true);
    }

    @Override
    public final void f(s37 s37Var) {
        f.b("MediaRouterDiscoveryCallback.onRouteRemoved.", new Object[0]);
        o(s37Var, false);
    }

    public final void m() {
        ql6 ql6Var = f;
        ql6Var.b(ho4.n(this.d.size(), "Starting RouteDiscovery with ", " IDs"), new Object[0]);
        ql6Var.b("appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(this.c.keySet())), new Object[0]);
        if (Looper.myLooper() == Looper.getMainLooper()) {
            n();
        } else {
            new yj9(Looper.getMainLooper(), (byte) 3).post(new btd(this, (byte) 1));
        }
    }

    public final void n() {
        awb awbVar = this.e;
        u37 u37Var = (u37) awbVar.c;
        if (u37Var == null) {
            u37Var = u37.d((Context) awbVar.b);
            awbVar.c = u37Var;
        }
        u37Var.h(this);
        synchronized (this.d) {
            Iterator it = this.d.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                String a = p9e.a(str);
                ArrayList<String> arrayList = new ArrayList<>();
                if (!arrayList.contains(a)) {
                    arrayList.add(a);
                }
                Bundle bundle = new Bundle();
                bundle.putStringArrayList("controlCategories", arrayList);
                m37 m37Var = new m37(bundle, arrayList);
                if (((otd) this.c.get(str)) == null) {
                    this.c.put(str, new otd(m37Var));
                }
                ql6 ql6Var = f;
                String a2 = p9e.a(str);
                ql6Var.b("Adding mediaRouter callback for control category " + a2, new Object[0]);
                awb awbVar2 = this.e;
                u37 u37Var2 = (u37) awbVar2.c;
                if (u37Var2 == null) {
                    u37Var2 = u37.d((Context) awbVar2.b);
                    awbVar2.c = u37Var2;
                }
                u37Var2.a(m37Var, this, 4);
            }
        }
        Map map = this.c;
        f.b("appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(map.keySet())), new Object[0]);
    }

    public final void o(s37 s37Var, boolean z) {
        boolean z2;
        Set z3;
        boolean remove;
        ql6 ql6Var = f;
        ql6Var.b("MediaRouterDiscoveryCallback.updateRouteToAppIds (add=%b) route %s", Boolean.valueOf(z), s37Var);
        synchronized (this.c) {
            ql6Var.b("appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(this.c.keySet())), new Object[0]);
            z2 = false;
            for (Map.Entry entry : this.c.entrySet()) {
                String str = (String) entry.getKey();
                otd otdVar = (otd) entry.getValue();
                if (s37Var.h(otdVar.b)) {
                    ql6 ql6Var2 = f;
                    if (z) {
                        ql6Var2.b("Adding/updating route for appId " + str, new Object[0]);
                        remove = otdVar.a.add(s37Var);
                        if (!remove) {
                            Log.w(ql6Var2.a, ql6Var2.d("Route " + String.valueOf(s37Var) + " already exists for appId " + str, new Object[0]));
                        }
                    } else {
                        ql6Var2.b("Removing route for appId " + str, new Object[0]);
                        remove = otdVar.a.remove(s37Var);
                        if (!remove) {
                            Log.w(ql6Var2.a, ql6Var2.d("Route " + String.valueOf(s37Var) + " already removed from appId " + str, new Object[0]));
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
                        otd otdVar2 = (otd) this.c.get(xkf.a(str2));
                        if (otdVar2 == null) {
                            int i = une.r;
                            z3 = iqe.G;
                        } else {
                            LinkedHashSet linkedHashSet = otdVar2.a;
                            int i2 = une.r;
                            Object[] array = linkedHashSet.toArray();
                            z3 = une.z(array.length, array);
                        }
                        if (!z3.isEmpty()) {
                            hashMap.put(str2, z3);
                        }
                    }
                }
                kqd.b(hashMap.entrySet());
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
