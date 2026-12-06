package defpackage;

import android.content.Context;
import android.media.MediaRoute2Info;
import android.media.MediaRouter2;
import android.media.MediaRouter2$RouteCallback;
import android.media.RouteDiscoveryPreference;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Messenger;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.util.ArraySet;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
public final class yy6 extends p07 {
    public final ty6 E;
    public final k50 F;
    public ArrayList G;
    public final ArrayMap H;
    public final MediaRouter2 r;
    public final ad3 s;
    public final ArrayMap w;
    public final MediaRouter2$RouteCallback x;
    public final xy6 y;

    static {
        Log.isLoggable("MR2Provider", 3);
    }

    public yy6(Context context, ad3 ad3Var) {
        super(context, null);
        this.w = new ArrayMap();
        this.y = new xy6(this);
        this.E = new ty6(this);
        this.G = new ArrayList();
        this.H = new ArrayMap();
        this.r = MediaRouter2.getInstance(context);
        this.s = ad3Var;
        this.F = new k50(new Handler(Looper.getMainLooper()), (byte) 0);
        if (Build.VERSION.SDK_INT >= 34) {
            this.x = new wy6(this, (byte) 1);
        } else {
            this.x = new wy6(this, (byte) 0);
        }
    }

    public static Messenger n(MediaRouter2.RoutingController routingController) {
        Bundle controlHints = routingController.getControlHints();
        if (controlHints == null) {
            return null;
        }
        return (Messenger) controlHints.getParcelable("androidx.mediarouter.media.KEY_MESSENGER");
    }

    public static String p(o07 o07Var) {
        MediaRouter2.RoutingController routingController;
        if (!(o07Var instanceof uy6) || (routingController = ((uy6) o07Var).g) == null) {
            return null;
        }
        return routingController.getId();
    }

    @Override
    public final n07 c(String str) {
        for (Map.Entry entry : this.w.entrySet()) {
            uy6 uy6Var = (uy6) entry.getValue();
            if (TextUtils.equals(str, uy6Var.f)) {
                return uy6Var;
            }
        }
        return null;
    }

    @Override
    public final o07 d(String str) {
        return new vy6((String) this.H.get(str), null);
    }

    @Override
    public final o07 e(String str, String str2) {
        String str3 = (String) this.H.get(str);
        for (uy6 uy6Var : this.w.values()) {
            if (TextUtils.equals(str2, uy6Var.p())) {
                return new vy6(str3, uy6Var);
            }
        }
        Log.w("MR2Provider", "Could not find the matching GroupRouteController. routeId=" + str + ", routeGroupId=" + str2);
        return new vy6(str3, null);
    }

