package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.IntentFilter;
import android.media.MediaRouter;
import android.os.Bundle;
import android.util.Log;
import android.view.Display;
import java.util.ArrayList;
import java.util.Locale;
public class xu8 extends a87 implements n87 {
    public static final ArrayList M;
    public static final ArrayList N;
    public int H;
    public boolean I;
    public boolean J;
    public final ArrayList K;
    public final ArrayList L;
    public final la5 r;
    public final MediaRouter s;
    public final m87 w;
    public final MediaRouter.VolumeCallback x;
    public final MediaRouter.RouteCategory y;

    static {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addCategory("android.media.intent.category.LIVE_AUDIO");
        ArrayList arrayList = new ArrayList();
        M = arrayList;
        arrayList.add(intentFilter);
        IntentFilter intentFilter2 = new IntentFilter();
        intentFilter2.addCategory("android.media.intent.category.LIVE_VIDEO");
        ArrayList arrayList2 = new ArrayList();
        N = arrayList2;
        arrayList2.add(intentFilter2);
    }

    public xu8(Context context, la5 la5Var) {
        super(context, new hn4(new ComponentName("android", xu8.class.getName()), (byte) 18));
        this.K = new ArrayList();
        this.L = new ArrayList();
        this.r = la5Var;
        MediaRouter mediaRouter = (MediaRouter) context.getSystemService("media_router");
        this.s = mediaRouter;
        this.w = new m87(this);
        this.x = p87.a(this);
        this.y = mediaRouter.createRouteCategory((CharSequence) context.getResources().getString(2131689667), false);
        B();
    }

    public static wu8 s(MediaRouter.RouteInfo routeInfo) {
        Object tag = routeInfo.getTag();
        if (tag instanceof wu8) {
            return (wu8) tag;
        }
        return null;
    }

    public void A() {
        boolean z = this.J;
        m87 m87Var = this.w;
        MediaRouter mediaRouter = this.s;
        if (z) {
            mediaRouter.removeCallback(m87Var);
        }
        this.J = true;
        mediaRouter.addCallback(this.H, m87Var, (this.I ? 1 : 0) | 2);
    }

