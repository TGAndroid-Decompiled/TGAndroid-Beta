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
    public static final zk6 l = new zk6("CastContext", null);
    public static final Object m = new Object();
    public static volatile we1 n;
    public final Context a;
    public final wmd b;
    public final dja c;
    public final gld d;
    public final ze1 e;
    public final ne4 f;
    public final zld g;
    public final bqd h;
    public final List i;
    public final gtd j;
    public final omd k;

    public we1(Context context, ze1 ze1Var, List list, yrd yrdVar, ne4 ne4Var) {
        aod aodVar;
        xpd xpdVar;
        trf trfVar;
        trf trfVar2;
        LinkProperties linkProperties;
        this.a = context;
        this.e = ze1Var;
        this.f = ne4Var;
        this.i = list;
        this.h = new bqd(context);
        this.j = yrdVar.e;
        if (!TextUtils.isEmpty(ze1Var.a)) {
            this.k = new omd(context, ze1Var, yrdVar);
        } else {
            this.k = null;
        }
        HashMap hashMap = new HashMap();
        omd omdVar = this.k;
        if (omdVar != null) {
            hashMap.put(omdVar.b, omdVar.c);
        }
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                omd omdVar2 = (omd) it.next();
                z6f.i(omdVar2, "Additional SessionProvider must not be null.");
                String str = omdVar2.b;
                z6f.g(str, "Category for SessionProvider must not be null or empty string.");
                z6f.a("SessionProvider for category " + str + " already added", !hashMap.containsKey(str));
                hashMap.put(str, omdVar2.c);
            }
        }
        ze1Var.G = new ubf(1);
        try {
            wmd a = dmd.a(context, ze1Var, yrdVar, hashMap);
            this.b = a;
            try {
                mmd mmdVar = (mmd) a;
                Parcel T = mmdVar.T(mmdVar.R(), 6);
                IBinder readStrongBinder = T.readStrongBinder();
                if (readStrongBinder == null) {
                    aodVar = 0;
                } else {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.IDiscoveryManager");
                    if (queryLocalInterface instanceof aod) {
                        aodVar = (aod) queryLocalInterface;
                    } else {
                        aodVar = new led(readStrongBinder, "com.google.android.gms.cast.framework.IDiscoveryManager", (byte) 3);
                    }
                }
                T.recycle();
                this.d = new gld(aodVar);
                try {
                    mmd mmdVar2 = (mmd) a;
                    Parcel T2 = mmdVar2.T(mmdVar2.R(), 5);
                    IBinder readStrongBinder2 = T2.readStrongBinder();
                    if (readStrongBinder2 == null) {
                        xpdVar = 0;
                    } else {
                        IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("com.google.android.gms.cast.framework.ISessionManager");
                        if (queryLocalInterface2 instanceof xpd) {
                            xpdVar = (xpd) queryLocalInterface2;
                        } else {
                            xpdVar = new led(readStrongBinder2, "com.google.android.gms.cast.framework.ISessionManager", (byte) 3);
                        }
                    }
                    T2.recycle();
                    dja djaVar = new dja(xpdVar, context);
                    this.c = djaVar;
                    z6f.g("PrecacheManager", "The log tag cannot be null or empty.");
                    gtd gtdVar = this.j;
                    if (gtdVar != null) {
                        gtdVar.f = djaVar;
                        gtdVar.c.post(new ssd(gtdVar, (byte) 1));
                    }
                    ExecutorService newFixedThreadPool = Executors.newFixedThreadPool(3);
                    if (newFixedThreadPool instanceof trf) {
                        trfVar2 = (trf) newFixedThreadPool;
                    } else {
                        if (newFixedThreadPool instanceof ScheduledExecutorService) {
                            trfVar = new gsf((ScheduledExecutorService) newFixedThreadPool);
                        } else {
                            trfVar = new trf(newFixedThreadPool);
                        }
                        trfVar2 = trfVar;
                    }
                    w3e w3eVar = new w3e(context, trfVar2);
                    z6f.g("BaseNetUtils", "The log tag cannot be null or empty.");
                    ConnectivityManager connectivityManager = w3eVar.c;
                    w3e.j.b("Start monitoring connectivity changes", new Object[0]);
                    if (!w3eVar.f && connectivityManager != null && td.b(w3eVar.g, "android.permission.ACCESS_NETWORK_STATE") == 0) {
                        Network activeNetwork = connectivityManager.getActiveNetwork();
                        if (activeNetwork != null && (linkProperties = connectivityManager.getLinkProperties(activeNetwork)) != null) {
                            w3eVar.a(activeNetwork, linkProperties);
                        }
                        connectivityManager.registerNetworkCallback(new NetworkRequest.Builder().addTransportType(1).build(), w3eVar.b);
                        w3eVar.f = true;
                    }
                    zld zldVar = new zld();
                    this.g = zldVar;
                    try {
                        mmd mmdVar3 = (mmd) a;
                        Parcel R = mmdVar3.R();
                        qvd.d(R, zldVar);
                        mmdVar3.V(R, 3);
                        zldVar.b.add(this.h.a);
                        if (!DesugarCollections.unmodifiableList(ze1Var.x).isEmpty()) {
                            zk6 zk6Var = l;
                            Log.i(zk6Var.a, zk6Var.d("Setting Route Discovery for appIds: ".concat(String.valueOf(DesugarCollections.unmodifiableList(this.e.x))), new Object[0]));
                            bqd bqdVar = this.h;
                            List<String> unmodifiableList = DesugarCollections.unmodifiableList(this.e.x);
                            bqdVar.getClass();
                            bqd.f.b(go4.n(unmodifiableList.size(), "SetRouteDiscovery for ", " IDs"), new Object[0]);
                            LinkedHashSet<String> linkedHashSet = new LinkedHashSet();
                            for (String str2 : unmodifiableList) {
                                linkedHashSet.add(chf.a(str2));
                            }
                            bqd.f.b("resetting routes. appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(bqdVar.c.keySet())), new Object[0]);
                            HashMap hashMap2 = new HashMap();
                            synchronized (bqdVar.c) {
                                for (String str3 : linkedHashSet) {
                                    spd spdVar = (spd) bqdVar.c.get(chf.a(str3));
                                    if (spdVar != null) {
                                        hashMap2.put(str3, spdVar);
                                    }
                                }
                                bqdVar.c.clear();
                                bqdVar.c.putAll(hashMap2);
                            }
                            bqd.f.b("Routes reset. appIdToRouteInfo has these appId route keys: ".concat(String.valueOf(bqdVar.c.keySet())), new Object[0]);
                            synchronized (bqdVar.d) {
                                bqdVar.d.clear();
                                bqdVar.d.addAll(linkedHashSet);
                            }
                            bqdVar.m();
                        }
                        ne4Var.m(new String[]{"com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_ENABLED", "com.google.android.gms.cast.FLAG_CLIENT_SESSION_ANALYTICS_MODE", "com.google.android.gms.cast.FLAG_FIRELOG_UPLOAD_MODE", "com.google.android.gms.cast.FLAG_ANALYTICS_LOGGING_BUCKET_SIZE", "com.google.android.gms.cast.FLAG_CLIENT_FEATURE_USAGE_ANALYTICS_ENABLED"}).addOnSuccessListener(new c1e(this));
                        qtb b = rtb.b();
                        b.a = new mid(ne4Var, new String[]{"com.google.android.gms.cast.MAP_CAST_STATUS_CODES_TO_CAST_REASON_CODES"}, (byte) 8);
                        b.c = new vb4[]{ttd.d};
                        b.b = false;
                        b.d = (char) 8427;
                        ne4Var.e(0, b.a()).addOnSuccessListener(new jkd(this));
                    } catch (RemoteException e) {
                        tu3.f("Failed to call addAppVisibilityListener", e);
                        throw null;
                    }
                } catch (RemoteException e2) {
                    tu3.f("Failed to call getSessionManagerImpl", e2);
                    throw null;
                }
            } catch (RemoteException e3) {
                tu3.f("Failed to call getDiscoveryManagerImpl", e3);
                throw null;
            }
        } catch (RemoteException e4) {
            tu3.f("Failed to call newCastContextImpl", e4);
            throw null;
        }
    }

    public static we1 c(Context context) {
        z6f.e("Must be called from the main thread.");
        if (n == null) {
            synchronized (m) {
                if (n == null) {
                    Context applicationContext = context.getApplicationContext();
                    ChromecastOptionsProvider d = d(applicationContext);
                    ze1 castOptions = d.getCastOptions(applicationContext);
                    ?? a65Var = new a65(applicationContext, ne4.u, xo.g, z55.c);
                    try {
                        n = new we1(applicationContext, castOptions, d.getAdditionalSessionProviders(applicationContext), new yrd(applicationContext, l27.d(applicationContext), castOptions, a65Var), a65Var);
                    } catch (ln7 e) {
                        throw new RuntimeException(e);
                    }
                }
            }
        }
        return n;
    }

    public static ChromecastOptionsProvider d(Context context) {
        try {
            q53 a = ydd.a(context);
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
            tu3.f("Failed to initialize CastContext.", e);
            return null;
        }
    }

    public final d27 a() {
        z6f.e("Must be called from the main thread.");
        try {
            mmd mmdVar = (mmd) this.b;
            Parcel T = mmdVar.T(mmdVar.R(), 1);
            T.recycle();
            return d27.b((Bundle) qvd.a(T, Bundle.CREATOR));
        } catch (RemoteException e) {
            l.a(e, "Unable to call %s on %s.", "getMergedSelectorAsBundle", wmd.class.getSimpleName());
            return null;
        }
    }

    public final dja b() {
        z6f.e("Must be called from the main thread.");
        return this.c;
    }
}