    @Override
    public final void f(uz6 uz6Var) {
        int i;
        boolean z;
        RouteDiscoveryPreference build;
        if (z07.c == null) {
            i = 0;
        } else {
            i = z07.c().B;
        }
        MediaRouter2$RouteCallback mediaRouter2$RouteCallback = this.x;
        ty6 ty6Var = this.E;
        xy6 xy6Var = this.y;
        if (i > 0) {
            b17 b17Var = z07.c().u;
            if (b17Var == null) {
                z = false;
            } else {
                z = b17Var.d;
            }
            if (uz6Var == null) {
                uz6Var = new uz6(r07.c, false);
            }
            uz6Var.a();
            ArrayList c = uz6Var.b.c();
            if (z) {
                if (!c.contains("android.media.intent.category.LIVE_AUDIO")) {
                    c.add("android.media.intent.category.LIVE_AUDIO");
                }
            } else {
                c.remove("android.media.intent.category.LIVE_AUDIO");
            }
            ?? obj = new Object();
            obj.a(c);
            r07 b = obj.b();
            boolean b2 = uz6Var.b();
            if (b != null) {
                Bundle bundle = new Bundle();
                bundle.putBundle("selector", b.a);
                bundle.putBoolean("activeScan", b2);
                MediaRouter2 mediaRouter2 = this.r;
                b.a();
                if (b.b.contains(null)) {
                    ze3.c();
                    build = new RouteDiscoveryPreference.Builder(new ArrayList(), false).build();
                } else {
                    boolean z2 = bundle.getBoolean("activeScan");
                    ArrayList arrayList = new ArrayList();
                    ArrayList c2 = b.c();
                    int size = c2.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj2 = c2.get(i2);
                        i2++;
                        String str = (String) obj2;
                        str.getClass();
                        char c3 = 65535;
                        switch (str.hashCode()) {
                            case -2065577523:
                                if (str.equals("android.media.intent.category.REMOTE_PLAYBACK")) {
                                    c3 = 0;
                                    break;
                                }
                                break;
                            case 956939050:
                                if (str.equals("android.media.intent.category.LIVE_AUDIO")) {
                                    c3 = 1;
                                    break;
                                }
                                break;
                            case 975975375:
                                if (str.equals("android.media.intent.category.LIVE_VIDEO")) {
                                    c3 = 2;
                                    break;
                                }
                                break;
                        }
                        switch (c3) {
                            case 0:
                                str = "android.media.route.feature.REMOTE_PLAYBACK";
                                break;
                            case 1:
                                str = "android.media.route.feature.LIVE_AUDIO";
                                break;
                            case 2:
                                str = "android.media.route.feature.LIVE_VIDEO";
                                break;
                        }
                        arrayList.add(str);
                    }
                    build = new RouteDiscoveryPreference.Builder(arrayList, z2).build();
                }
                k50 k50Var = this.F;
                mediaRouter2.registerRouteCallback(k50Var, mediaRouter2$RouteCallback, build);
                this.r.registerTransferCallback(k50Var, xy6Var);
                this.r.registerControllerCallback(k50Var, ty6Var);
                return;
            }
            eg6.i("selector must not be null");
            return;
        }
        this.r.unregisterRouteCallback(mediaRouter2$RouteCallback);
        this.r.unregisterTransferCallback(xy6Var);
        this.r.unregisterControllerCallback(ty6Var);
    }

    public final MediaRoute2Info o(String str) {
        if (str != null) {
            ArrayList arrayList = this.G;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                MediaRoute2Info f = eg6.f(obj);
                if (TextUtils.equals(f.getId(), str)) {
                    return f;
                }
            }
            return null;
        }
        return null;
    }

    public final void q() {
        ArrayList arrayList = new ArrayList();
        ArraySet arraySet = new ArraySet();
        for (MediaRoute2Info mediaRoute2Info : this.r.getRoutes()) {
            MediaRoute2Info f = eg6.f(mediaRoute2Info);
            if (f != null && !arraySet.contains(f) && !f.isSystemRoute()) {
                arraySet.add(f);
                arrayList.add(f);
            }
        }
        if (arrayList.equals(this.G)) {
            return;
        }
        this.G = arrayList;
        ArrayMap arrayMap = this.H;
        arrayMap.clear();
        ArrayList arrayList2 = this.G;
        int size = arrayList2.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            MediaRoute2Info f2 = eg6.f(obj);
            Bundle extras = f2.getExtras();
            if (extras != null && extras.getString("androidx.mediarouter.media.KEY_ORIGINAL_ROUTE_ID") != null) {
                arrayMap.put(f2.getId(), extras.getString("androidx.mediarouter.media.KEY_ORIGINAL_ROUTE_ID"));
            } else {
                Log.w("MR2Provider", "Cannot find the original route Id. route=" + f2);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = this.G;
        int size2 = arrayList4.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList4.get(i3);
            i3++;
            MediaRoute2Info f3 = eg6.f(obj2);
            sz6 y = wra.y(f3);
            if (f3 != null) {
                arrayList3.add(y);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        if (!arrayList3.isEmpty()) {
            int size3 = arrayList3.size();
            while (i < size3) {
                Object obj3 = arrayList3.get(i);
                i++;
                sz6 sz6Var = (sz6) obj3;
                if (sz6Var != null) {
                    if (!arrayList5.contains(sz6Var)) {
                        arrayList5.add(sz6Var);
                    } else {
                        eg6.i("route descriptor already added");
                        return;
                    }
                } else {
                    eg6.i("route must not be null");
                    return;
                }
            }
        }
        g(new jr4(arrayList5, true));
    }

    public final void r(MediaRouter2.RoutingController routingController) {
        rz6 rz6Var;
        int i;
        uy6 uy6Var = (uy6) this.w.get(routingController);
        if (uy6Var == null) {
            Log.w("MR2Provider", "setDynamicRouteDescriptors: No matching routeController found. routingController=" + routingController);
            return;
        }
        List<MediaRoute2Info> selectedRoutes = routingController.getSelectedRoutes();
        if (selectedRoutes.isEmpty()) {
            Log.w("MR2Provider", "setDynamicRouteDescriptors: No selected routes. This may happen when the selected routes become invalid.routingController=" + routingController);
            return;
        }
        ArrayList h = wra.h(selectedRoutes);
        int i2 = 0;
        sz6 y = wra.y(eg6.f(selectedRoutes.get(0)));
        Bundle controlHints = routingController.getControlHints();
        String string = this.a.getString(2131689663);
        sz6 sz6Var = null;
        if (controlHints != null) {
            try {
                String string2 = controlHints.getString("androidx.mediarouter.media.KEY_SESSION_NAME");
                if (!TextUtils.isEmpty(string2)) {
                    string = string2;
                }
                Bundle bundle = controlHints.getBundle("androidx.mediarouter.media.KEY_GROUP_ROUTE");
                if (bundle != null) {
                    sz6Var = new sz6(bundle);
                }
            } catch (Exception e) {
                Log.w("MR2Provider", "Exception while unparceling control hints.", e);
            }
        }
        if (sz6Var == null) {
            rz6Var = new rz6(routingController.getId(), string);
            Bundle bundle2 = rz6Var.a;
            bundle2.putInt("connectionState", 2);
            bundle2.putInt("playbackType", 1);
        } else {
            rz6Var = new rz6(sz6Var);
        }
        int volume = routingController.getVolume();
        Bundle bundle3 = rz6Var.a;
        bundle3.putInt("volume", volume);
        bundle3.putInt("volumeMax", routingController.getVolumeMax());
        bundle3.putInt("volumeHandling", routingController.getVolumeHandling());
        rz6Var.c.clear();
        rz6Var.a(y.b());
        ArrayList arrayList = rz6Var.b;
        arrayList.clear();
        if (!h.isEmpty()) {
            int size = h.size();
            while (i2 < size) {
                Object obj = h.get(i2);
                i2++;
                String str = (String) obj;
                if (!TextUtils.isEmpty(str)) {
                    if (!arrayList.contains(str)) {
                        arrayList.add(str);
                    }
                } else {
                    eg6.i("groupMemberId must not be empty");
                    return;
                }
            }
        }
        sz6 b = rz6Var.b();
        ArrayList h2 = wra.h(routingController.getSelectableRoutes());
        ArrayList h3 = wra.h(routingController.getDeselectableRoutes());
        jr4 jr4Var = (jr4) this.n;
        if (jr4Var == null) {
            Log.w("MR2Provider", "setDynamicRouteDescriptors: providerDescriptor is not set.");
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        List<sz6> list = jr4Var.b;
        if (!list.isEmpty()) {
            for (sz6 sz6Var2 : list) {
                String d = sz6Var2.d();
                if (h.contains(d)) {
                    i = 3;
                } else {
                    i = 1;
                }
                arrayList2.add(new m07(sz6Var2, i, h3.contains(d), h2.contains(d), true));
            }
        }
        uy6Var.o = b;
        uy6Var.l(b, arrayList2);
    }

    public final void s(String str) {
        MediaRoute2Info o = o(str);
        if (o == null) {
            Log.w("MR2Provider", "transferTo: Specified route not found. routeId=" + str);
            return;
        }
        this.r.transferTo(o);
    }
}
