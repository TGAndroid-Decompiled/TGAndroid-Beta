package defpackage;

import android.media.MediaRouter;
import android.os.Bundle;
import android.view.Display;
import java.util.ArrayList;
import java.util.HashSet;
public final class w07 extends MediaRouter.Callback {
    public final xl8 a;

    public w07(xl8 xl8Var) {
        this.a = xl8Var;
    }

    @Override
    public final void onRouteAdded(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        xl8 xl8Var = this.a;
        if (xl8Var.n(routeInfo)) {
            xl8Var.y();
        }
    }

    @Override
    public final void onRouteChanged(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int o;
        String str;
        xl8 xl8Var = this.a;
        xl8Var.getClass();
        if (xl8.s(routeInfo) == null && (o = xl8Var.o(routeInfo)) >= 0) {
            vl8 vl8Var = (vl8) xl8Var.H.get(o);
            String str2 = vl8Var.b;
            CharSequence name = vl8Var.a.getName(xl8Var.a);
            if (name != null) {
                str = name.toString();
            } else {
                str = "";
            }
            lz6 lz6Var = new lz6(str2, str);
            xl8Var.u(vl8Var, lz6Var);
            vl8Var.c = lz6Var.b();
            xl8Var.y();
        }
    }

    @Override
    public final void onRouteGrouped(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo, MediaRouter.RouteGroup routeGroup, int i) {
        this.a.getClass();
    }

    @Override
    public final void onRoutePresentationDisplayChanged(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int i;
        xl8 xl8Var = this.a;
        int o = xl8Var.o(routeInfo);
        if (o >= 0) {
            vl8 vl8Var = (vl8) xl8Var.H.get(o);
            Display presentationDisplay = routeInfo.getPresentationDisplay();
            if (presentationDisplay != null) {
                i = presentationDisplay.getDisplayId();
            } else {
                i = -1;
            }
            if (i != vl8Var.c.a.getInt("presentationDisplayId", -1)) {
                mz6 mz6Var = vl8Var.c;
                if (mz6Var != null) {
                    Bundle bundle = new Bundle(mz6Var.a);
                    ArrayList c = mz6Var.c();
                    ArrayList b = mz6Var.b();
                    HashSet a = mz6Var.a();
                    bundle.putInt("presentationDisplayId", i);
                    bundle.putParcelableArrayList("controlFilters", new ArrayList<>(b));
                    bundle.putStringArrayList("groupMemberIds", new ArrayList<>(c));
                    bundle.putStringArrayList("allowedPackages", new ArrayList<>(a));
                    vl8Var.c = new mz6(bundle);
                    xl8Var.y();
                    return;
                }
                zf6.i("descriptor must not be null");
            }
        }
    }

    @Override
    public final void onRouteRemoved(MediaRouter mediaRouter, MediaRouter.RouteInfo routeInfo) {
        int o;
        xl8 xl8Var = this.a;
        xl8Var.getClass();
        if (xl8.s(routeInfo) == null && (o = xl8Var.o(routeInfo)) >= 0) {
            xl8Var.H.remove(o);
            xl8Var.y();
        }
    }

    @Override
    public final void onRouteSelected(MediaRouter mediaRouter, int i, MediaRouter.RouteInfo routeInfo) {
        r07 a;
        xl8 xl8Var = this.a;
        if (routeInfo == xl8Var.s.getSelectedRoute(8388611)) {
            wl8 s = xl8.s(routeInfo);
            if (s != null) {
                s.a.l();
                return;
            }
            int o = xl8Var.o(routeInfo);
            if (o >= 0) {
                t35 t35Var = xl8Var.r;
                String str = ((vl8) xl8Var.H.get(o)).b;
                t35Var.a.removeMessages(262);
                q07 d = t35Var.d(t35Var.s);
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
        xl8 xl8Var = this.a;
        xl8Var.getClass();
        if (xl8.s(routeInfo) == null && (o = xl8Var.o(routeInfo)) >= 0) {
            vl8 vl8Var = (vl8) xl8Var.H.get(o);
            int volume = routeInfo.getVolume();
            if (volume != vl8Var.c.a.getInt("volume")) {
                mz6 mz6Var = vl8Var.c;
                if (mz6Var != null) {
                    Bundle bundle = new Bundle(mz6Var.a);
                    ArrayList c = mz6Var.c();
                    ArrayList b = mz6Var.b();
                    HashSet a = mz6Var.a();
                    bundle.putInt("volume", volume);
                    bundle.putParcelableArrayList("controlFilters", new ArrayList<>(b));
                    bundle.putStringArrayList("groupMemberIds", new ArrayList<>(c));
                    bundle.putStringArrayList("allowedPackages", new ArrayList<>(a));
                    vl8Var.c = new mz6(bundle);
                    xl8Var.y();
                    return;
                }
                zf6.i("descriptor must not be null");
            }
        }
    }
}
