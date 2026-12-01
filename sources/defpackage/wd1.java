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
    public static final ph6 l = new ph6("CastContext", null);
    public static final Object m = new Object();
    public static volatile wd1 n;
    public final Context a;
    public final xhd b;
    public final yea c;
    public final hgd d;
    public final zd1 e;
    public final oc4 f;
    public final ahd g;
    public final cld h;
    public final List i;
    public final iod j;
    public final phd k;

    public wd1(Context context, zd1 zd1Var, List list, and andVar, oc4 oc4Var) {
        bjd bjdVar;
        ykd ykdVar;
        umf umfVar;
        umf umfVar2;
        LinkProperties linkProperties;
        this.a = context;
        this.e = zd1Var;
        this.f = oc4Var;
        this.i = list;
        this.h = new cld(context);
        this.j = andVar.e;
        if (!TextUtils.isEmpty(zd1Var.a)) {
            this.k = new phd(context, zd1Var, andVar);
        } else {
            this.k = null;
        }
        HashMap hashMap = new HashMap();
        phd phdVar = this.k;
        if (phdVar != null) {
            hashMap.put(phdVar.b, phdVar.c);
        }
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                phd phdVar2 = (phd) it.next();
                w1f.i(phdVar2, "Additional SessionProvider must not be null.");
                String str = phdVar2.b;
                w1f.g(str, "Category for SessionProvider must not be null or empty string.");
                w1f.a("SessionProvider for category " + str + " already added", !hashMap.containsKey(str));
                hashMap.put(str, phdVar2.c);
            }
        }
        zd1Var.G = new w6f(1);
        try {
            xhd a = ehd.a(context, zd1Var, andVar, hashMap);
            this.b = a;
            try {
                nhd nhdVar = (nhd) a;
                Parcel T = nhdVar.T(nhdVar.R(), 6);
                IBinder readStrongBinder = T.readStrongBinder();
                if (readStrongBinder == null) {
                    bjdVar = 0;
                } else {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.IDiscoveryManager");
                    if (queryLocalInterface instanceof bjd) {
                        bjdVar = (bjd) queryLocalInterface;
                    } else {
                        bjdVar = new n9d(readStrongBinder, "com.google.android.gms.cast.framework.IDiscoveryManager", (byte) 3);
                    }
                }
                T.recycle();
                this.d = new hgd(bjdVar);
                try {
                    nhd nhdVar2 = (nhd) a;
                    Parcel T2 = nhdVar2.T(nhdVar2.R(), 5);
                    IBinder readStrongBinder2 = T2.readStrongBinder();
                    if (readStrongBinder2 == null) {
                        ykdVar = 0;
                    } else {
                        IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("com.google.android.gms.cast.framework.ISessionManager");
                        if (queryLocalInterface2 instanceof ykd) {
                            ykdVar = (ykd) queryLocalInterface2;
                        } else {
                            ykdVar = new n9d(readStrongBinder2, "com.google.android.gms.cast.framework.ISessionManager", (byte) 3);
                        }
                    }
                    T2.recycle();
                    yea yeaVar = new yea(ykdVar, context);
                    this.c = yeaVar;
                    w1f.g("PrecacheManager", "The log tag cannot be null or empty.");
                    iod iodVar = this.j;
                    if (iodVar != null) {
                        iodVar.f = yeaVar;
                        iodVar.c.post(new und(iodVar, (byte) 1));
                    }
                    ExecutorService newFixedThreadPool = Executors.newFixedThreadPool(3);
                    if (newFixedThreadPool instanceof umf) {
                        umfVar2 = (umf) newFixedThreadPool;
                    } else {
                        if (newFixedThreadPool instanceof ScheduledExecutorService) {
                            umfVar = new hnf((ScheduledExecutorService) newFixedThreadPool);
                        } else {
                            umfVar = new umf(newFixedThreadPool);
                        }
                        umfVar2 = umfVar;
                    }
                    xyd xydVar = new xyd(context, umfVar2);
                    w1f.g("BaseNetUtils", "The log tag cannot be null or empty.");
                    ConnectivityManager connectivityManager = xydVar.c;
                    xyd.j.b("Start monitoring connectivity changes", new Object[0]);
                    if (!xydVar.f && connectivityManager != null && qr.b(xydVar.g, "android.permission.ACCESS_NETWORK_STATE") == 0) {
                        Network activeNetwork = connectivityManager.getActiveNetwork();
                        if (activeNetwork != null && (linkProperties = connectivityManager.getLinkProperties(activeNetwork)) != null) {
                            xydVar.a(activeNetwork, linkProperties);
                        }
                        connectivityManager.registerNetworkCallback(new NetworkRequest.Builder().addTransportType(1).build(), xydVar.b);
                        xydVar.f = true;
                    }
                    ahd ahdVar = new ahd();
                    this.g = ahdVar;
                    try {
                        nhd nhdVar3 = (nhd) a;
                        Parcel R = nhdVar3.R();
                        sqd.d(R, ahdVar);
                        nhdVar3.V(R, 3);
                        ahdVar.b.add(this.h.a);
                        if (!DesugarCollections.unmodifiableList(zd1Var.x).isEmpty()) {
                            ph6 ph6Var = l;
                            Log.i(ph6Var.a, ph6Var.d("Setting Route Discovery for appIds: ".concat(String.valueOf(DesugarCollections.unmodifiableList(this.e.x))), new Object[0]));
                            cld cldVar = this.h;
                            List<String> unmodifiableList = DesugarCollections.unmodifiableList(this.e.x);
                            cldVar.getClass();
                            cld.f.b(of4.o(unmodifiableList.size(), "SetRouteDiscovery for ", " IDs"), new Object[0]);
                            LinkedHashSet<String> linkedHashSet = new LinkedHashSet();
                            for (String str2 : unmodifiableList) {
                                linkedHashSet.add(zbf.a(str2));
                            }
                            cld.f.b("resetting routes. appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(cldVar.c.keySet())), new Object[0]);
                            HashMap hashMap2 = new HashMap();
                            synchronized (cldVar.c) {
                                for (String str3 : linkedHashSet) {
                                    tkd tkdVar = (tkd) cldVar.c.get(zbf.a(str3));
                                    if (tkdVar != null) {
                                        hashMap2.put(str3, tkdVar);
                                    }
                                }
                                cldVar.c.clear();
                                cldVar.c.putAll(hashMap2);
                            }
                            cld.f.b("Routes reset. appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(cldVar.c.keySet())), new Object[0]);
                            synchronized (cldVar.d) {
                                cldVar.d.clear();
                                cldVar.d.addAll(linkedHashSet);
                            }
                            cldVar.m();
                        }
                        oc4Var.m(new String[]{"com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_ENABLED", "com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_MODE", "com.google.android.gms.cast.FLAG_FIRELOG_UPLOAD_MODE", "com.google.android.gms.cast.FLAG_ANALYTICS_LOGGING_BUCKET_SIZE", "com.google.android.gms.cast.FLAG_CLIENT_FEATURE_USAGE_ANALYTICS_ENABLED"}).addOnSuccessListener(new u3e(this));
                        zob b = apb.b();
                        b.a = new yed(oc4Var, new String[]{"com.google.android.gms.cast.MAP_CAST_STATUS_CODES_TO_CAST_REASON_CODES"}, (byte) 6);
                        b.c = new ha4[]{vod.d};
                        b.b = false;
                        b.d = (char) 8427;
                        oc4Var.e(0, b.a()).addOnSuccessListener(new kfd(this));
                    } catch (RemoteException e) {
                        et3.f("Failed to call addAppVisibilityListener", e);
                        throw null;
                    }
                } catch (RemoteException e2) {
                    et3.f("Failed to call getSessionManagerImpl", e2);
                    throw null;
                }
            } catch (RemoteException e3) {
                et3.f("Failed to call getDiscoveryManagerImpl", e3);
                throw null;
            }
        } catch (RemoteException e4) {
            et3.f("Failed to call newCastContextImpl", e4);
            throw null;
        }
    }

    public static wd1 c(Context context) {
        w1f.e("Must be called from the main thread.");
        if (n == null) {
            synchronized (m) {
                if (n == null) {
                    Context applicationContext = context.getApplicationContext();
                    ChromecastOptionsProvider d = d(applicationContext);
                    zd1 castOptions = d.getCastOptions(applicationContext);
                    ?? x25Var = new x25(applicationContext, oc4.u, vn.g, w25.c);
                    try {
                        n = new wd1(applicationContext, castOptions, d.getAdditionalSessionProviders(applicationContext), new and(applicationContext, pz6.d(applicationContext), castOptions, x25Var), x25Var);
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
            b43 a = a9d.a(context);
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
            et3.f("Failed to initialize CastContext.", e);
            return null;
        }
    }

    public final hz6 a() {
        w1f.e("Must be called from the main thread.");
        try {
            nhd nhdVar = (nhd) this.b;
            Parcel T = nhdVar.T(nhdVar.R(), 1);
            T.recycle();
            return hz6.b((Bundle) sqd.a(T, Bundle.CREATOR));
        } catch (RemoteException e) {
            l.a(e, "Unable to call %s on %s.", "getMergedSelectorAsBundle", xhd.class.getSimpleName());
            return null;
        }
    }

    public final yea b() {
        w1f.e("Must be called from the main thread.");
        return this.c;
    }
}
