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
public final class wd1 {
    public static final oh6 l = new oh6("CastContext", null);
    public static final Object m = new Object();
    public static volatile wd1 n;
    public final Context a;
    public final yhd b;
    public final zea c;
    public final igd d;
    public final zd1 e;
    public final nc4 f;
    public final bhd g;
    public final dld h;
    public final List i;
    public final jod j;
    public final qhd k;

    public wd1(Context context, zd1 zd1Var, List list, bnd bndVar, nc4 nc4Var) {
        cjd cjdVar;
        zkd zkdVar;
        vmf vmfVar;
        vmf vmfVar2;
        LinkProperties linkProperties;
        this.a = context;
        this.e = zd1Var;
        this.f = nc4Var;
        this.i = list;
        this.h = new dld(context);
        this.j = bndVar.e;
        if (!TextUtils.isEmpty(zd1Var.a)) {
            this.k = new qhd(context, zd1Var, bndVar);
        } else {
            this.k = null;
        }
        HashMap hashMap = new HashMap();
        qhd qhdVar = this.k;
        if (qhdVar != null) {
            hashMap.put(qhdVar.b, qhdVar.c);
        }
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                qhd qhdVar2 = (qhd) it.next();
                x1f.i(qhdVar2, "Additional SessionProvider must not be null.");
                String str = qhdVar2.b;
                x1f.g(str, "Category for SessionProvider must not be null or empty string.");
                x1f.a("SessionProvider for category " + str + " already added", !hashMap.containsKey(str));
                hashMap.put(str, qhdVar2.c);
            }
        }
        zd1Var.G = new x6f(1);
        try {
            yhd a = fhd.a(context, zd1Var, bndVar, hashMap);
            this.b = a;
            try {
                ohd ohdVar = (ohd) a;
                Parcel T = ohdVar.T(ohdVar.R(), 6);
                IBinder readStrongBinder = T.readStrongBinder();
                if (readStrongBinder == null) {
                    cjdVar = 0;
                } else {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.IDiscoveryManager");
                    if (queryLocalInterface instanceof cjd) {
                        cjdVar = (cjd) queryLocalInterface;
                    } else {
                        cjdVar = new o9d(readStrongBinder, "com.google.android.gms.cast.framework.IDiscoveryManager", (byte) 3);
                    }
                }
                T.recycle();
                this.d = new igd(cjdVar);
                try {
                    ohd ohdVar2 = (ohd) a;
                    Parcel T2 = ohdVar2.T(ohdVar2.R(), 5);
                    IBinder readStrongBinder2 = T2.readStrongBinder();
                    if (readStrongBinder2 == null) {
                        zkdVar = 0;
                    } else {
                        IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("com.google.android.gms.cast.framework.ISessionManager");
                        if (queryLocalInterface2 instanceof zkd) {
                            zkdVar = (zkd) queryLocalInterface2;
                        } else {
                            zkdVar = new o9d(readStrongBinder2, "com.google.android.gms.cast.framework.ISessionManager", (byte) 3);
                        }
                    }
                    T2.recycle();
                    zea zeaVar = new zea(zkdVar, context);
                    this.c = zeaVar;
                    x1f.g("PrecacheManager", "The log tag cannot be null or empty.");
                    jod jodVar = this.j;
                    if (jodVar != null) {
                        jodVar.f = zeaVar;
                        jodVar.c.post(new vnd(jodVar, (byte) 1));
                    }
                    ExecutorService newFixedThreadPool = Executors.newFixedThreadPool(3);
                    if (newFixedThreadPool instanceof vmf) {
                        vmfVar2 = (vmf) newFixedThreadPool;
                    } else {
                        if (newFixedThreadPool instanceof ScheduledExecutorService) {
                            vmfVar = new inf((ScheduledExecutorService) newFixedThreadPool);
                        } else {
                            vmfVar = new vmf(newFixedThreadPool);
                        }
                        vmfVar2 = vmfVar;
                    }
                    yyd yydVar = new yyd(context, vmfVar2);
                    x1f.g("BaseNetUtils", "The log tag cannot be null or empty.");
                    ConnectivityManager connectivityManager = yydVar.c;
                    yyd.j.b("Start monitoring connectivity changes", new Object[0]);
                    if (!yydVar.f && connectivityManager != null && qr.b(yydVar.g, "android.permission.ACCESS_NETWORK_STATE") == 0) {
                        Network activeNetwork = connectivityManager.getActiveNetwork();
                        if (activeNetwork != null && (linkProperties = connectivityManager.getLinkProperties(activeNetwork)) != null) {
                            yydVar.a(activeNetwork, linkProperties);
                        }
                        connectivityManager.registerNetworkCallback(new NetworkRequest.Builder().addTransportType(1).build(), yydVar.b);
                        yydVar.f = true;
                    }
                    bhd bhdVar = new bhd();
                    this.g = bhdVar;
                    try {
                        ohd ohdVar3 = (ohd) a;
                        Parcel R = ohdVar3.R();
                        tqd.d(R, bhdVar);
                        ohdVar3.V(R, 3);
                        bhdVar.b.add(this.h.a);
                        if (!DesugarCollections.unmodifiableList(zd1Var.x).isEmpty()) {
                            oh6 oh6Var = l;
                            Log.i(oh6Var.a, oh6Var.d("Setting Route Discovery for appIds: ".concat(String.valueOf(DesugarCollections.unmodifiableList(this.e.x))), new Object[0]));
                            dld dldVar = this.h;
                            List<String> unmodifiableList = DesugarCollections.unmodifiableList(this.e.x);
                            dldVar.getClass();
                            dld.f.b(nf4.o(unmodifiableList.size(), "SetRouteDiscovery for ", " IDs"), new Object[0]);
                            LinkedHashSet<String> linkedHashSet = new LinkedHashSet();
                            for (String str2 : unmodifiableList) {
                                linkedHashSet.add(acf.a(str2));
                            }
                            dld.f.b("resetting routes. appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(dldVar.c.keySet())), new Object[0]);
                            HashMap hashMap2 = new HashMap();
                            synchronized (dldVar.c) {
                                for (String str3 : linkedHashSet) {
                                    ukd ukdVar = (ukd) dldVar.c.get(acf.a(str3));
                                    if (ukdVar != null) {
                                        hashMap2.put(str3, ukdVar);
                                    }
                                }
                                dldVar.c.clear();
                                dldVar.c.putAll(hashMap2);
                            }
                            dld.f.b("Routes reset. appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(dldVar.c.keySet())), new Object[0]);
                            synchronized (dldVar.d) {
                                dldVar.d.clear();
                                dldVar.d.addAll(linkedHashSet);
                            }
                            dldVar.m();
                        }
                        nc4Var.m(new String[]{"com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_ENABLED", "com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_MODE", "com.google.android.gms.cast.FLAG_FIRELOG_UPLOAD_MODE", "com.google.android.gms.cast.FLAG_ANALYTICS_LOGGING_BUCKET_SIZE", "com.google.android.gms.cast.FLAG_CLIENT_FEATURE_USAGE_ANALYTICS_ENABLED"}).addOnSuccessListener(new v3e(this));
                        apb b = bpb.b();
                        b.a = new zed(nc4Var, new String[]{"com.google.android.gms.cast.MAP_CAST_STATUS_CODES_TO_CAST_REASON_CODES"}, (byte) 6);
                        b.c = new ga4[]{wod.d};
                        b.b = false;
                        b.d = (char) 8427;
                        nc4Var.e(0, b.a()).addOnSuccessListener(new lfd(this));
                    } catch (RemoteException e) {
                        dt3.f("Failed to call addAppVisibilityListener", e);
                        throw null;
                    }
                } catch (RemoteException e2) {
                    dt3.f("Failed to call getSessionManagerImpl", e2);
                    throw null;
                }
            } catch (RemoteException e3) {
                dt3.f("Failed to call getDiscoveryManagerImpl", e3);
                throw null;
            }
        } catch (RemoteException e4) {
            dt3.f("Failed to call newCastContextImpl", e4);
            throw null;
        }
    }

    public static wd1 c(Context context) {
        x1f.e("Must be called from the main thread.");
        if (n == null) {
            synchronized (m) {
                if (n == null) {
                    Context applicationContext = context.getApplicationContext();
                    ChromecastOptionsProvider d = d(applicationContext);
                    zd1 castOptions = d.getCastOptions(applicationContext);
                    ?? w25Var = new w25(applicationContext, nc4.u, vn.g, v25.c);
                    try {
                        n = new wd1(applicationContext, castOptions, d.getAdditionalSessionProviders(applicationContext), new bnd(applicationContext, oz6.d(applicationContext), castOptions, w25Var), w25Var);
                    } catch (lk7 e) {
                        throw new RuntimeException(e);
                    }
                }
            }
        }
        return n;
    }

    public static ChromecastOptionsProvider d(Context context) {
        try {
            b43 a = b9d.a(context);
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
            dt3.f("Failed to initialize CastContext.", e);
            return null;
        }
    }

    public final gz6 a() {
        x1f.e("Must be called from the main thread.");
        try {
            ohd ohdVar = (ohd) this.b;
            Parcel T = ohdVar.T(ohdVar.R(), 1);
            T.recycle();
            return gz6.b((Bundle) tqd.a(T, Bundle.CREATOR));
        } catch (RemoteException e) {
            l.a(e, "Unable to call %s on %s.", "getMergedSelectorAsBundle", yhd.class.getSimpleName());
            return null;
        }
    }

    public final zea b() {
        x1f.e("Must be called from the main thread.");
        return this.c;
    }
}
