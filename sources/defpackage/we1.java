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
public final class we1 {
    public static final cl6 l = new cl6("CastContext", null);
    public static final Object m = new Object();
    public static volatile we1 n;
    public final Context a;
    public final hnd b;
    public final hja c;
    public final rld d;
    public final ze1 e;
    public final qe4 f;
    public final kmd g;
    public final nqd h;
    public final List i;
    public final std j;
    public final zmd k;

    public we1(Context context, ze1 ze1Var, List list, ksd ksdVar, qe4 qe4Var) {
        lod lodVar;
        jqd jqdVar;
        fsf fsfVar;
        fsf fsfVar2;
        LinkProperties linkProperties;
        this.a = context;
        this.e = ze1Var;
        this.f = qe4Var;
        this.i = list;
        this.h = new nqd(context);
        this.j = ksdVar.e;
        if (!TextUtils.isEmpty(ze1Var.a)) {
            this.k = new zmd(context, ze1Var, ksdVar);
        } else {
            this.k = null;
        }
        HashMap hashMap = new HashMap();
        zmd zmdVar = this.k;
        if (zmdVar != null) {
            hashMap.put(zmdVar.b, zmdVar.c);
        }
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                zmd zmdVar2 = (zmd) it.next();
                l7f.i(zmdVar2, "Additional SessionProvider must not be null.");
                String str = zmdVar2.b;
                l7f.g(str, "Category for SessionProvider must not be null or empty string.");
                l7f.a("SessionProvider for category " + str + " already added", !hashMap.containsKey(str));
                hashMap.put(str, zmdVar2.c);
            }
        }
        ze1Var.G = new gcf(1);
        try {
            hnd a = omd.a(context, ze1Var, ksdVar, hashMap);
            this.b = a;
            try {
                xmd xmdVar = (xmd) a;
                Parcel T = xmdVar.T(xmdVar.R(), 6);
                IBinder readStrongBinder = T.readStrongBinder();
                if (readStrongBinder == null) {
                    lodVar = 0;
                } else {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.IDiscoveryManager");
                    if (queryLocalInterface instanceof lod) {
                        lodVar = (lod) queryLocalInterface;
                    } else {
                        lodVar = new wed(readStrongBinder, "com.google.android.gms.cast.framework.IDiscoveryManager", (byte) 3);
                    }
                }
                T.recycle();
                this.d = new rld(lodVar);
                try {
                    xmd xmdVar2 = (xmd) a;
                    Parcel T2 = xmdVar2.T(xmdVar2.R(), 5);
                    IBinder readStrongBinder2 = T2.readStrongBinder();
                    if (readStrongBinder2 == null) {
                        jqdVar = 0;
                    } else {
                        IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("com.google.android.gms.cast.framework.ISessionManager");
                        if (queryLocalInterface2 instanceof jqd) {
                            jqdVar = (jqd) queryLocalInterface2;
                        } else {
                            jqdVar = new wed(readStrongBinder2, "com.google.android.gms.cast.framework.ISessionManager", (byte) 3);
                        }
                    }
                    T2.recycle();
                    hja hjaVar = new hja(jqdVar, context);
                    this.c = hjaVar;
                    l7f.g("PrecacheManager", "The log tag cannot be null or empty.");
                    std stdVar = this.j;
                    if (stdVar != null) {
                        stdVar.f = hjaVar;
                        stdVar.c.post(new etd(stdVar, (byte) 1));
                    }
                    ExecutorService newFixedThreadPool = Executors.newFixedThreadPool(3);
                    if (newFixedThreadPool instanceof fsf) {
                        fsfVar2 = (fsf) newFixedThreadPool;
                    } else {
                        if (newFixedThreadPool instanceof ScheduledExecutorService) {
                            fsfVar = new ssf((ScheduledExecutorService) newFixedThreadPool);
                        } else {
                            fsfVar = new fsf(newFixedThreadPool);
                        }
                        fsfVar2 = fsfVar;
                    }
                    i4e i4eVar = new i4e(context, fsfVar2);
                    l7f.g("BaseNetUtils", "The log tag cannot be null or empty.");
                    ConnectivityManager connectivityManager = i4eVar.c;
                    i4e.j.b("Start monitoring connectivity changes", new Object[0]);
                    if (!i4eVar.f && connectivityManager != null && td.b(i4eVar.g, "android.permission.ACCESS_NETWORK_STATE") == 0) {
                        Network activeNetwork = connectivityManager.getActiveNetwork();
                        if (activeNetwork != null && (linkProperties = connectivityManager.getLinkProperties(activeNetwork)) != null) {
                            i4eVar.a(activeNetwork, linkProperties);
                        }
                        connectivityManager.registerNetworkCallback(new NetworkRequest.Builder().addTransportType(1).build(), i4eVar.b);
                        i4eVar.f = true;
                    }
                    kmd kmdVar = new kmd();
                    this.g = kmdVar;
                    try {
                        xmd xmdVar3 = (xmd) a;
                        Parcel R = xmdVar3.R();
                        cwd.d(R, kmdVar);
                        xmdVar3.V(R, 3);
                        kmdVar.b.add(this.h.a);
                        if (!DesugarCollections.unmodifiableList(ze1Var.x).isEmpty()) {
                            cl6 cl6Var = l;
                            Log.i(cl6Var.a, cl6Var.d("Setting Route Discovery for appIds: ".concat(String.valueOf(DesugarCollections.unmodifiableList(this.e.x))), new Object[0]));
                            nqd nqdVar = this.h;
                            List<String> unmodifiableList = DesugarCollections.unmodifiableList(this.e.x);
                            nqdVar.getClass();
                            nqd.f.b(jo4.n(unmodifiableList.size(), "SetRouteDiscovery for ", " IDs"), new Object[0]);
                            LinkedHashSet<String> linkedHashSet = new LinkedHashSet();
                            for (String str2 : unmodifiableList) {
                                linkedHashSet.add(ohf.a(str2));
                            }
                            nqd.f.b("resetting routes. appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(nqdVar.c.keySet())), new Object[0]);
                            HashMap hashMap2 = new HashMap();
                            synchronized (nqdVar.c) {
                                for (String str3 : linkedHashSet) {
                                    eqd eqdVar = (eqd) nqdVar.c.get(ohf.a(str3));
                                    if (eqdVar != null) {
                                        hashMap2.put(str3, eqdVar);
                                    }
                                }
                                nqdVar.c.clear();
                                nqdVar.c.putAll(hashMap2);
                            }
                            nqd.f.b("Routes reset. appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(nqdVar.c.keySet())), new Object[0]);
                            synchronized (nqdVar.d) {
                                nqdVar.d.clear();
                                nqdVar.d.addAll(linkedHashSet);
                            }
                            nqdVar.m();
                        }
                        qe4Var.m(new String[]{"com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_ENABLED", "com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_MODE", "com.google.android.gms.cast.FLAG_FIRELOG_UPLOAD_MODE", "com.google.android.gms.cast.FLAG_ANALYTICS_LOGGING_BUCKET_SIZE", "com.google.android.gms.cast.FLAG_CLIENT_FEATURE_USAGE_ANALYTICS_ENABLED"}).addOnSuccessListener(new o1e(this));
                        aub b = bub.b();
                        b.a = new xid(qe4Var, new String[]{"com.google.android.gms.cast.MAP_CAST_STATUS_CODES_TO_CAST_REASON_CODES"}, (byte) 8);
                        b.c = new yb4[]{fud.d};
                        b.b = false;
                        b.d = (char) 8427;
                        qe4Var.e(0, b.a()).addOnSuccessListener(new ukd(this));
                    } catch (RemoteException e) {
                        wu3.f("Failed to call addAppVisibilityListener", e);
                        throw null;
                    }
                } catch (RemoteException e2) {
                    wu3.f("Failed to call getSessionManagerImpl", e2);
                    throw null;
                }
            } catch (RemoteException e3) {
                wu3.f("Failed to call getDiscoveryManagerImpl", e3);
                throw null;
            }
        } catch (RemoteException e4) {
            wu3.f("Failed to call newCastContextImpl", e4);
            throw null;
        }
    }

    public static we1 c(Context context) {
        l7f.e("Must be called from the main thread.");
        if (n == null) {
            synchronized (m) {
                if (n == null) {
                    Context applicationContext = context.getApplicationContext();
                    ChromecastOptionsProvider d = d(applicationContext);
                    ze1 castOptions = d.getCastOptions(applicationContext);
                    ?? d65Var = new d65(applicationContext, qe4.u, xo.g, c65.c);
                    try {
                        n = new we1(applicationContext, castOptions, d.getAdditionalSessionProviders(applicationContext), new ksd(applicationContext, p27.d(applicationContext), castOptions, d65Var), d65Var);
                    } catch (pn7 e) {
                        throw new RuntimeException(e);
                    }
                }
            }
        }
        return n;
    }

    public static ChromecastOptionsProvider d(Context context) {
        try {
            q53 a = jed.a(context);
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
            wu3.f("Failed to initialize CastContext.", e);
            return null;
        }
    }

    public final h27 a() {
        l7f.e("Must be called from the main thread.");
        try {
            xmd xmdVar = (xmd) this.b;
            Parcel T = xmdVar.T(xmdVar.R(), 1);
            T.recycle();
            return h27.b((Bundle) cwd.a(T, Bundle.CREATOR));
        } catch (RemoteException e) {
            l.a(e, "Unable to call %s on %s.", "getMergedSelectorAsBundle", hnd.class.getSimpleName());
            return null;
        }
    }

    public final hja b() {
        l7f.e("Must be called from the main thread.");
        return this.c;
    }
}
