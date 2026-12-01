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
public class wj8 extends ez6 implements sz6 {
    public static final ArrayList J;
    public static final ArrayList K;
    public int E;
    public boolean F;
    public boolean G;
    public final ArrayList H;
    public final ArrayList I;
    public final p25 r;
    public final MediaRouter s;
    public final rz6 w;
    public final MediaRouter.VolumeCallback x;
    public final MediaRouter.RouteCategory y;

    static {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addCategory("android.media.intent.category.LIVE_AUDIO");
        ArrayList arrayList = new ArrayList();
        J = arrayList;
        arrayList.add(intentFilter);
        IntentFilter intentFilter2 = new IntentFilter();
        intentFilter2.addCategory("android.media.intent.category.LIVE_VIDEO");
        ArrayList arrayList2 = new ArrayList();
        K = arrayList2;
        arrayList2.add(intentFilter2);
    }

    public wj8(Context context, p25 p25Var) {
        super(context, new li4(new ComponentName("android", wj8.class.getName()), (byte) 17));
        this.H = new ArrayList();
        this.I = new ArrayList();
        this.r = p25Var;
        MediaRouter mediaRouter = (MediaRouter) context.getSystemService("media_router");
        this.s = mediaRouter;
        this.w = new rz6(this);
        this.x = uz6.a(this);
        this.y = mediaRouter.createRouteCategory((CharSequence) context.getResources().getString(2131689667), false);
        B();
    }

    public static vj8 s(MediaRouter.RouteInfo routeInfo) {
        Object tag = routeInfo.getTag();
        if (tag instanceof vj8) {
            return (vj8) tag;
        }
        return null;
    }

    public void A() {
        boolean z = this.G;
        rz6 rz6Var = this.w;
        MediaRouter mediaRouter = this.s;
        if (z) {
            mediaRouter.removeCallback(rz6Var);
        }
        this.G = true;
        mediaRouter.addCallback(this.E, rz6Var, (this.F ? 1 : 0) | 2);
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

    public void C(vj8 vj8Var) {
        int i;
        MediaRouter.UserRouteInfo userRouteInfo = vj8Var.b;
        mz6 mz6Var = vj8Var.a;
        userRouteInfo.setName(mz6Var.d);
        userRouteInfo.setPlaybackType(mz6Var.l);
        userRouteInfo.setPlaybackStream(mz6Var.m);
        userRouteInfo.setVolume(mz6Var.p);
        userRouteInfo.setVolumeMax(mz6Var.q);
        if (mz6Var.e() && !oz6.g()) {
            i = 0;
        } else {
            i = mz6Var.o;
        }
        userRouteInfo.setVolumeHandling(i);
        userRouteInfo.setDescription(mz6Var.e);
    }

    @Override
    public final void a(MediaRouter.RouteInfo routeInfo, int i) {
        vj8 s = s(routeInfo);
        if (s != null) {
            s.a.j(i);
        }
    }

    @Override
    public final void b(MediaRouter.RouteInfo routeInfo, int i) {
        vj8 s = s(routeInfo);
        if (s != null) {
            s.a.k(i);
        }
    }

    @Override
    public final dz6 d(String str) {
        int p = p(str);
        if (p >= 0) {
            return new tj8(((uj8) this.H.get(p)).a);
        }
        return null;
    }

    @Override
    public final void f(jy6 jy6Var) {
        boolean z;
        int i = 0;
        if (jy6Var != null) {
            jy6Var.a();
            ArrayList c = jy6Var.b.c();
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
            z = jy6Var.b();
            i = i2;
        } else {
            z = false;
        }
        if (this.E == i && this.F == z) {
            return;
        }
        this.E = i;
        this.F = z;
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
        uj8 uj8Var = new uj8(routeInfo, format);
        CharSequence name2 = routeInfo.getName(context);
        if (name2 != null) {
            str3 = name2.toString();
        }
        gy6 gy6Var = new gy6(format, str3);
        u(uj8Var, gy6Var);
        uj8Var.c = gy6Var.b();
        this.H.add(uj8Var);
        return true;
    }

    public final int o(MediaRouter.RouteInfo routeInfo) {
        ArrayList arrayList = this.H;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (((uj8) arrayList.get(i)).a == routeInfo) {
                return i;
            }
        }
        return -1;
    }

