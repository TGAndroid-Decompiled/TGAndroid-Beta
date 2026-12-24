package defpackage;

import android.media.MediaRouter;
import android.os.Bundle;
import android.view.Display;
import java.util.ArrayList;
import java.util.HashSet;
public final class x37 extends MediaRouter.Callback {
    public final xp8 a;

    public x37(xp8 xp8Var) {
        this.a = xp8Var;
    }

    @Override
    public final void onRouteAdded(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        xp8 xp8Var = this.a;
        if (xp8Var.n(routeInfo)) {
            xp8Var.y();
        }
    }

    @Override
    public final void onRouteChanged(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int o;
        String str;
        xp8 xp8Var = this.a;
        xp8Var.getClass();
        if (xp8.s(routeInfo) == null && (o = xp8Var.o(routeInfo)) >= 0) {
            vp8 vp8Var = (vp8) xp8Var.H.get(o);
            String str2 = vp8Var.b;
            CharSequence name = vp8Var.a.getName(xp8Var.a);
            if (name != null) {
                str = name.toString();
            } else {
                str = "";
            }
            n27 n27Var = new n27(str2, str);
            xp8Var.u(vp8Var, n27Var);
            vp8Var.c = n27Var.b();
            xp8Var.y();
        }
    }

    @Override
    public final void onRouteGrouped(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo, MediaRouter.RouteGroup routeGroup, int i) {
        this.a.getClass();
    }

    @Override
    public final void onRoutePresentationDisplayChanged(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int i;
        xp8 xp8Var = this.a;
        int o = xp8Var.o(routeInfo);
        if (o >= 0) {
            vp8 vp8Var = (vp8) xp8Var.H.get(o);
            Display presentationDisplay = routeInfo.getPresentationDisplay();
            if (presentationDisplay != null) {
                i = presentationDisplay.getDisplayId();
            } else {
                i = -1;
            }
            if (i != vp8Var.c.a.getInt("presentationDisplayId", -1)) {
                o27 o27Var = vp8Var.c;
                if (o27Var != null) {
                    Bundle bundle = new Bundle(o27Var.a);
                    ArrayList c = o27Var.c();
                    ArrayList b = o27Var.b();
                    HashSet a = o27Var.a();
                    bundle.putInt("presentationDisplayId", i);
                    bundle.putParcelableArrayList("controlFilters", new ArrayList<>(b));
                    bundle.putStringArrayList("groupMemberIds", new ArrayList<>(c));
                    bundle.putStringArrayList("allowedPackages", new ArrayList<>(a));
                    vp8Var.c = new o27(bundle);
                    xp8Var.y();
                    return;
                }
                vi6.i("descriptor must not be null");
            }
        }
    }

    @Override
    public final void onRouteRemoved(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int o;
        xp8 xp8Var = this.a;
        xp8Var.getClass();
        if (xp8.s(routeInfo) == null && (o = xp8Var.o(routeInfo)) >= 0) {
            xp8Var.H.remove(o);
            xp8Var.y();
        }
    }

    @Override
    public final void onRouteSelected(MediaRouter mediaRouter, int i, MediaRouter.RouteInfo routeInfo) {
        s37 a;
        xp8 xp8Var = this.a;
        if (routeInfo == xp8Var.s.getSelectedRoute(8388611)) {
            wp8 s = xp8.s(routeInfo);
            if (s != null) {
                s.a.l();
                return;
            }
            int o = xp8Var.o(routeInfo);
            if (o >= 0) {
                h65 h65Var = xp8Var.r;
                String str = ((vp8) xp8Var.H.get(o)).b;
                h65Var.a.removeMessages(262);
                r37 d = h65Var.d(h65Var.s);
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
        xp8 xp8Var = this.a;
        xp8Var.getClass();
        if (xp8.s(routeInfo) == null && (o = xp8Var.o(routeInfo)) >= 0) {
            vp8 vp8Var = (vp8) xp8Var.H.get(o);
            int volume = routeInfo.getVolume();
            if (volume != vp8Var.c.a.getInt("volume")) {
                o27 o27Var = vp8Var.c;
                if (o27Var != null) {
                    Bundle bundle = new Bundle(o27Var.a);
                    ArrayList c = o27Var.c();
                    ArrayList b = o27Var.b();
                    HashSet a = o27Var.a();
                    bundle.putInt("volume", volume);
                    bundle.putParcelableArrayList("controlFilters", new ArrayList<>(b));
                    bundle.putStringArrayList("groupMemberIds", new ArrayList<>(c));
                    bundle.putStringArrayList("allowedPackages", new ArrayList<>(a));
                    vp8Var.c = new o27(bundle);
                    xp8Var.y();
                    return;
                }
                vi6.i("descriptor must not be null");
            }
        }
    }
}
