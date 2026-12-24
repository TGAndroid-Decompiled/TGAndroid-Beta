package defpackage;

import android.media.MediaRouter;
import android.os.Bundle;
import android.view.Display;
import java.util.ArrayList;
import java.util.HashSet;
public final class y97 extends MediaRouter.Callback {
    public final kw8 a;

    public y97(kw8 kw8Var) {
        this.a = kw8Var;
    }

    @Override
    public final void onRouteAdded(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        kw8 kw8Var = this.a;
        if (kw8Var.n(routeInfo)) {
            kw8Var.y();
        }
    }

    @Override
    public final void onRouteChanged(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int o;
        String str;
        kw8 kw8Var = this.a;
        kw8Var.getClass();
        if (kw8.s(routeInfo) == null && (o = kw8Var.o(routeInfo)) >= 0) {
            iw8 iw8Var = (iw8) kw8Var.K.get(o);
            String str2 = iw8Var.b;
            CharSequence name = iw8Var.a.getName(kw8Var.a);
            if (name != null) {
                str = name.toString();
            } else {
                str = "";
            }
            n87 n87Var = new n87(str2, str);
            kw8Var.u(iw8Var, n87Var);
            iw8Var.c = n87Var.b();
            kw8Var.y();
        }
    }

    @Override
    public final void onRouteGrouped(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo, MediaRouter.RouteGroup routeGroup, int i) {
        this.a.getClass();
    }

    @Override
    public final void onRoutePresentationDisplayChanged(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int i;
        kw8 kw8Var = this.a;
        int o = kw8Var.o(routeInfo);
        if (o >= 0) {
            iw8 iw8Var = (iw8) kw8Var.K.get(o);
            Display presentationDisplay = routeInfo.getPresentationDisplay();
            if (presentationDisplay != null) {
                i = presentationDisplay.getDisplayId();
            } else {
                i = -1;
            }
            if (i != iw8Var.c.a.getInt("presentationDisplayId", -1)) {
                o87 o87Var = iw8Var.c;
                if (o87Var != null) {
                    Bundle bundle = new Bundle(o87Var.a);
                    ArrayList c = o87Var.c();
                    ArrayList b = o87Var.b();
                    HashSet a = o87Var.a();
                    bundle.putInt("presentationDisplayId", i);
                    bundle.putParcelableArrayList("controlFilters", new ArrayList<>(b));
                    bundle.putStringArrayList("groupMemberIds", new ArrayList<>(c));
                    bundle.putStringArrayList("allowedPackages", new ArrayList<>(a));
                    iw8Var.c = new o87(bundle);
                    kw8Var.y();
                    return;
                }
                wo6.j("descriptor must not be null");
            }
        }
    }

    @Override
    public final void onRouteRemoved(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int o;
        kw8 kw8Var = this.a;
        kw8Var.getClass();
        if (kw8.s(routeInfo) == null && (o = kw8Var.o(routeInfo)) >= 0) {
            kw8Var.K.remove(o);
            kw8Var.y();
        }
    }

    @Override
    public final void onRouteSelected(MediaRouter mediaRouter, int i, MediaRouter.RouteInfo routeInfo) {
        t97 a;
        kw8 kw8Var = this.a;
        if (routeInfo == kw8Var.s.getSelectedRoute(8388611)) {
            jw8 s = kw8.s(routeInfo);
            if (s != null) {
                s.a.l();
                return;
            }
            int o = kw8Var.o(routeInfo);
            if (o >= 0) {
                vb5 vb5Var = kw8Var.r;
                String str = ((iw8) kw8Var.K.get(o)).b;
                vb5Var.a.removeMessages(262);
                s97 d = vb5Var.d(vb5Var.s);
                if (d != null && (a = d.a(str)) != null) {
                    a.l();
                }
            }
        }
    }

    @Override
    public final void onRouteUngrouped(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo, MediaRouter.RouteGroup routeGroup) {
        this.a.getClass();
    }

    @Override
    public final void onRouteUnselected(MediaRouter mediaRouter, int i, MediaRouter.RouteInfo routeInfo) {
        this.a.getClass();
    }

    @Override
    public final void onRouteVolumeChanged(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int o;
        kw8 kw8Var = this.a;
        kw8Var.getClass();
        if (kw8.s(routeInfo) == null && (o = kw8Var.o(routeInfo)) >= 0) {
            iw8 iw8Var = (iw8) kw8Var.K.get(o);
            int volume = routeInfo.getVolume();
            if (volume != iw8Var.c.a.getInt("volume")) {
                o87 o87Var = iw8Var.c;
                if (o87Var != null) {
                    Bundle bundle = new Bundle(o87Var.a);
                    ArrayList c = o87Var.c();
                    ArrayList b = o87Var.b();
                    HashSet a = o87Var.a();
                    bundle.putInt("volume", volume);
                    bundle.putParcelableArrayList("controlFilters", new ArrayList<>(b));
                    bundle.putStringArrayList("groupMemberIds", new ArrayList<>(c));
                    bundle.putStringArrayList("allowedPackages", new ArrayList<>(a));
                    iw8Var.c = new o87(bundle);
                    kw8Var.y();
                    return;
                }
                wo6.j("descriptor must not be null");
            }
        }
    }
}