    public final int p(String str) {
        ArrayList arrayList = this.H;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (((uj8) arrayList.get(i)).b.equals(str)) {
                return i;
            }
        }
        return -1;
    }

    public final int q(mz6 mz6Var) {
        ArrayList arrayList = this.I;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (((vj8) arrayList.get(i)).a == mz6Var) {
                return i;
            }
        }
        return -1;
    }

    public MediaRouter.RouteInfo r() {
        return this.s.getDefaultRoute();
    }

    public boolean t(uj8 uj8Var) {
        return uj8Var.a.isConnecting();
    }

    public void u(uj8 uj8Var, gy6 gy6Var) {
        boolean z;
        MediaRouter.RouteInfo routeInfo = uj8Var.a;
        int supportedTypes = routeInfo.getSupportedTypes();
        if ((supportedTypes & 1) != 0) {
            gy6Var.a(J);
        }
        if ((supportedTypes & 2) != 0) {
            gy6Var.a(K);
        }
        int playbackType = routeInfo.getPlaybackType();
        Bundle bundle = gy6Var.a;
        Bundle bundle2 = gy6Var.a;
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
        if (t(uj8Var)) {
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

    public final void v(mz6 mz6Var) {
        ez6 c = mz6Var.c();
        MediaRouter mediaRouter = this.s;
        if (c != this) {
            MediaRouter.UserRouteInfo createUserRoute = mediaRouter.createUserRoute(this.y);
            vj8 vj8Var = new vj8(mz6Var, createUserRoute);
            createUserRoute.setTag(vj8Var);
            createUserRoute.setVolumeCallback(this.x);
            C(vj8Var);
            this.I.add(vj8Var);
            mediaRouter.addUserRoute(createUserRoute);
            return;
        }
        int o = o(mediaRouter.getSelectedRoute(8388611));
        if (o >= 0 && ((uj8) this.H.get(o)).b.equals(mz6Var.b)) {
            mz6Var.l();
        }
    }

    public final void w(mz6 mz6Var) {
        int q;
        if (mz6Var.c() != this && (q = q(mz6Var)) >= 0) {
            MediaRouter.UserRouteInfo userRouteInfo = ((vj8) this.I.remove(q)).b;
            userRouteInfo.setTag(null);
            userRouteInfo.setVolumeCallback(null);
            try {
                this.s.removeUserRoute(userRouteInfo);
            } catch (IllegalArgumentException e) {
                Log.w("AxSysMediaRouteProvider", "Failed to remove user route", e);
            }
        }
    }

    public final void x(mz6 mz6Var) {
        if (mz6Var.g()) {
            if (mz6Var.c() != this) {
                int q = q(mz6Var);
                if (q >= 0) {
                    z(((vj8) this.I.get(q)).b);
                    return;
                }
                return;
            }
            int p = p(mz6Var.b);
            if (p >= 0) {
                z(((uj8) this.H.get(p)).a);
            }
        }
    }

    public final void y() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.H;
        int size = arrayList2.size();
        for (int i = 0; i < size; i++) {
            hy6 hy6Var = ((uj8) arrayList2.get(i)).c;
            if (hy6Var != null) {
                if (!arrayList.contains(hy6Var)) {
                    arrayList.add(hy6Var);
                } else {
                    te6.j("route descriptor already added");
                    return;
                }
            } else {
                te6.j("route must not be null");
                return;
            }
        }
        g(new eq4(arrayList, false));
    }

    public void z(MediaRouter.RouteInfo routeInfo) {
        this.s.selectRoute(8388611, routeInfo);
    }
}