    public final void B() {
        A();
        MediaRouter mediaRouter = this.s;
        int routeCount = mediaRouter.getRouteCount();
        ArrayList arrayList = new ArrayList(routeCount);
        boolean z = false;
        for (int i = 0; i < routeCount; i++) {
            arrayList.add(mediaRouter.getRouteAt(i));
        }
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            z |= n((MediaRouter.RouteInfo) obj);
        }
        if (z) {
            y();
        }
    }

    public void C(wu8 wu8Var) {
        int i;
        MediaRouter.UserRouteInfo userRouteInfo = wu8Var.b;
        h87 h87Var = wu8Var.a;
        userRouteInfo.setName(h87Var.d);
        userRouteInfo.setPlaybackType(h87Var.l);
        userRouteInfo.setPlaybackStream(h87Var.m);
        userRouteInfo.setVolume(h87Var.p);
        userRouteInfo.setVolumeMax(h87Var.q);
        if (h87Var.e() && !j87.g()) {
            i = 0;
        } else {
            i = h87Var.o;
        }
        userRouteInfo.setVolumeHandling(i);
        userRouteInfo.setDescription(h87Var.e);
    }

    @Override
    public final void a(MediaRouter.RouteInfo routeInfo, int i) {
        wu8 s = s(routeInfo);
        if (s != null) {
            s.a.j(i);
        }
    }

    @Override
    public final void b(MediaRouter.RouteInfo routeInfo, int i) {
        wu8 s = s(routeInfo);
        if (s != null) {
            s.a.k(i);
        }
    }

    @Override
    public final z77 d(String str) {
        int p = p(str);
        if (p >= 0) {
            return new uu8(((vu8) this.K.get(p)).a);
        }
        return null;
    }

    @Override
    public final void f(f77 f77Var) {
        boolean z;
        int i = 0;
        if (f77Var != null) {
            f77Var.a();
            ArrayList c = f77Var.b.c();
            int size = c.size();
            int i2 = 0;
            while (i < size) {
                String str = (String) c.get(i);
                if (str.equals("android.media.intent.category.LIVE_AUDIO")) {
                    i2 |= 1;
                } else if (str.equals("android.media.intent.category.LIVE_VIDEO")) {
                    i2 |= 2;
                } else {
                    i2 |= 8388608;
                }
                i++;
            }
            z = f77Var.b();
            i = i2;
        } else {
            z = false;
        }
        if (this.H == i && this.I == z) {
            return;
        }
        this.H = i;
        this.I = z;
        B();
    }

    public final boolean n(MediaRouter.RouteInfo routeInfo) {
        String str;
        String format;
        String str2;
        if (s(routeInfo) != null || o(routeInfo) >= 0) {
            return false;
        }
        MediaRouter.RouteInfo r = r();
        String str3 = "";
        Context context = this.a;
        if (r == routeInfo) {
            format = "DEFAULT_ROUTE";
        } else {
            Locale locale = Locale.US;
            CharSequence name = routeInfo.getName(context);
            if (name == null) {
                str = "";
            } else {
                str = name.toString();
            }
            format = String.format(locale, "ROUTE_%08x", Integer.valueOf(str.hashCode()));
        }
        if (p(format) >= 0) {
            int i = 2;
            while (true) {
                Locale locale2 = Locale.US;
                str2 = format + "_" + i;
                if (p(str2) < 0) {
                    break;
                }
                i++;
            }
            format = str2;
        }
        vu8 vu8Var = new vu8(routeInfo, format);
        CharSequence name2 = routeInfo.getName(context);
        if (name2 != null) {
            str3 = name2.toString();
        }
        c77 c77Var = new c77(format, str3);
        u(vu8Var, c77Var);
        vu8Var.c = c77Var.b();
        this.K.add(vu8Var);
        return true;
    }

    public final int o(MediaRouter.RouteInfo routeInfo) {
        ArrayList arrayList = this.K;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (((vu8) arrayList.get(i)).a == routeInfo) {
                return i;
            }
        }
        return -1;
    }

    public final int p(String str) {
        ArrayList arrayList = this.K;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (((vu8) arrayList.get(i)).b.equals(str)) {
                return i;
            }
        }
        return -1;
    }

    public final int q(h87 h87Var) {
        ArrayList arrayList = this.L;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (((wu8) arrayList.get(i)).a == h87Var) {
                return i;
            }
        }
        return -1;
    }

    public MediaRouter.RouteInfo r() {
        return this.s.getDefaultRoute();
    }

    public boolean t(vu8 vu8Var) {
        return vu8Var.a.isConnecting();
    }

    public void u(vu8 vu8Var, c77 c77Var) {
        boolean z;
        MediaRouter.RouteInfo routeInfo = vu8Var.a;
        int supportedTypes = routeInfo.getSupportedTypes();
        if ((supportedTypes & 1) != 0) {
            c77Var.a(M);
        }
        if ((supportedTypes & 2) != 0) {
            c77Var.a(N);
        }
        int playbackType = routeInfo.getPlaybackType();
        Bundle bundle = c77Var.a;
        Bundle bundle2 = c77Var.a;
        bundle.putInt("playbackType", playbackType);
        bundle2.putInt("playbackStream", routeInfo.getPlaybackStream());
        bundle2.putInt("volume", routeInfo.getVolume());
        bundle2.putInt("volumeMax", routeInfo.getVolumeMax());
        bundle2.putInt("volumeHandling", routeInfo.getVolumeHandling());
        if ((supportedTypes & 8388608) == 0) {
            z = true;
        } else {
            z = false;
        }
        bundle2.putBoolean("isSystemRoute", z);
        if (!routeInfo.isEnabled()) {
            bundle2.putBoolean("enabled", false);
        }
        if (t(vu8Var)) {
            bundle2.putInt("connectionState", 1);
        }
        Display presentationDisplay = routeInfo.getPresentationDisplay();
        if (presentationDisplay != null) {
            bundle2.putInt("presentationDisplayId", presentationDisplay.getDisplayId());
        }
        CharSequence description = routeInfo.getDescription();
        if (description != null) {
            bundle2.putString("status", description.toString());
        }
    }

    public final void v(h87 h87Var) {
        a87 c = h87Var.c();
        MediaRouter mediaRouter = this.s;
        if (c != this) {
            MediaRouter.UserRouteInfo createUserRoute = mediaRouter.createUserRoute(this.y);
            wu8 wu8Var = new wu8(h87Var, createUserRoute);
            createUserRoute.setTag(wu8Var);
            createUserRoute.setVolumeCallback(this.x);
            C(wu8Var);
            this.L.add(wu8Var);
            mediaRouter.addUserRoute(createUserRoute);
            return;
        }
        int o = o(mediaRouter.getSelectedRoute(8388611));
        if (o >= 0 && ((vu8) this.K.get(o)).b.equals(h87Var.b)) {
            h87Var.l();
        }
    }

    public final void w(h87 h87Var) {
        int q;
        if (h87Var.c() != this && (q = q(h87Var)) >= 0) {
            MediaRouter.UserRouteInfo userRouteInfo = ((wu8) this.L.remove(q)).b;
            userRouteInfo.setTag(null);
            userRouteInfo.setVolumeCallback(null);
            try {
                this.s.removeUserRoute(userRouteInfo);
            } catch (IllegalArgumentException e) {
                Log.w("AxSysMediaRouteProvider", "Failed to remove user route", e);
            }
        }
    }

    public final void x(h87 h87Var) {
        if (h87Var.g()) {
            if (h87Var.c() != this) {
                int q = q(h87Var);
                if (q >= 0) {
                    z(((wu8) this.L.get(q)).b);
                    return;
                }
                return;
            }
            int p = p(h87Var.b);
            if (p >= 0) {
                z(((vu8) this.K.get(p)).a);
            }
        }
    }

    public final void y() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.K;
        int size = arrayList2.size();
        for (int i = 0; i < size; i++) {
            d77 d77Var = ((vu8) arrayList2.get(i)).c;
            if (d77Var != null) {
                if (!arrayList.contains(d77Var)) {
                    arrayList.add(d77Var);
                } else {
                    nn6.k("route descriptor already added");
                    return;
                }
            } else {
                nn6.k("route must not be null");
                return;
            }
        }
        g(new zv4(arrayList, false));
    }

    public void z(MediaRouter.RouteInfo routeInfo) {
        this.s.selectRoute(8388611, routeInfo);
    }
}
