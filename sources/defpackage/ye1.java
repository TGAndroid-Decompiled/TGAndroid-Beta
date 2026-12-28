package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkRequest;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import j$.util.DesugarCollections;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import org.telegram.messenger.chromecast.ChromecastOptionsProvider;
public final class ye1 {
    public static final el6 l = new el6("CastContext", null);
    public static final Object m = new Object();
    public static volatile ye1 n;
    public final Context a;
    public final v9g b;
    public final hia c;
    public final i8g d;
    public final bf1 e;
    public final hf4 f;
    public final y8g g;
    public final adg h;
    public final List i;
    public final dgg j;
    public final n9g k;

    public ye1(Context context, bf1 bf1Var, List list, ueg uegVar, hf4 hf4Var) {
        zag zagVar;
        wcg wcgVar;
        nei neiVar;
        nei neiVar2;
        LinkProperties linkProperties;
        this.a = context;
        this.e = bf1Var;
        this.f = hf4Var;
        this.i = list;
        this.h = new adg(context);
        this.j = uegVar.e;
        if (!TextUtils.isEmpty(bf1Var.a)) {
            this.k = new n9g(context, bf1Var, uegVar);
        } else {
            this.k = null;
        }
        HashMap hashMap = new HashMap();
        n9g n9gVar = this.k;
        if (n9gVar != null) {
            hashMap.put(n9gVar.b, n9gVar.c);
        }
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                n9g n9gVar2 = (n9g) it.next();
                dvh.i(n9gVar2, "Additional SessionProvider must not be null.");
                String str = n9gVar2.b;
                dvh.g(str, "Category for SessionProvider must not be null or empty string.");
                dvh.a("SessionProvider for category " + str + " already added", !hashMap.containsKey(str));
                hashMap.put(str, n9gVar2.c);
            }
        }
        bf1Var.J = new pyh(1);
        try {
            v9g a = c9g.a(context, bf1Var, uegVar, hashMap);
            this.b = a;
            try {
                l9g l9gVar = (l9g) a;
                Parcel T = l9gVar.T(l9gVar.R(), 6);
                IBinder readStrongBinder = T.readStrongBinder();
                if (readStrongBinder == null) {
                    zagVar = 0;
                } else {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.IDiscoveryManager");
                    if (queryLocalInterface instanceof zag) {
                        zagVar = (zag) queryLocalInterface;
                    } else {
                        zagVar = new o1g(readStrongBinder, "com.google.android.gms.cast.framework.IDiscoveryManager", (byte) 3);
                    }
                }
                T.recycle();
                this.d = new i8g(zagVar);
                try {
                    l9g l9gVar2 = (l9g) a;
                    Parcel T2 = l9gVar2.T(l9gVar2.R(), 5);
                    IBinder readStrongBinder2 = T2.readStrongBinder();
                    if (readStrongBinder2 == null) {
                        wcgVar = 0;
                    } else {
                        IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("com.google.android.gms.cast.framework.ISessionManager");
                        if (queryLocalInterface2 instanceof wcg) {
                            wcgVar = (wcg) queryLocalInterface2;
                        } else {
                            wcgVar = new o1g(readStrongBinder2, "com.google.android.gms.cast.framework.ISessionManager", (byte) 3);
                        }
                    }
                    T2.recycle();
                    hia hiaVar = new hia(wcgVar, context);
                    this.c = hiaVar;
                    dvh.g("PrecacheManager", "The log tag cannot be null or empty.");
                    dgg dggVar = this.j;
                    if (dggVar != null) {
                        dggVar.f = hiaVar;
                        dggVar.c.post(new ofg(dggVar, (byte) 1));
                    }
                    ExecutorService newFixedThreadPool = Executors.newFixedThreadPool(3);
                    if (newFixedThreadPool instanceof nei) {
                        neiVar2 = (nei) newFixedThreadPool;
                    } else {
                        if (newFixedThreadPool instanceof ScheduledExecutorService) {
                            neiVar = new afi((ScheduledExecutorService) newFixedThreadPool);
                        } else {
                            neiVar = new nei(newFixedThreadPool);
                        }
                        neiVar2 = neiVar;
                    }
                    sqg sqgVar = new sqg(context, neiVar2);
                    dvh.g("BaseNetUtils", "The log tag cannot be null or empty.");
                    ConnectivityManager connectivityManager = sqgVar.c;
                    sqg.j.b("Start monitoring connectivity changes", new Object[0]);
                    if (!sqgVar.f && connectivityManager != null && pe.b(sqgVar.g, "android.permission.ACCESS_NETWORK_STATE") == 0) {
                        Network activeNetwork = connectivityManager.getActiveNetwork();
                        if (activeNetwork != null && (linkProperties = connectivityManager.getLinkProperties(activeNetwork)) != null) {
                            sqgVar.a(activeNetwork, linkProperties);
                        }
                        connectivityManager.registerNetworkCallback(new NetworkRequest.Builder().addTransportType(1).build(), sqgVar.b);
                        sqgVar.f = true;
                    }
                    y8g y8gVar = new y8g();
                    this.g = y8gVar;
                    try {
                        l9g l9gVar3 = (l9g) a;
                        Parcel R = l9gVar3.R();
                        pig.d(R, y8gVar);
                        l9gVar3.V(R, 3);
                        y8gVar.b.add(this.h.a);
                        if (!DesugarCollections.unmodifiableList(bf1Var.x).isEmpty()) {
                            el6 el6Var = l;
                            Log.i(el6Var.a, el6Var.d("Setting Route Discovery for appIds: ".concat(String.valueOf(DesugarCollections.unmodifiableList(this.e.x))), new Object[0]));
                            adg adgVar = this.h;
                            List<String> unmodifiableList = DesugarCollections.unmodifiableList(this.e.x);
                            adgVar.getClass();
                            adg.f.b(rh4.p(unmodifiableList.size(), "SetRouteDiscovery for ", " IDs"), new Object[0]);
                            LinkedHashSet<String> linkedHashSet = new LinkedHashSet();
                            for (String str2 : unmodifiableList) {
                                linkedHashSet.add(k5i.a(str2));
                            }
                            adg.f.b("resetting routes. appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(adgVar.c.keySet())), new Object[0]);
                            HashMap hashMap2 = new HashMap();
                            synchronized (adgVar.c) {
                                for (String str3 : linkedHashSet) {
                                    rcg rcgVar = (rcg) adgVar.c.get(k5i.a(str3));
                                    if (rcgVar != null) {
                                        hashMap2.put(str3, rcgVar);
                                    }
                                }
                                adgVar.c.clear();
                                adgVar.c.putAll(hashMap2);
                            }
                            adg.f.b("Routes reset. appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(adgVar.c.keySet())), new Object[0]);
                            synchronized (adgVar.d) {
                                adgVar.d.clear();
                                adgVar.d.addAll(linkedHashSet);
                            }
                            adgVar.m();
                        }
                        hf4Var.m(new String[]{"com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_ENABLED", "com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_MODE", "com.google.android.gms.cast.FLAG_FIRELOG_UPLOAD_MODE", "com.google.android.gms.cast.FLAG_ANALYTICS_LOGGING_BUCKET_SIZE", "com.google.android.gms.cast.FLAG_CLIENT_FEATURE_USAGE_ANALYTICS_ENABLED"}).addOnSuccessListener(new zfg(this));
                        xee b = yee.b();
                        b.a = new afe(hf4Var, new String[]{"com.google.android.gms.cast.MAP_CAST_STATUS_CODES_TO_CAST_REASON_CODES"}, (byte) 16);
                        b.c = new sc4[]{bhg.d};
                        b.b = false;
                        b.d = (char) 8427;
                        hf4Var.e(0, b.a()).addOnSuccessListener(new pef(this));
                    } catch (RemoteException e) {
                        as3.e("Failed to call addAppVisibilityListener", e);
                        throw null;
                    }
                } catch (RemoteException e2) {
                    as3.e("Failed to call getSessionManagerImpl", e2);
                    throw null;
                }
            } catch (RemoteException e3) {
                as3.e("Failed to call getDiscoveryManagerImpl", e3);
                throw null;
            }
        } catch (RemoteException e4) {
            as3.e("Failed to call newCastContextImpl", e4);
            throw null;
        }
    }

    public static ye1 c(Context context) {
        dvh.e("Must be called from the main thread.");
        if (n == null) {
            synchronized (m) {
                if (n == null) {
                    Context applicationContext = context.getApplicationContext();
                    ChromecastOptionsProvider d = d(applicationContext);
                    bf1 castOptions = d.getCastOptions(applicationContext);
                    ?? t75Var = new t75(applicationContext, hf4.u, jp.g, s75.c);
                    try {
                        n = new ye1(applicationContext, castOptions, d.getAdditionalSessionProviders(applicationContext), new ueg(applicationContext, q27.d(applicationContext), castOptions, t75Var), t75Var);
                    } catch (nn7 e) {
                        throw new RuntimeException(e);
                    }
                }
            }
        }
        return n;
    }

    public static ChromecastOptionsProvider d(Context context) {
        try {
            cl0 a = a1g.a(context);
            Bundle bundle = a.a.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
            if (bundle == null) {
                l.c(new Object[0]);
            }
            String string = bundle.getString("com.google.android.gms.cast.framework.OPTIONS_PROVIDER_CLASS_NAME");
            if (string != null) {
                return (ChromecastOptionsProvider) Class.forName(string).asSubclass(ChromecastOptionsProvider.class).getDeclaredConstructor(null).newInstance(null);
            }
            throw new IllegalStateException("The fully qualified name of the implementation of OptionsProvider must be provided as a metadata in the AndroidManifest.xml with key com.google.android.gms.cast.framework.OPTIONS_PROVIDER_CLASS_NAME.");
        } catch (PackageManager.NameNotFoundException | ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | NullPointerException | InvocationTargetException e) {
            as3.e("Failed to initialize CastContext.", e);
            return null;
        }
    }

    public final i27 a() {
        dvh.e("Must be called from the main thread.");
        try {
            l9g l9gVar = (l9g) this.b;
            Parcel T = l9gVar.T(l9gVar.R(), 1);
            T.recycle();
            return i27.b((Bundle) pig.a(T, Bundle.CREATOR));
        } catch (RemoteException e) {
            l.a(e, "Unable to call %s on %s.", "getMergedSelectorAsBundle", v9g.class.getSimpleName());
            return null;
        }
    }

    public final hia b() {
        dvh.e("Must be called from the main thread.");
        return this.c;
    }
}
