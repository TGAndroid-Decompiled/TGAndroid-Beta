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
    public final uhd b;
    public final vea c;
    public final egd d;
    public final zd1 e;
    public final nc4 f;
    public final xgd g;
    public final zkd h;
    public final List i;
    public final fod j;
    public final mhd k;

    public wd1(Context context, zd1 zd1Var, List list, xmd xmdVar, nc4 nc4Var) {
        yid yidVar;
        vkd vkdVar;
        rmf rmfVar;
        rmf rmfVar2;
        LinkProperties linkProperties;
        this.a = context;
        this.e = zd1Var;
        this.f = nc4Var;
        this.i = list;
        this.h = new zkd(context);
        this.j = xmdVar.e;
        if (!TextUtils.isEmpty(zd1Var.a)) {
            this.k = new mhd(context, zd1Var, xmdVar);
        } else {
            this.k = null;
        }
        HashMap hashMap = new HashMap();
        mhd mhdVar = this.k;
        if (mhdVar != null) {
            hashMap.put(mhdVar.b, mhdVar.c);
        }
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                mhd mhdVar2 = (mhd) it.next();
                t1f.i(mhdVar2, "Additional SessionProvider must not be null.");
                String str = mhdVar2.b;
                t1f.g(str, "Category for SessionProvider must not be null or empty string.");
                t1f.a("SessionProvider for category " + str + " already added", !hashMap.containsKey(str));
                hashMap.put(str, mhdVar2.c);
            }
        }
        zd1Var.G = new t6f(1);
        try {
            uhd a = bhd.a(context, zd1Var, xmdVar, hashMap);
            this.b = a;
            try {
                khd khdVar = (khd) a;
                Parcel T = khdVar.T(khdVar.R(), 6);
                IBinder readStrongBinder = T.readStrongBinder();
                if (readStrongBinder == null) {
                    yidVar = 0;
                } else {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.IDiscoveryManager");
                    if (queryLocalInterface instanceof yid) {
                        yidVar = (yid) queryLocalInterface;
                    } else {
                        yidVar = new k9d(readStrongBinder, "com.google.android.gms.cast.framework.IDiscoveryManager", (byte) 3);
                    }
                }
                T.recycle();
                this.d = new egd(yidVar);
                try {
                    khd khdVar2 = (khd) a;
                    Parcel T2 = khdVar2.T(khdVar2.R(), 5);
                    IBinder readStrongBinder2 = T2.readStrongBinder();
                    if (readStrongBinder2 == null) {
                        vkdVar = 0;
                    } else {
                        IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("com.google.android.gms.cast.framework.ISessionManager");
                        if (queryLocalInterface2 instanceof vkd) {
                            vkdVar = (vkd) queryLocalInterface2;
                        } else {
                            vkdVar = new k9d(readStrongBinder2, "com.google.android.gms.cast.framework.ISessionManager", (byte) 3);
                        }
                    }
                    T2.recycle();
                    vea veaVar = new vea(vkdVar, context);
                    this.c = veaVar;
                    t1f.g("PrecacheManager", "The log tag cannot be null or empty.");
                    fod fodVar = this.j;
                    if (fodVar != null) {
                        fodVar.f = veaVar;
                        fodVar.c.post(new rnd(fodVar, (byte) 1));
                    }
                    ExecutorService newFixedThreadPool = Executors.newFixedThreadPool(3);
                    if (newFixedThreadPool instanceof rmf) {
                        rmfVar2 = (rmf) newFixedThreadPool;
                    } else {
                        if (newFixedThreadPool instanceof ScheduledExecutorService) {
                            rmfVar = new enf((ScheduledExecutorService) newFixedThreadPool);
                        } else {
                            rmfVar = new rmf(newFixedThreadPool);
                        }
                        rmfVar2 = rmfVar;
                    }
                    uyd uydVar = new uyd(context, rmfVar2);
                    t1f.g("BaseNetUtils", "The log tag cannot be null or empty.");
                    ConnectivityManager connectivityManager = uydVar.c;
                    uyd.j.b("Start monitoring connectivity changes", new Object[0]);
                    if (!uydVar.f && connectivityManager != null && qr.b(uydVar.g, "android.permission.ACCESS_NETWORK_STATE") == 0) {
                        Network activeNetwork = connectivityManager.getActiveNetwork();
                        if (activeNetwork != null && (linkProperties = connectivityManager.getLinkProperties(activeNetwork)) != null) {
                            uydVar.a(activeNetwork, linkProperties);
                        }
                        connectivityManager.registerNetworkCallback(new NetworkRequest.Builder().addTransportType(1).build(), uydVar.b);
                        uydVar.f = true;
                    }
                    xgd xgdVar = new xgd();
                    this.g = xgdVar;
                    try {
                        khd khdVar3 = (khd) a;
                        Parcel R = khdVar3.R();
                        pqd.d(R, xgdVar);
                        khdVar3.V(R, 3);
                        xgdVar.b.add(this.h.a);
                        if (!DesugarCollections.unmodifiableList(zd1Var.x).isEmpty()) {
                            oh6 oh6Var = l;
                            Log.i(oh6Var.a, oh6Var.d("Setting Route Discovery for appIds: ".concat(String.valueOf(DesugarCollections.unmodifiableList(this.e.x))), new Object[0]));
                            zkd zkdVar = this.h;
                            List<String> unmodifiableList = DesugarCollections.unmodifiableList(this.e.x);
                            zkdVar.getClass();
                            zkd.f.b(nf4.o(unmodifiableList.size(), "SetRouteDiscovery for ", " IDs"), new Object[0]);
                            LinkedHashSet<String> linkedHashSet = new LinkedHashSet();
                            for (String str2 : unmodifiableList) {
                                linkedHashSet.add(wbf.a(str2));
                            }
                            zkd.f.b("resetting routes. appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(zkdVar.c.keySet())), new Object[0]);
                            HashMap hashMap2 = new HashMap();
                            synchronized (zkdVar.c) {
                                for (String str3 : linkedHashSet) {
                                    qkd qkdVar = (qkd) zkdVar.c.get(wbf.a(str3));
                                    if (qkdVar != null) {
                                        hashMap2.put(str3, qkdVar);
                                    }
                                }
                                zkdVar.c.clear();
                                zkdVar.c.putAll(hashMap2);
                            }
                            zkd.f.b("Routes reset. appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(zkdVar.c.keySet())), new Object[0]);
                            synchronized (zkdVar.d) {
                                zkdVar.d.clear();
                                zkdVar.d.addAll(linkedHashSet);
                            }
                            zkdVar.m();
                        }
                        nc4Var.m(new String[]{"com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_ENABLED", "com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_MODE", "com.google.android.gms.cast.FLAG_FIRELOG_UPLOAD_MODE", "com.google.android.gms.cast.FLAG_ANALYTICS_LOGGING_BUCKET_SIZE", "com.google.android.gms.cast.FLAG_CLIENT_FEATURE_USAGE_ANALYTICS_ENABLED"}).addOnSuccessListener(new r3e(this));
                        wob b = xob.b();
                        b.a = new ved(nc4Var, new String[]{"com.google.android.gms.cast.MAP_CAST_STATUS_CODES_TO_CAST_REASON_CODES"}, (byte) 6);
                        b.c = new ga4[]{sod.d};
                        b.b = false;
                        b.d = (char) 8427;
                        nc4Var.e(0, b.a()).addOnSuccessListener(new hfd(this));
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
        t1f.e("Must be called from the main thread.");
        if (n == null) {
            synchronized (m) {
                if (n == null) {
                    Context applicationContext = context.getApplicationContext();
                    ChromecastOptionsProvider d = d(applicationContext);
                    zd1 castOptions = d.getCastOptions(applicationContext);
                    ?? w25Var = new w25(applicationContext, nc4.u, vn.g, v25.c);
                    try {
                        n = new wd1(applicationContext, castOptions, d.getAdditionalSessionProviders(applicationContext), new xmd(applicationContext, oz6.d(applicationContext), castOptions, w25Var), w25Var);
                    } catch (kk7 e) {
                        throw new RuntimeException(e);
                    }
                }
            }
        }
        return n;
    }

    public static ChromecastOptionsProvider d(Context context) {
        try {
            b43 a = x8d.a(context);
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
        t1f.e("Must be called from the main thread.");
        try {
            khd khdVar = (khd) this.b;
            Parcel T = khdVar.T(khdVar.R(), 1);
            T.recycle();
            return gz6.b((Bundle) pqd.a(T, Bundle.CREATOR));
        } catch (RemoteException e) {
            l.a(e, "Unable to call %s on %s.", "getMergedSelectorAsBundle", uhd.class.getSimpleName());
            return null;
        }
    }

    public final vea b() {
        t1f.e("Must be called from the main thread.");
        return this.c;
    }
}
