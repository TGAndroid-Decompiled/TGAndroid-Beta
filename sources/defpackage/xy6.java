package defpackage;

import android.media.MediaRoute2Info;
import android.media.MediaRouter2;
import android.media.MediaRouter2$TransferCallback;
import android.text.TextUtils;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;
public final class xy6 extends MediaRouter2$TransferCallback {
    public final yy6 a;

    public xy6(yy6 yy6Var) {
        this.a = yy6Var;
    }

    public final void onStop(MediaRouter2.RoutingController routingController) {
        yy6 yy6Var = this.a;
        o07 o07Var = (o07) yy6Var.w.remove(routingController);
        if (o07Var != null) {
            z35 z35Var = (z35) yy6Var.s.b;
            if (o07Var == z35Var.e) {
                x07 c = z35Var.c();
                if (z35Var.e() != c) {
                    z35Var.j(c, 2);
                    return;
                }
                return;
            }
            int i = z35.F;
            return;
        }
        Log.w("MR2Provider", "onStop: No matching routeController found. routingController=" + routingController);
    }

    public final void onTransfer(MediaRouter2.RoutingController routingController, MediaRouter2.RoutingController routingController2) {
        x07 x07Var;
        yy6 yy6Var = this.a;
        yy6Var.w.remove(routingController);
        if (routingController2 == yy6Var.r.getSystemController()) {
            z35 z35Var = (z35) yy6Var.s.b;
            x07 c = z35Var.c();
            if (z35Var.e() != c) {
                z35Var.j(c, 3);
                return;
            }
            return;
        }
        List<MediaRoute2Info> selectedRoutes = routingController2.getSelectedRoutes();
        if (selectedRoutes.isEmpty()) {
            Log.w("MR2Provider", "Selected routes are empty. This shouldn't happen.");
            return;
        }
        int i = 0;
        String id = eg6.f(selectedRoutes.get(0)).getId();
        yy6Var.w.put(routingController2, new uy6(yy6Var, routingController2, id));
        z35 z35Var2 = (z35) yy6Var.s.b;
        ArrayList arrayList = z35Var2.j;
        int size = arrayList.size();
        while (true) {
            if (i < size) {
                Object obj = arrayList.get(i);
                i++;
                x07Var = (x07) obj;
                if (x07Var.c() == z35Var2.r && TextUtils.equals(id, x07Var.b)) {
                    break;
                }
            } else {
                x07Var = null;
                break;
            }
        }
        if (x07Var == null) {
            Log.w("GlobalMediaRouter", "onSelectRoute: The target RouteInfo is not found for descriptorId=" + id);
        } else {
            z35Var2.j(x07Var, 3);
        }
        yy6Var.r(routingController2);
    }

    public final void onTransferFailure(MediaRoute2Info mediaRoute2Info) {
        Log.w("MR2Provider", "Transfer failed. requestedRoute=" + mediaRoute2Info);
    }
}
