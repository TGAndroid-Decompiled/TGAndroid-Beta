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
public final class zkd extends hz6 {
    public static final oh6 f = new oh6("MRDiscoveryCallback", null);
    public final thb e;
    public final Map c = DesugarCollections.synchronizedMap(new HashMap());
    public final LinkedHashSet d = new LinkedHashSet();
    public final Set b = DesugarCollections.synchronizedSet(new LinkedHashSet());
    public final wkd a = new wkd(this);

    public zkd(Context context) {
        this.e = new thb(context);
    }

    @Override
    public final void d(mz6 mz6Var) {
        f.b("MediaRouterDiscoveryCallback.onRouteAdded.", new Object[0]);
        o(mz6Var, true);
    }

    @Override
    public final void e(mz6 mz6Var) {
        f.b("MediaRouterDiscoveryCallback.onRouteChanged.", new Object[0]);
        o(mz6Var, true);
    }

    @Override
    public final void f(mz6 mz6Var) {
        f.b("MediaRouterDiscoveryCallback.onRouteRemoved.", new Object[0]);
        o(mz6Var, false);
    }

    public final void m() {
        oh6 oh6Var = f;
        oh6Var.b(nf4.o(this.d.size(), "Starting RouteDiscovery with ", " IDs"), new Object[0]);
        oh6Var.b("appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(this.c.keySet())), new Object[0]);
        if (Looper.myLooper() == Looper.getMainLooper()) {
            n();
        } else {
            new rd9(Looper.getMainLooper(), (byte) 3).post(new dkd(this, (byte) 1));
        }
    }

    public final void n() {
        thb thbVar = this.e;
        oz6 oz6Var = (oz6) thbVar.c;
        if (oz6Var == null) {
            oz6Var = oz6.d((Context) thbVar.b);
            thbVar.c = oz6Var;
        }
        oz6Var.h(this);
        synchronized (this.d) {
            Iterator it = this.d.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                String a = y0e.a(str);
                ArrayList<String> arrayList = new ArrayList<>();
                if (!arrayList.contains(a)) {
                    arrayList.add(a);
                }
                Bundle bundle = new Bundle();
                bundle.putStringArrayList("controlCategories", arrayList);
                gz6 gz6Var = new gz6(bundle, arrayList);
                if (((qkd) this.c.get(str)) == null) {
                    this.c.put(str, new qkd(gz6Var));
                }
                oh6 oh6Var = f;
                String a2 = y0e.a(str);
                oh6Var.b("Adding mediaRouter callback for control category " + a2, new Object[0]);
                thb thbVar2 = this.e;
                oz6 oz6Var2 = (oz6) thbVar2.c;
                if (oz6Var2 == null) {
                    oz6Var2 = oz6.d((Context) thbVar2.b);
                    thbVar2.c = oz6Var2;
                }
                oz6Var2.a(gz6Var, this, 4);
            }
        }
        Map map = this.c;
        f.b("appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(map.keySet())), new Object[0]);
    }

    public final void o(mz6 mz6Var, boolean z) {
        boolean z2;
        Set z3;
        boolean remove;
        oh6 oh6Var = f;
        oh6Var.b("MediaRouterDiscoveryCallback.updateRouteToAppIds (add=%b) route %s", Boolean.valueOf(z), mz6Var);
        synchronized (this.c) {
            oh6Var.b("appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(this.c.keySet())), new Object[0]);
            z2 = false;
            for (Map.Entry entry : this.c.entrySet()) {
                String str = (String) entry.getKey();
                qkd qkdVar = (qkd) entry.getValue();
                if (mz6Var.h(qkdVar.b)) {
                    oh6 oh6Var2 = f;
                    if (z) {
                        oh6Var2.b("Adding/updating route for appId " + str, new Object[0]);
                        remove = qkdVar.a.add(mz6Var);
                        if (!remove) {
                            Log.w(oh6Var2.a, oh6Var2.d("Route " + String.valueOf(mz6Var) + " already exists for appId " + str, new Object[0]));
                        }
                    } else {
                        oh6Var2.b("Removing route for appId " + str, new Object[0]);
                        remove = qkdVar.a.remove(mz6Var);
                        if (!remove) {
                            Log.w(oh6Var2.a, oh6Var2.d("Route " + String.valueOf(mz6Var) + " already removed from appId " + str, new Object[0]));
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
                        qkd qkdVar2 = (qkd) this.c.get(wbf.a(str2));
                        if (qkdVar2 == null) {
                            int i = wee.r;
                            z3 = lhe.G;
                        } else {
                            LinkedHashSet linkedHashSet = qkdVar2.a;
                            int i2 = wee.r;
                            Object[] array = linkedHashSet.toArray();
                            z3 = wee.z(array.length, array);
                        }
                        if (!z3.isEmpty()) {
                            hashMap.put(str2, z3);
                        }
                    }
                }
                nhd.b(hashMap.entrySet());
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
